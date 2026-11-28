package com.behnamuix.shopflow.features.product_detail.domain.usecase

import com.behnamuix.shopflow.features.home.domain.model.PhoneModel
import com.behnamuix.shopflow.features.home.domain.model.ProductModel
import com.behnamuix.shopflow.features.home.domain.repository.HomeRepository
import javax.inject.Inject

class GetProductDetailUseCase @Inject constructor(
    private val repository: HomeRepository
) {
    suspend fun getProductById(id: Int): ProductModel? {
        val products = repository.getProduct()
        return products.find { it.id == id } ?: products.firstOrNull()
    }

    suspend fun getPhoneById(id: Int): PhoneModel? {
        val phones = repository.getPhones()
        return phones.find { it.id == id } ?: phones.firstOrNull()
    }
}
