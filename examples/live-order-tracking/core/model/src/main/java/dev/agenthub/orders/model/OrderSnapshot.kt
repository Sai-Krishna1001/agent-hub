package dev.agenthub.orders.model

/** Last accepted server state. Sequence is monotonic per order when guaranteed by the API. */
data class OrderSnapshot(
    val orderId: String,
    val status: String,
    val sequence: Long,
    val updatedAtEpochMillis: Long,
)
