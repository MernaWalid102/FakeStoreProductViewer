package com.example.fakestoreproductviewer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fakestoreproductviewer.core.Result
import com.example.fakestoreproductviewer.model.Product
import com.example.fakestoreproductviewer.network.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _state = MutableStateFlow<Result<List<Product>>>(Result.Loading)
    val state: StateFlow<Result<List<Product>>> = _state

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            try {
                _state.value = Result.Loading
                val products = ApiClient.api.getProducts()
                _state.value = Result.Success(products)
            } catch (e: Exception) {
                _state.value = Result.Error("Failed to load products: ${e.localizedMessage}")
            }
        }
    }


}

