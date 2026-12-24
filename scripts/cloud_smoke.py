#!/usr/bin/env python3
"""Headless smoke test for one Minecraft version of Super Lazy Dog.

Builds the mod for <mc> (unless --jar is given), boots a real Fabric dedicated server with
the mod + the matching Fabric Carpet jar, and drives it through RCON to check the rules.
Standard library only, so it runs both on a GitHub Actions runner and locally.

    python3 scripts/cloud_smoke.py 1.21.11
    python3 scripts/cloud_smoke.py 26.4.1 --jar ~/sld-versions/out/super-lazy-dog-1.1.1-26.4.1.jar

Prints "[SLD-SMOKE] OK <mc>" and exits 0 when every check passes.
"""
import argparse
import json
import os
import re
import shutil
import socket
import struct
import subprocess
import sys
import tempfile
import time
import urllib.parse
import urllib.request

HERE = os.path.dirname(os.path.abspath(__file__))
REPO = os.path.dirname(HERE)
CARPET_MAVEN = "https://masa.dy.fi/maven/carpet/fabric-carpet"
LAUNCHER_URL = "https://meta.fabricmc.net/v2/versions/loader/{mc}/{loader}/1.1.2/server/jar"
LOADER_VERSION = "0.20.1"
RCON_PASSWORD = "sldtest"

SERVER_PROPERTIES = """online-mode=false
enable-rcon=true
rcon.port={rcon_port}
rcon.password={password}
server-port={port}
level-name=world
level-type=minecraft\\:flat
generator-settings={{}}
level-seed=1
gamemode=creative
difficulty=easy
spawn-monsters=false
spawn-animals=false
spawn-npcs=false
generate-structures=false
view-distance=4
simulation-distance=4
max-players=2
max-tick-time=-1
motd=sld smoke test
"""


def log(msg):
    print(f"[SLD-SMOKE] {msg}", flush=True)


# ----------------------------------------------------------------------------- rcon
class Rcon:
    def __init__(self, host, port, password, timeout=30):
        self.sock = socket.create_connection((host, port), timeout=timeout)
        self.rid = 0
        self._send(3, password)
        resp = self._recv()
        if resp is None or resp[0] == -1:
            raise RuntimeError("rcon auth failed")

    def _read_exact(self, n):
        buf = b""
        while len(buf) < n:
            chunk = self.sock.recv(n - len(buf))
            if not chunk:
                raise ConnectionError("rcon closed")
            buf += chunk
        return buf

    def _send(self, typ, body):
        self.rid += 1
        payload = struct.pack("<ii", self.rid, typ) + body.encode("utf-8") + b"\x00\x00"
        self.sock.sendall(struct.pack("<i", len(payload)) + payload)
        return self.rid

    def _recv(self):
        (length,) = struct.unpack("<i", self._read_exact(4))
        data = self._read_exact(length)
        rid, typ = struct.unpack("<ii", data[:8])
        return rid, data[8:-2].decode("utf-8", "replace")

    def cmd(self, command):
        rid = self._send(2, command)
        out = []
        while True:
            r, body = self._recv()
            out.append(body)
            if r == rid or body == "":
                # drain follow-up packets belonging to the same command if they are already queued
                self.sock.settimeout(0.15)
                try:
                    r2, b2 = self._recv()
                    if r2 == rid:
                        out.append(b2)
                        continue
                except (socket.timeout, ConnectionError):
                    pass
                finally:
                    self.sock.settimeout(30)
                break
        return "".join(out).strip()

    def close(self):
        try:
            self.sock.close()
        except OSError:
            pass


# ----------------------------------------------------------------------------- build
def download(url, dest, tries=3):
    os.makedirs(os.path.dirname(dest), exist_ok=True)
    tmp = dest + ".part"
    last = None
    for _ in range(tries):
        try:
            with urllib.request.urlopen(url, timeout=120) as r, open(tmp, "wb") as f:
                shutil.copyfileobj(r, f)
            os.replace(tmp, dest)
            return
        except Exception as e:  # noqa: BLE001
            last = e
            time.sleep(2)
    raise RuntimeError(f"download failed: {url}: {last}")


