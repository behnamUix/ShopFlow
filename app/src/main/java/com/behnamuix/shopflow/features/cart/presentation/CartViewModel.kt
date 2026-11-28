package com.behnamuix.shopflow.features.cart.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.behnamuix.shopflow.features.cart.domain.usecase.ClearCartUseCase
import com.behnamuix.shopflow.features.cart.domain.usecase.DeleteCartItemUseCase
import com.behnamuix.shopflow.features.cart.domain.usecase.GetCartItemsUseCase
import com.behnamuix.shopflow.features.cart.domain.usecase.UpdateCartQuantityUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val getCartItemsUseCase: GetCartItemsUseCase,
    private val updateCartQuantityUseCase: UpdateCartQuantityUseCase,
    private val deleteCartItemUseCase: DeleteCartItemUseCase,
    private val clearCartUseCase: ClearCartUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CartContract.State())
    val state: StateFlow<CartContract.State> = _state.asStateFlow()

    init {
        loadCartItems()
    }

    fun onAction(action: CartContract.Action) {
        when (action) {
            is CartContract.Action.IncreaseQuantity -> {
                viewModelScope.launch {
                    updateCartQuantityUseCase(action.id, action.currentQuantity + 1)
                }
            }
            is CartContract.Action.DecreaseQuantity -> {
                viewModelScope.launch {
                    updateCartQuantityUseCase(action.id, action.currentQuantity - 1)
                }
            }
            is CartContract.Action.RemoveItem -> {
                viewModelScope.launch {
                    deleteCartItemUseCase(action.id)
                }
            }
            is CartContract.Action.ClearCart -> {
                viewModelScope.launch {
                    clearCartUseCase()
                }
            }
        }
    }

    private fun loadCartItems() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            getCartItemsUseCase()
                .catch { e ->
                    _state.value = _state.value.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "خطا در دریافت اطلاعات سبد خرید"
                    )
                }
                .collect { items ->
                    _state.value = _state.value.copy(
                        items = items,
                        isLoading = false,
                        errorMessage = null
                    )
                }
        }
    }
}
