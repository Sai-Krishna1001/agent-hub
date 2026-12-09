#!/usr/bin/env bash
set -euo pipefail
# Defense in depth. Also configure tool permissions and secret scanning in CI.
input="$(cat)"
if grep -Eiq 'google-services\.json|\.(jks|keystore)([" ]|$)|(^|/)generated/' <<<"$input"; then
  echo 'Blocked write to generated output or credential-bearing Android file.' >&2
  exit 2
fi
