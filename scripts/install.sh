#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
BUNDLE=""; AGENT_LIST=""; MODE=""
while (($#)); do
  case "$1" in
    --bundle) BUNDLE="${2:?bundle name required}"; shift 2;;
    --agents) AGENT_LIST="${2:?comma-separated agent names required}"; shift 2;;
    --global) MODE=global; shift;;
    --project) MODE=project; shift;;
    -h|--help) echo 'Usage: scripts/install.sh (--bundle NAME | --agents a,b) (--global | --project)'; exit 0;;
    *) echo "Unknown option: $1" >&2; exit 2;;
  esac
done
[[ -n "$MODE" ]] || { echo 'Choose --global or --project' >&2; exit 2; }
[[ -n "$BUNDLE" || -n "$AGENT_LIST" ]] || { echo 'Choose --bundle or --agents' >&2; exit 2; }
python3 - "$ROOT" "$MODE" "$BUNDLE" "$AGENT_LIST" <<'PY'
import json,sys,shutil
from pathlib import Path
root=Path(sys.argv[1]); mode,bundle,agent_arg=sys.argv[2:]
m=json.loads((root/'hub.manifest.json').read_text())
if bundle:
 if bundle not in m['bundles']: raise SystemExit(f"Unknown bundle {bundle}; choose {', '.join(m['bundles'])}")
 agents=m['bundles'][bundle]
else: agents=[x for x in agent_arg.split(',') if x]
known={a['name'] for a in m['agents']}
unknown=set(agents)-known
if unknown: raise SystemExit('Unknown agents: '+', '.join(sorted(unknown)))
target=(Path.home()/'.claude' if mode=='global' else Path.cwd()/'.claude')
target.mkdir(parents=True,exist_ok=True)
def copy(src,dst):
 s=root/src; d=target/dst; d.parent.mkdir(parents=True,exist_ok=True); shutil.copy2(s,d)
for name in agents:
 a=next(x for x in m['agents'] if x['name']==name); copy(a['path'],f"agents/{name}.md")
for s in m['skills']: copy(s['path'],f"skills/{s['name']}/SKILL.md")
for c in m['commands']: copy(c['path'],f"commands/{c['name']}.md")
print(f"Installed {len(agents)} agents, {len(m['skills'])} skills, and {len(m['commands'])} commands to {target}")
PY
