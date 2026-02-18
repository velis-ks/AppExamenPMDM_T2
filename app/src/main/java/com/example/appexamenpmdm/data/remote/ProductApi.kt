package com.example.appexamenpmdm.data.remote


import com.example.appexamenpmdm.data.model.ProductResponse
import retrofit2.http.GET

interface ProductApi {
    @GET("api/products")
    suspend fun getProducts(): ProductResponse
}