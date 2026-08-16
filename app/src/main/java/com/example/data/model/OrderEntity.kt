package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class OrderStatus(val title: String, val stepIndex: Int) {
    PENDING("Pending", 0),
    PROCESSING("Processing", 1),
    COMPLETED("Completed", 2),
    CANCELLED("Cancelled", -1)
}

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey
    val orderId: String,
    val playerUid: String,
    val playerName: String,
    val packageName: String,
    val diamondAmount: Int,
    val priceBdt: Double,
    val paymentType: String,
    val senderPhone: String,
    val trxId: String,
    val status: OrderStatus,
    val createdAt: Long = System.currentTimeMillis(),
    val notes: String = "Automated Free Fire Direct Server Top-Up"
)
