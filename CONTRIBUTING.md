# Contributing

1. Add or improve a source spec in `agents/` or `skills/`.
2. Keep agent frontmatter complete and permissions minimal; include input, fixed output, method, boundaries, self-check, missing-info rule, and two examples.
3. Add the file to `hub.manifest.json` and the relevant bundle if applicable.
4. Add at least three eval cases for new agents when practical; document fixture limitations.
5. Run `python3 scripts/validate_agents.py` and `python3 scripts/run_evals.py`.
6. Submit a PR with purpose, sample input/output, validation commands, and any safety implications.
