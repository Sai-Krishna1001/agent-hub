---
name: gherkin-from-requirements
description: Convert acceptance criteria into concise Given/When/Then scenarios, including failure and recovery paths.
---

# gherkin-from-requirements

## Use when
Convert acceptance criteria into concise Given/When/Then scenarios, including failure and recovery paths.

## Procedure
1. Read the relevant ticket, existing code, and repository conventions.
2. Ask for missing information that changes behavior; explicitly label safe assumptions.
3. Apply the smallest reusable pattern that fits the project.
4. Include real-time lifecycle, offline, battery, data, and privacy implications when relevant.
5. Return the requested artifact, evidence, and unresolved decisions.

## Output checklist
- Scope and assumptions are explicit.
- Failure and recovery behavior is covered.
- No secrets or user data are exposed.
- Validation is reported accurately.
