package com.behnamuix.shopflow.features.product_detail.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.behnamuix.shopflow.features.cart.domain.model.CartItem
import com.behnamuix.shopflow.features.cart.domain.usecase.AddToCartUseCase
import com.behnamuix.shopflow.features.product_detail.domain.usecase.GetProductDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val getProductDetailUseCase: GetProductDetailUseCase,
    private val addToCartUseCase: AddToCartUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProductDetailContract.State())
    val state: StateFlow<ProductDetailContract.State> = _state.asStateFlow()

    fun onAction(action: ProductDetailContract.Action) {
        when (action) {
            is ProductDetailContract.Action.LoadProduct -> loadProduct(action.id, action.isPhone)
            is ProductDetailContract.Action.ToggleFavorite -> {
                _state.value = _state.value.copy(isFavorite = !_state.value.isFavorite)
            }
            is ProductDetailContract.Action.AddToCart -> {
                viewModelScope.launch {
                    val product = _state.value.product
                    val phone = _state.value.phone
                    if (product != null) {
                        addToCartUseCase(
                            CartItem(
                                id = product.id,
                                title = product.title,
                                price = product.price,
                                thumbnail = product.thumbnail,
                                discountPercentage = product.discountPercentage,
                                category = product.category,
                                isPhone = false
                            )
                        )
                    } else if (phone != null) {
                        addToCartUseCase(
                            CartItem(
                                id = phone.id,
                                title = phone.title,
                                price = phone.price,
                                thumbnail = phone.thumbnail,
                                discountPercentage = phone.discountPercentage,
                                category = phone.category,
                                isPhone = true
                            )
                        )
                    }
                    _state.value = _state.value.copy(isAddedToCart = true)
                }
            }
            is ProductDetailContract.Action.SelectImage -> {
                _state.value = _state.value.copy(selectedImageIndex = action.index)
            }
        }
    }

    private fun loadProduct(id: Int, isPhone: Boolean) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, errorMessage = null)
            try {
                if (isPhone) {
                    val phone = getProductDetailUseCase.getPhoneById(id)
                    _state.value = _state.value.copy(phone = phone, isLoading = false)
                } else {
                    val product = getProductDetailUseCase.getProductById(id)
                    _state.value = _state.value.copy(product = product, isLoading = false)
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "خطا در دریافت اطلاعات محصول"
                )
            }
        }
    }
}