def set_prop(path, key, value):
    lines = open(path, encoding="utf-8").read().splitlines()
    out, seen = [], False
    for line in lines:
        if line.startswith(key + "="):
            out.append(f"{key}={value}")
            seen = True
        else:
            out.append(line)
    if not seen:
        out.append(f"{key}={value}")
    open(path, "w", encoding="utf-8").write("\n".join(out) + "\n")


def build_jar(entry, work, gradle):
    """copy the repo into work/proj, configure it for entry['mc'], run gradle build, return jar path"""
    proj = os.path.join(work, "proj")
    shutil.rmtree(proj, ignore_errors=True)
    os.makedirs(os.path.join(proj, "libs"))
    for name in ("src", "src-mc26", "src-mc1214", "src-mc1215", "src-mc120", "src-mc1205", "build.gradle",
                 "settings.gradle", "gradle.properties", "gradle", "gradlew", "gradlew.bat", "LICENSE", "scripts"):
        src = os.path.join(REPO, name)
        if os.path.isdir(src):
            shutil.copytree(src, os.path.join(proj, name))
        elif os.path.exists(src):
            shutil.copy2(src, os.path.join(proj, name))

    mc = entry["mc"]
    art = entry["artifact"]
    kind = entry["kind"]
    cv = art.split("-", 1)[1] if "-" in art else art
    jar_name = f"fabric-carpet-{mc}-{cv}.jar"
    carpet_dest = os.path.join(proj, "libs", jar_name)
    enc = urllib.parse.quote(art, safe="")
    log(f"downloading carpet {art}")
    download(f"{CARPET_MAVEN}/{enc}/fabric-carpet-{enc}.jar", carpet_dest)

    props = os.path.join(proj, "gradle.properties")
    set_prop(props, "minecraft_version", mc)
    set_prop(props, "carpet_version", cv)
    set_prop(props, "minecraft_depends", mc)
    set_prop(props, "carpet_depends", ">=" + cv.split("+")[0])
    set_prop(props, "loom_version", "1.19-SNAPSHOT")
    if kind in ("26old", "26new"):
        set_prop(props, "mc_unobfuscated", "true")
        set_prop(props, "java_version", "25")
        set_prop(props, "loom_plugin", "fabric-loom")
        bg = os.path.join(proj, "build.gradle")
        txt = open(bg, encoding="utf-8").read().replace("id 'net.fabricmc.fabric-loom-remap' version",
                                                        "id 'net.fabricmc.fabric-loom' version")
        open(bg, "w", encoding="utf-8").write(txt)
        if kind == "26new":
            if not os.path.isdir(os.path.join(proj, "src-mc26")):
                raise RuntimeError("overlay directory missing: src-mc26")
            for root, _, files in os.walk(os.path.join(proj, "src-mc26")):
                for f in files:
                    src = os.path.join(root, f)
                    rel = os.path.relpath(src, os.path.join(proj, "src-mc26"))
                    dst = os.path.join(proj, "src", "main", rel)
                    os.makedirs(os.path.dirname(dst), exist_ok=True)
                    shutil.copy2(src, dst)
    elif kind in ("1214", "1215"):
        set_prop(props, "mc_unobfuscated", "false")
        set_prop(props, "java_version", "21")
        overlay = f"src-mc{kind}"
        if not os.path.isdir(os.path.join(proj, overlay)):
            raise RuntimeError(f"overlay directory missing: {overlay}")
        for root_dir, _, files in os.walk(os.path.join(proj, overlay)):
            for f in files:
                src = os.path.join(root_dir, f)
                rel = os.path.relpath(src, os.path.join(proj, overlay))
                dst = os.path.join(proj, "src", "main", rel)
                os.makedirs(os.path.dirname(dst), exist_ok=True)
                shutil.copy2(src, dst)
    elif kind == "120":
        set_prop(props, "mc_unobfuscated", "false")
        set_prop(props, "java_version", "21" if mc in ("1.20.5", "1.20.6") else "17")
        set_prop(props, "loader_depends", ">=0.15.0")
        overlay = "src-mc1205" if mc in ("1.20.5", "1.20.6") else "src-mc120"
        if not os.path.isdir(os.path.join(proj, overlay)):
            raise RuntimeError(f"overlay directory missing: {overlay}")
        for root, _, files in os.walk(os.path.join(proj, overlay)):
            for f in files:
                src = os.path.join(root, f)
                rel = os.path.relpath(src, os.path.join(proj, overlay))
                dst = os.path.join(proj, "src", "main", rel)
                os.makedirs(os.path.dirname(dst), exist_ok=True)
                shutil.copy2(src, dst)
    else:
        set_prop(props, "mc_unobfuscated", "false")
        set_prop(props, "java_version", "21")

    ver = None
    for line in open(props, encoding="utf-8"):
        if line.startswith("mod_version="):
            ver = line.split("=", 1)[1].strip()
    log(f"building {mc} with {gradle}")
    cmd = gradle
    if os.name == "nt" and not cmd.lower().endswith((".bat", ".cmd", ".exe")) and os.path.exists(cmd + ".bat"):
        cmd = cmd + ".bat"
    r = subprocess.run([cmd, "build", "--console=plain", "-q"], cwd=proj, capture_output=True, text=True,
                       encoding="utf-8", errors="replace")
    if r.returncode != 0:
        print(r.stdout[-3000:])
        print(r.stderr[-3000:])
        raise RuntimeError(f"gradle build failed for {mc}")
    jar = os.path.join(proj, "build", "libs", f"super-lazy-dog-{ver}.jar")
    if not os.path.exists(jar):
        raise RuntimeError(f"jar not found: {jar}")
    return jar, carpet_dest


