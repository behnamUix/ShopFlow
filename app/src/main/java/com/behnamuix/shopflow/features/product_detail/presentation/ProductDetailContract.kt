package com.behnamuix.shopflow.features.product_detail.presentation

import com.behnamuix.shopflow.features.home.domain.model.PhoneModel
import com.behnamuix.shopflow.features.home.domain.model.ProductModel

object ProductDetailContract {
    data class State(
        val product: ProductModel? = null,
        val phone: PhoneModel? = null,
        val isLoading: Boolean = true,
        val errorMessage: String? = null,
        val isFavorite: Boolean = false,
        val isAddedToCart: Boolean = false,
        val selectedImageIndex: Int = 0
    )

    sealed interface Action {
        data class LoadProduct(val id: Int, val isPhone: Boolean) : Action
        data object ToggleFavorite : Action
        data object AddToCart : Action
        data class SelectImage(val index: Int) : Action
    }
}
