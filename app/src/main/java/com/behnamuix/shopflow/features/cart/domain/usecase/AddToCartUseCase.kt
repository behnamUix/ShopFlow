package com.behnamuix.shopflow.features.cart.domain.usecase

import com.behnamuix.shopflow.features.cart.domain.model.CartItem
import com.behnamuix.shopflow.features.cart.domain.repository.CartRepository
import javax.inject.Inject

class AddToCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(item: CartItem) {
        repository.addToCart(item)
    }
}