# ----------------------------------------------------------------------------- server
def start_server(entry, jar, carpet_jar, work, java, rcon_port, port):
    mc = entry["mc"]
    srv = os.path.join(work, "server")
    os.makedirs(os.path.join(srv, "mods"), exist_ok=True)
    shutil.copy2(jar, os.path.join(srv, "mods", os.path.basename(jar)))
    shutil.copy2(carpet_jar, os.path.join(srv, "mods", os.path.basename(carpet_jar)))
    open(os.path.join(srv, "eula.txt"), "w").write("eula=true\n")
    open(os.path.join(srv, "server.properties"), "w").write(
        SERVER_PROPERTIES.format(rcon_port=rcon_port, port=port, password=RCON_PASSWORD))
    launcher = os.path.join(srv, "fabric-server-launch.jar")
    if not os.path.exists(launcher):
        log(f"downloading fabric server launcher for {mc}")
        download(LAUNCHER_URL.format(mc=mc, loader=LOADER_VERSION), launcher)
    logf = open(os.path.join(srv, "server.log"), "w", encoding="utf-8")
    proc = subprocess.Popen([java, "-Xmx1200M", "-jar", "fabric-server-launch.jar", "nogui"], cwd=srv,
                            stdout=logf, stderr=subprocess.STDOUT)
    return proc, srv, logf


def wait_rcon(srv, proc, timeout=360):
    path = os.path.join(srv, "server.log")
    t0 = time.time()
    while time.time() - t0 < timeout:
        if proc.poll() is not None:
            return False
        try:
            txt = open(path, encoding="utf-8", errors="replace").read()
        except OSError:
            txt = ""
        if "RCON running" in txt:
            return True
        time.sleep(2)
    return False


# ----------------------------------------------------------------------------- checks
BLOCKS = ["air", "oak_slab", "obsidian", "crying_obsidian", "ancient_debris", "budding_amethyst", "trial_spawner",
          "vault", "reinforced_deepslate", "end_portal_frame", "lava", "water", "cobblestone", "stone", "basalt", "rail"]


RULES_120 = ["waterloggedBlocksBlastable", "obsidianBlastResistanceOne", "ancientDebrisBlastResistanceOne",
             "lavaWaterNoStone", "buddingAmethystGhost", "reinforcedDeepslateGhost", "endPortalFrameGhost",
             "endPortalGhost"]
