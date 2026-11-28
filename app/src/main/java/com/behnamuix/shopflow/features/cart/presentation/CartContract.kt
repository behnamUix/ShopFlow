package com.behnamuix.shopflow.features.cart.presentation

import com.behnamuix.shopflow.features.cart.domain.model.CartItem

object CartContract {
    data class State(
        val items: List<CartItem> = emptyList(),
        val isLoading: Boolean = false,
        val errorMessage: String? = null
    ) {
        val rawTotalPrice: Long
            get() = items.sumOf { (it.price * 269_000 * it.quantity).toLong() }

        val totalDiscount: Long
            get() = items.sumOf { 
                val price = (it.price * 269_000 * it.quantity).toLong()
                (price * (it.discountPercentage / 100.0)).toLong()
            }

        val payableAmount: Long
            get() = rawTotalPrice - totalDiscount

        val discountPercentage: Int
            get() = if (rawTotalPrice > 0) ((totalDiscount.toDouble() / rawTotalPrice.toDouble()) * 100).toInt() else 0
    }

    sealed interface Action {
        data class IncreaseQuantity(val id: Int, val currentQuantity: Int) : Action
        data class DecreaseQuantity(val id: Int, val currentQuantity: Int) : Action
        data class RemoveItem(val id: Int) : Action
        data object ClearCart : Action
    }
}
