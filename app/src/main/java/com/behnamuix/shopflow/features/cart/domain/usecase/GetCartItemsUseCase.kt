package com.behnamuix.shopflow.features.cart.domain.usecase

import com.behnamuix.shopflow.features.cart.domain.model.CartItem
import com.behnamuix.shopflow.features.cart.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCartItemsUseCase @Inject constructor(
    private val repository: CartRepository
) {
    operator fun invoke(): Flow<List<CartItem>> {
        return repository.getCartItems()
    }
}
