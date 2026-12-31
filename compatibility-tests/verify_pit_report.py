#!/usr/bin/env python3
import sys
import xml.etree.ElementTree as ET

if len(sys.argv) != 2:
    raise SystemExit("usage: verify_pit_report.py <mutations.xml>")

path = sys.argv[1]
root = ET.parse(path).getroot()
mutations = root.findall(".//mutation")
if not mutations:
    raise SystemExit(f"FAIL: no mutations found in {path}")

killed = [
    mutation for mutation in mutations
    if mutation.attrib.get("detected") == "true"
    or mutation.attrib.get("status") == "KILLED"
]
if not killed:
    raise SystemExit(
        f"FAIL: 0/{len(mutations)} mutations killed in {path} "
        "(PIT likely ran no tests or had no coverage)"
    )

print(f"PASS: {len(killed)}/{len(mutations)} mutations killed in {path}")
