package com.behnamuix.shopflow.features.cart.domain.repository

import com.behnamuix.shopflow.features.cart.domain.model.CartItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun getCartItems(): Flow<List<CartItem>>
    suspend fun addToCart(item: CartItem)
    suspend fun updateQuantity(id: Int, quantity: Int)
    suspend fun deleteCartItem(id: Int)
    suspend fun clearCart()
}
