# Real-time Android feature playbook

Select a transport based on delivery semantics and lifecycle. Use FCM for notification/wakeup hints, not as a guaranteed continuous event stream. Keep Room as the UI source of truth when offline behavior matters. Specify event IDs, ordering, replay, dedupe, auth refresh, reconnect budget, and foreground/background behavior before implementation.
