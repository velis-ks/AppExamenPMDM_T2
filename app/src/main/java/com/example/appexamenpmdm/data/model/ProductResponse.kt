package com.example.appexamenpmdm.data.model

import com.squareup.moshi.Json

data class ProductResponse(
    @Json(name = "results")
    val results: List<Product>
)
