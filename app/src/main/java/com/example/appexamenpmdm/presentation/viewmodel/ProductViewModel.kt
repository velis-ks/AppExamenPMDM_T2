package com.example.appexamenpmdm.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appexamenpmdm.data.repository.ProductRepository
import com.example.appexamenpmdm.data.remote.ProductNetwork

import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository(ProductNetwork.api)

    var state by mutableStateOf<ProductUiState>(ProductUiState.Loading)
        private set

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            state = ProductUiState.Loading
            state = try {
                val result = repository.getProducts()
                ProductUiState.Success(result)
            } catch (e: Exception) {
                ProductUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }
}