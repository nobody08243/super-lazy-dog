#!/usr/bin/env python3
"""Sanity check for the built Super Lazy Dog jar (run in CI after `./gradlew build`).

Checks that the jar in build/libs contains everything the mod needs:
  * fabric.mod.json: id / version (matches gradle.properties) / author / depends / entrypoint
  * every mixin listed in super-lazy-dog.mixins.json has a compiled class
  * zh_cn.json and en_us.json have the same keys, both rule prefixes, 9 rules, no empty values
  * LICENSE and the mod icon are packed
Exits non-zero on the first problem.
"""
import glob
import json
import os
import sys
import zipfile

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
RULES = [
    "waterloggedBlocksBlastable",
    "obsidianBlastResistanceOne",
    "ancientDebrisBlastResistanceOne",
    "lavaWaterNoStone",
    "buddingAmethystGhost",
    "trialSpawnerGhost",
    "vaultGhost",
    "reinforcedDeepslateGhost",
    "endPortalFrameGhost",
    "endPortalGhost",
]
PREFIXES = ["carpet", "super-lazy-dog"]
errors = []


def check(cond, msg):
    if not cond:
        errors.append(msg)


def main():
    props = {}
    with open(os.path.join(ROOT, "gradle.properties"), encoding="utf-8") as f:
        for line in f:
            if "=" in line and not line.lstrip().startswith("#"):
                k, v = line.strip().split("=", 1)
                props[k] = v
    version = props["mod_version"]
    jar_path = os.path.join(ROOT, "build", "libs", f"super-lazy-dog-{version}.jar")
    jars = glob.glob(os.path.join(ROOT, "build", "libs", "super-lazy-dog-*.jar"))
    check(os.path.exists(jar_path), f"jar not found: {jar_path} (build/libs has {jars})")
    if errors:
        return finish()

    with zipfile.ZipFile(jar_path) as z:
        names = set(z.namelist())

        meta = json.loads(z.read("fabric.mod.json").decode("utf-8"))
        check(meta.get("id") == "super-lazy-dog", f"fabric.mod.json id = {meta.get('id')}")
        check(meta.get("version") == version, f"fabric.mod.json version = {meta.get('version')} (expected {version})")
        check(meta.get("name") == "Super Lazy Dog", f"fabric.mod.json name = {meta.get('name')}")
        check(any("nobody08243" in a for a in meta.get("authors", [])), "author nobody08243 missing")
        check(meta.get("environment") == "*", f"environment = {meta.get('environment')}")
        check("com.superlazydog.SuperLazyDogMod" in meta.get("entrypoints", {}).get("main", []), "main entrypoint missing")
        deps = meta.get("depends", {})
        check(deps.get("minecraft") == f"~{props['minecraft_version']}", f"depends.minecraft = {deps.get('minecraft')}")
        check("carpet" in deps, "depends.carpet missing")
        check("fabric-api" not in deps, "must not depend on fabric-api")
        check("icon" in meta and meta["icon"] in names, f"icon missing from jar: {meta.get('icon')}")

        mixins = json.loads(z.read("super-lazy-dog.mixins.json").decode("utf-8"))
        pkg = mixins["package"].replace(".", "/")
        mixin_names = mixins.get("mixins", [])
        check(len(mixin_names) == 9, f"expected 9 mixins, found {len(mixin_names)}: {mixin_names}")
        for m in mixin_names:
            check(f"{pkg}/{m}.class" in names, f"mixin class missing from jar: {m}")

        langs = {}
        for lang in ("zh_cn", "en_us"):
            path = f"assets/super-lazy-dog/lang/{lang}.json"
            check(path in names, f"missing {path}")
            langs[lang] = json.loads(z.read(path).decode("utf-8"))
        check(set(langs["zh_cn"]) == set(langs["en_us"]), "zh_cn.json and en_us.json key sets differ")
        for lang, data in langs.items():
            for prefix in PREFIXES:
                for rule in RULES:
                    for suffix in ("name", "desc"):
                        key = f"{prefix}.rule.{rule}.{suffix}"
                        check(key in data and data[key].strip(), f"{lang}: missing/empty {key}")
            check(any(v.strip() for k, v in data.items() if k.startswith("carpet.rule.vaultGhost.extra.")),
                  f"{lang}: vaultGhost extra line missing")

        check("LICENSE_super-lazy-dog" in names, "LICENSE missing from jar")
        check("assets/super-lazy-dog/icon.png" in names, "icon.png missing from jar")
        classes = [n for n in names if n.startswith("com/superlazydog/") and n.endswith(".class")]
        # 3 top-level + SldBlockCompat + GhostRestore (+ its Saved record) + the 9 mixins = 15
        check(len(classes) >= 15, f"only {len(classes)} mod classes in jar")

    return finish(len(mixin_names), len(langs["zh_cn"]), version)


def finish(*summary):
    if errors:
        print("JAR CHECK FAILED:")
        for e in errors:
            print("  -", e)
        sys.exit(1)
    if summary:
        print(f"JAR CHECK OK: version {summary[2]}, {summary[0]} mixins, {summary[1]} lang keys per language")
    return 0


if __name__ == "__main__":
    sys.exit(main() or 0)
