#!/usr/bin/env python3
"""Validate manifest paths and required agent structure without third-party deps."""
import json, re, sys
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
m=json.loads((ROOT/'hub.manifest.json').read_text())
errors=[]
required=['## Purpose','## Required inputs','## Fixed output format','## Method','## Boundaries','## Self-verification','## Examples']
for a in m['agents']:
 p=ROOT/a['source']; text=p.read_text() if p.exists() else ''
 if not p.exists(): errors.append(f"missing agent: {a['source']}"); continue
 for section in required:
  if section not in text: errors.append(f"{p.relative_to(ROOT)} missing {section}")
 if not text.startswith('---\n') or 'description:' not in text.split('---',2)[1]: errors.append(f"{p.relative_to(ROOT)} missing YAML frontmatter/description")
 if a['permissions']=='read-only' and 'read-only' not in text.split('---',2)[1]: errors.append(f"{p.relative_to(ROOT)} read-only permission mismatch")
for kind in ('skills','commands','templates','workflows'):
 for x in m[kind]:
  p=ROOT/(x.get('source') or x['path'])
  if not p.exists(): errors.append(f'missing {kind[:-1]}: {p.relative_to(ROOT)}')
for b,names in m['bundles'].items():
 for n in names:
  if n not in {a['name'] for a in m['agents']}: errors.append(f'unknown agent in {b}: {n}')
if len(m['agents']) < 20: errors.append('expected at least 20 agents')
if errors:
 print('\n'.join('ERROR: '+e for e in errors)); sys.exit(1)
print(f"OK: {len(m['agents'])} agents, {len(m['skills'])} skills, {len(m['commands'])} commands, {len(m['bundles'])} bundles; paths and required sections valid")
