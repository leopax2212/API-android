package com.form.restapi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.form.restapi.api.ApiClient
import com.form.restapi.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {

    val api = ApiClient.productApi

    private val _products = MutableStateFlow<List<Product>>(
        emptyList())

    val products : StateFlow<List<Product>> =
        _products.asStateFlow()

    fun loadProducts() {
        viewModelScope.launch {
            val response = api.getProduct()
            _products.value = response.products
        }
    }
}