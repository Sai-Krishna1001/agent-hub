# Android Agent Hub

A practical, portable library of AI agents, skills, commands, templates, and workflows for Android teams shipping real-time and offline-first apps.

## Quick start (2 minutes)

```bash
# Install a focused toolkit into the current repository
./scripts/install.sh --bundle realtime-bundle --project

# Or install everything for Claude Code
./scripts/install.sh --bundle all --project
```

Open Claude Code in your project and try `/spec Add live order tracking with reconnect and offline states`. For other tools, start with `AGENTS.md` and copy the relevant files from `agents/` and `skills/`.

## What is included

- 27 focused agents plus an orchestrator, with clear inputs, output formats, permissions, boundaries, and self-checks.
- 15 reusable skills, 8 slash commands, product/architecture/testing/security templates, and delivery playbooks.
- Bundle-based installer, manifest, structural validator, prompt eval fixtures, and CI.
- Static manifest-driven catalog at `docs-site/`.
- Kotlin reference scaffold for live order tracking using WebSocket + FCM + Room concepts.

## First workflow

1. `/spec <ticket>` to turn an idea into acceptance criteria and Android NFRs.
2. `/design <spec>` to choose architecture and define API/UI contracts.
3. `/build <spec>` to implement small increments and request tests/review.
4. `/review`, `/test-plan`, `/chaos`, then `/ship` before release.

The full lifecycle and worked example are documented in [`docs-site/`](docs-site/).

## Validation

```bash
python3 scripts/validate_agents.py
python3 scripts/run_evals.py
cd docs-site && npm install && npm run build
```

For the sample Android app, use Android Studio or an installed Android SDK:

```bash
cd examples/live-order-tracking
gradle assembleDebug testDebugUnitTest
```

The live-order-tracking sample is intentionally a scaffold; see its README for setup and integration boundaries. No Firebase project or signing credentials are included.

For a small playable Compose game, open `examples/star-sprint` in Android Studio or run `gradle assembleDebug` there with Java 17 and Android SDK 35 installed. See [the Star Sprint README](examples/star-sprint/README.md) for details.

## Distribution

`hub.manifest.json` defines bundles, file paths, versions, and dependencies. Install a bundle or selected agents with `scripts/install.sh`; `--global` targets `~/.claude` and `--project` targets the current repo's `.claude` directory. Keep installed files under version control so teams can review updates.

## Known limitations and next steps

- The sample app is a minimal architecture scaffold and has not been verified against a locally installed Android SDK in this environment.
- FCM, Crashlytics, Figma, GitHub, Jira/Linear, and Slack integrations require credentials and MCP configuration supplied by the adopting team.
- Eval cases are starter fixtures; teams should add anonymized real tasks and score outputs in their own CI.
- Docs deployment uses GitHub Actions. In repository Settings → Pages, set the source to **GitHub Actions**.

Contributions: see [`CONTRIBUTING.md`](CONTRIBUTING.md). License: MIT.
