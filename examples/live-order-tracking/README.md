# Live order tracking sample

Minimal multi-module Kotlin/Compose scaffold (`:app`, `:feature:orders`, `:core:model`) illustrating where a WebSocket foreground stream, FCM wake-up hint, and Room-backed source of truth belong. This is not a production backend client; it intentionally contains no credentials, Firebase config, or signing material.

Defaults: min SDK 26, target SDK 35. Before using in a product, define the server event contract, authentication refresh, replay/cursor policy, foreground behavior, notification UX, location privacy, Room migrations, and telemetry retention. FCM is not a continuous transport.

Build with `gradle assembleDebug testDebugUnitTest` in an Android SDK environment with Gradle 8.9 and Java 17.