RULES_FULL = RULES_120 + ["trialSpawnerGhost", "vaultGhost"]


def run_checks(rc, mc):
    results = []

    def blk(x, y, z):
        for b in BLOCKS:
            if rc.cmd(f"execute if block {x} {y} {z} minecraft:{b}").startswith("Test passed"):
                return b
        return "?"

    def clean():
        rc.cmd("kill @e[type=minecraft:tnt]")
        rc.cmd("kill @e[type=minecraft:item]")
        rc.cmd("fill 2 -43 2 16 -43 16 minecraft:stone")
        rc.cmd("fill 2 -42 2 16 -36 16 minecraft:air")
        rc.cmd("fill 4 -41 4 14 -41 14 minecraft:stone")
        rc.cmd("fill 4 -40 4 14 -38 14 minecraft:air")

    def check(name, ok):
        results.append((name, bool(ok)))
        log(f"[{'PASS' if ok else 'FAIL'}] {name}")

    rc.cmd("forceload add 0 0 16 16")
    rc.cmd("gamerule doMobSpawning false")
    listed = rc.cmd("carpet super-lazy-dog list")
    expected = RULES_120 if mc.startswith("1.20") else RULES_FULL
    found = set(re.findall(r"\(([A-Za-z]+)\)", listed))
    check(f"{len(expected)} rules listed", found == set(expected))
    check("version", "1.1." in rc.cmd("carpet super-lazy-dog"))
    check("/carpet list contains our rules", "waterloggedBlocksBlastable" in rc.cmd("carpet list"))

    def tnt_probe(rule, block, expect_on_survive):
        base = block.split("[", 1)[0]
        out = {}
        for st in ("false", "true"):
            rc.cmd(f"carpet {rule} {st}")
            clean()
            rc.cmd(f"setblock 9 -40 8 minecraft:{block}")
            rc.cmd("summon minecraft:tnt 7 -40 8 {fuse:20}")
            time.sleep(3.2)
            out[st] = blk(9, -40, 8)
        rc.cmd(f"carpet {rule} false")
        if expect_on_survive:
            ok = out["false"] == "air" and out["true"] == base
        else:
            ok = out["false"] == base and out["true"] == "air"
        check(f"{rule}: off={out['false']} on={out['true']}", ok)

    tnt_probe("waterloggedBlocksBlastable", "oak_slab[type=bottom,waterlogged=true]", expect_on_survive=False)
    tnt_probe("obsidianBlastResistanceOne", "obsidian", expect_on_survive=False)
    tnt_probe("buddingAmethystGhost", "budding_amethyst", expect_on_survive=True)

    # rail on the ghost end portal frame
    out = {}
    for st in ("false", "true"):
        rc.cmd(f"carpet endPortalFrameGhost {st}")
        clean()
        rc.cmd("setblock 8 -40 8 minecraft:end_portal_frame")
        rc.cmd("setblock 8 -39 8 minecraft:rail")
        rc.cmd("setblock 9 -39 8 minecraft:stone")
        time.sleep(0.2)
        rc.cmd("setblock 9 -39 8 minecraft:air")
        time.sleep(0.4)
        out[st] = blk(8, -39, 8)
    rc.cmd("carpet endPortalFrameGhost false")
    check(f"rail on ghost frame: off={out['false']} on={out['true']}",
          out["false"] != "rail" and out["true"] == "rail")

    # sideways flowing lava meeting water
    out = {}
    for st in ("false", "true"):
        rc.cmd(f"carpet lavaWaterNoStone {st}")
        clean()
        rc.cmd("setblock 7 -40 8 minecraft:lava[level=0]")
        time.sleep(2.0)
        rc.cmd("setblock 9 -40 8 minecraft:water[level=0]")
        time.sleep(1.4)
        out[st] = blk(8, -40, 8)
    rc.cmd("carpet lavaWaterNoStone false")
    check(f"lava sideways: off={out['false']} on={out['true']}",
          out["false"] == "cobblestone" and out["true"] == "lava")
    return results


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("mc")
    ap.add_argument("--jar", help="use this jar instead of building")
    ap.add_argument("--carpet-jar", help="carpet jar to pair with --jar")
    ap.add_argument("--work", help="working directory (default: temp dir)")
    ap.add_argument("--gradle", default=os.environ.get("GRADLE", "gradle"))
    ap.add_argument("--java", default=os.environ.get("JAVA_HOME", "") + "/bin/java" if os.environ.get("JAVA_HOME") else "java")
    ap.add_argument("--rcon-port", type=int, default=25575)
    ap.add_argument("--port", type=int, default=25565)
    ap.add_argument("--dist", help="copy the built jar into this directory as super-lazy-dog-<version>-mc<mc>.jar")
    ap.add_argument("--build-only", action="store_true", help="stop after building (no server test)")
    args = ap.parse_args()

    entries = {e["mc"]: e for e in json.load(open(os.path.join(HERE, "versions.json"), encoding="utf-8"))}
    if args.mc not in entries:
        log(f"unknown mc {args.mc}; known: {', '.join(entries)}")
        return 2
    entry = entries[args.mc]
    work = args.work or tempfile.mkdtemp(prefix=f"sld-{args.mc}-")
    os.makedirs(work, exist_ok=True)
    log(f"mc={entry['mc']} artifact={entry['artifact']} kind={entry['kind']} work={work}")

    if args.jar:
        jar = args.jar
        carpet_jar = args.carpet_jar
        if not carpet_jar:
            art = entry["artifact"]
            enc = urllib.parse.quote(art, safe="")
            cv = art.split("-", 1)[1] if "-" in art else art
            carpet_jar = os.path.join(work, f"fabric-carpet-{entry['mc']}-{cv}.jar")
            download(f"{CARPET_MAVEN}/{enc}/fabric-carpet-{enc}.jar", carpet_jar)
    else:
        jar, carpet_jar = build_jar(entry, work, args.gradle)

    if args.dist:
        ver = "?"
        for line in open(os.path.join(REPO, "gradle.properties"), encoding="utf-8"):
            if line.startswith("mod_version="):
                ver = line.split("=", 1)[1].strip()
        os.makedirs(args.dist, exist_ok=True)
        out = os.path.join(args.dist, f"super-lazy-dog-{ver}-mc{args.mc}.jar")
        shutil.copy2(jar, out)
        log(f"copied jar to {out}")
    if args.build_only:
        print(f"[SLD-BUILD] OK {args.mc}", flush=True)
        return 0

    proc, srv, logf = start_server(entry, jar, carpet_jar, work, args.java, args.rcon_port, args.port)
    try:
        if not wait_rcon(srv, proc):
            log("server did not open RCON")
            print(open(os.path.join(srv, "server.log"), encoding="utf-8", errors="replace").read()[-4000:])
            return 1
        rc = Rcon("127.0.0.1", args.rcon_port, RCON_PASSWORD)
        try:
            results = run_checks(rc, args.mc)
            try:
                rc.cmd("stop")
            except Exception:  # noqa: BLE001
                pass
        finally:
            rc.close()
        failed = [n for n, ok in results if not ok]
        log(f"{args.mc}: {len(results) - len(failed)}/{len(results)} passed")
        if failed:
            log("FAILED: " + "; ".join(failed))
            tail = open(os.path.join(srv, "server.log"), encoding="utf-8", errors="replace").read()
            bad = [l for l in tail.splitlines() if "ERROR" in l or "Exception" in l or "mixin" in l.lower()]
            print("\n".join(bad[-30:]))
            return 1
        print(f"[SLD-SMOKE] OK {args.mc}", flush=True)
        return 0
    finally:
        try:
            if proc.poll() is None:
                proc.terminate()
                proc.wait(timeout=20)
        except Exception:  # noqa: BLE001
            proc.kill()
        logf.close()


if __name__ == "__main__":
    sys.exit(main())
