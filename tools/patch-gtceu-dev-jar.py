#!/usr/bin/env python3
"""Create a dev-only GTCEu jar with its JEI fluid-tooltip mixin removed.

GTCEu 1.4.4's `jei.FluidHelperMixin` injects a handler whose descriptor takes
`ITooltipBuilder`, but JEI 15.48+ (including the 15.49.0.188 that GTLCore
compiles against) changed `FluidHelper.getTooltip` to take `List<Component>`.
Mixin rejects the mismatched descriptor and aborts startup in the dev client.

Removing this one mixin entry only costs GT fluid tooltips in JEI; it changes
no gameplay classes. This script copies the GTCEu jar and edits
`gtceu.mixins.json`; it does not modify the ship/build artifacts.
"""
import json
import os
import sys
import zipfile

MIXIN = "jei.FluidHelperMixin"

if len(sys.argv) != 3:
    print("usage: patch-gtceu-dev-jar.py <gtceu.jar> <output.jar>")
    raise SystemExit(2)

src, dst = sys.argv[1], sys.argv[2]
with zipfile.ZipFile(src) as zin:
    entries = {info.filename: zin.read(info.filename) for info in zin.infolist()}

config = json.loads(entries["gtceu.mixins.json"].decode("utf-8"))
removed = 0
for section in ("mixins", "client", "server"):
    if section in config and MIXIN in config[section]:
        config[section] = [m for m in config[section] if m != MIXIN]
        removed += 1
if not removed:
    print("warning: %s was not present in gtceu.mixins.json" % MIXIN)
entries["gtceu.mixins.json"] = json.dumps(config, indent=4).encode("utf-8")

os.makedirs(os.path.dirname(os.path.abspath(dst)), exist_ok=True)
with zipfile.ZipFile(dst, "w", zipfile.ZIP_DEFLATED) as zout:
    for name, data in entries.items():
        zout.writestr(name, data)
print("patched", dst)
