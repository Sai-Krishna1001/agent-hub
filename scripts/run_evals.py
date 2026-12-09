#!/usr/bin/env python3
"""Structural eval-fixture check; this does not execute an LLM."""
import json,sys
from pathlib import Path
root=Path(__file__).resolve().parents[1]
manifest=json.loads((root/'hub.manifest.json').read_text())
fixtures=json.loads((root/'evals/cases.json').read_text())
errors=[]
by={x['agent']:x for x in fixtures}
for a in manifest['agents']:
 f=by.get(a['name'])
 if not f or len(f['cases'])<3: errors.append(f"{a['name']} needs 3+ eval cases"); continue
 ids=set()
 for c in f['cases']:
  if c['id'] in ids: errors.append(f"{a['name']} duplicate case id {c['id']}")
  ids.add(c['id'])
  if not c.get('input') or len(c.get('rubric',[]))<2: errors.append(f"{a['name']} has incomplete fixture")
if errors: print('\n'.join(errors)); sys.exit(1)
print(f"OK: {sum(len(x['cases']) for x in fixtures)} prompt/rubric fixtures across {len(fixtures)} agents. Structural only; no model scoring performed.")
