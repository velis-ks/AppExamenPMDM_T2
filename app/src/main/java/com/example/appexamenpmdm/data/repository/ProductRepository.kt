package com.example.appexamenpmdm.data.repository

import com.example.appexamenpmdm.data.model.Product
import com.example.appexamenpmdm.data.remote.ProductApi
import com.example.appexamenpmdm.data.remote.ProductNetwork.api

class ProductRepository(api1: ProductApi) {
    suspend fun getProducts(): List<Product> {
        return api.getProducts().results
    }
}