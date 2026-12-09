# Sample architecture boundaries

This sample keeps the UI shell intentionally small. It separates `:app`, `:feature:orders`, and `:core:model`; production code can add `:core:database` and `:core:network` modules as needed.

## Event contract

```json
{"id":"evt-123","orderId":"ord-9","sequence":42,"occurredAt":"2026-01-01T12:00:00Z","type":"CourierLocationUpdated","payload":{"lat":0.0,"lon":0.0}}
```

The backend must define replay/cursor support and whether sequence is monotonic per order. The client should validate IDs and bounds, deduplicate by event ID, reject older sequence values, persist accepted state transactionally, and render from Room. Location precision and retention must match product privacy requirements.

## Lifecycle policy

- Foreground order screen: connect to an authenticated WebSocket while the screen/session is active, with bounded exponential backoff plus jitter and a heartbeat tuned to server policy.
- App backgrounded: close the socket unless a user-visible, policy-compliant foreground service is justified. Use FCM as a hint to refresh state, not as a durable stream.
- Offline: keep last-known Room state and freshness timestamp visible; queue user mutations only when idempotency and conflict policy exist.
- Process death: restore from Room and reconnect when the user returns; do not rely on in-memory event buffers.

## Suggested modules

`app -> feature:orders -> domain -> data -> core:database/core:network`. Keep Android framework types out of domain models. Use WorkManager for deferrable synchronization, not continuous low-latency delivery.
