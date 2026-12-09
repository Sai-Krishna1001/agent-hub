package dev.agenthub.orders.feature

import dev.agenthub.orders.model.OrderSnapshot

/** UI-facing state preserves cached data while exposing connection freshness. */
data class OrderUiState(
    val snapshot: OrderSnapshot? = null,
    val isConnecting: Boolean = false,
    val isOffline: Boolean = false,
    val errorMessage: String? = null,
)
