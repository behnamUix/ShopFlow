package com.behnamuix.shopflow.features.cart.domain.usecase

import com.behnamuix.shopflow.features.cart.domain.repository.CartRepository
import javax.inject.Inject

class UpdateCartQuantityUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(id: Int, quantity: Int) {
        repository.updateQuantity(id, quantity)
    }
}
