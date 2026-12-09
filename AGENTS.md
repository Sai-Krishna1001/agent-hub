# Android Agent Hub instructions

Use Kotlin, Compose + Material 3, lifecycle-aware Flow collection, unidirectional state, and repository boundaries by default. For real-time features, state the transport trade-off, lifecycle owner, reconnect policy, ordering/idempotency rules, offline source of truth, and battery/data implications.

## Working agreements
- Ask for missing product/API constraints; mark assumptions explicitly.
- Inspect existing module conventions before proposing changes.
- Keep secrets, keystores, signing files, and `google-services.json` out of git.
- Reviewers are read-only. Implementers change only the requested scope.
- Run the project's actual checks before claiming completion; report commands and failures.
- Use the fixed output formats defined in each agent spec.

## Suggested checks
`./gradlew ktlintCheck detekt lint testDebugUnitTest`

## Definition of done
Acceptance criteria addressed; loading/error/empty/live/offline states covered; tests appropriate to changed layer; migration and security implications documented; no unverified completion claims.
