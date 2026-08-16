package com.example.data.local

import com.example.data.model.OrderEntity
import kotlinx.coroutines.flow.Flow

class OrderRepository(private val orderDao: OrderDao) {
    val allOrders: Flow<List<OrderEntity>> = orderDao.getAllOrders()

    suspend fun getOrderById(orderId: String): OrderEntity? {
        return orderDao.getOrderById(orderId)
    }

    fun searchOrders(query: String): Flow<List<OrderEntity>> {
        return orderDao.searchOrders(query)
    }

    suspend fun insertOrder(order: OrderEntity) {
        orderDao.insertOrder(order)
    }

    suspend fun updateOrder(order: OrderEntity) {
        orderDao.updateOrder(order)
    }

    suspend fun deleteOrder(orderId: String) {
        orderDao.deleteOrder(orderId)
    }
}
