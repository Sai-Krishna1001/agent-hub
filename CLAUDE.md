# Claude Code conventions

Read `AGENTS.md` first. Use `.claude/agents/` for focused tasks, `.claude/skills/` for reusable procedures, and `.claude/commands/` for explicit lifecycle handoffs.

## Module map
- `examples/live-order-tracking`: reference Android scaffold
- `agents/`: human-readable agent specs and changelogs
- `skills/`: shared skill sources
- `templates/`: reusable delivery artifacts

## Gradle checks
Run `./gradlew ktlintCheck detekt lint testDebugUnitTest` when those tasks exist. Never claim a task passed unless its command ran successfully. Keep credentials out of the repository.

## Definition of done
Acceptance criteria, real-time failure states, offline behavior, tests, security implications, and known limitations are reported. Review/security agents must not edit files.
