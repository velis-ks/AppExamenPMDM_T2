package com.example.appexamenpmdm.presentation.viewmodel

import com.example.appexamenpmdm.data.model.Product

sealed interface ProductUiState {
    object Loading : ProductUiState
    data class Success(val products: List<Product>) : ProductUiState
    data class Error(val message: String) : ProductUiState
}