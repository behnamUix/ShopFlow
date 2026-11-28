package com.behnamuix.shopflow.features.cart.data.repository

import com.behnamuix.shopflow.core.database.dao.CartDao
import com.behnamuix.shopflow.core.database.entity.CartEntity
import com.behnamuix.shopflow.features.cart.domain.model.CartItem
import com.behnamuix.shopflow.features.cart.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val cartDao: CartDao
) : CartRepository {

    override fun getCartItems(): Flow<List<CartItem>> {
        return cartDao.getCartItems().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun addToCart(item: CartItem) {
        val existing = cartDao.getCartItemById(item.id)
        if (existing != null) {
            cartDao.updateQuantity(item.id, existing.quantity + 1)
        } else {
            cartDao.insertOrUpdateItem(item.toEntity())
        }
    }

    override suspend fun updateQuantity(id: Int, quantity: Int) {
        if (quantity <= 0) {
            cartDao.deleteCartItem(id)
        } else {
            cartDao.updateQuantity(id, quantity)
        }
    }

    override suspend fun deleteCartItem(id: Int) {
        cartDao.deleteCartItem(id)
    }

    override suspend fun clearCart() {
        cartDao.clearCart()
    }

    private fun CartEntity.toDomainModel(): CartItem {
        return CartItem(
            id = id,
            title = title,
            price = price,
            thumbnail = thumbnail,
            quantity = quantity,
            discountPercentage = discountPercentage,
            category = category,
            isPhone = isPhone
        )
    }

    private fun CartItem.toEntity(): CartEntity {
        return CartEntity(
            id = id,
            title = title,
            price = price,
            thumbnail = thumbnail,
            quantity = quantity,
            discountPercentage = discountPercentage,
            category = category,
            isPhone = isPhone
        )
    }
}
