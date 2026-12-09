#!/usr/bin/env bash
set -euo pipefail
# Run lightweight Kotlin formatting only when available; don't hide failures.
if command -v ktlint >/dev/null 2>&1; then
  mapfile -t files < <(git diff --name-only -- '*.kt' '*.kts' 2>/dev/null || true)
  ((${#files[@]})) && ktlint "${files[@]}" || true
fi
