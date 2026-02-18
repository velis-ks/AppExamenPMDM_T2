package com.example.appexamenpmdm.data.model

import com.squareup.moshi.Json

// Esta clase debe coincidir EXACTAMENTE con las llaves del JSON de la API
data class PagedResponse<T>(
    val page: Int,
    @Json(name = "per_page")
    val perPage: Int,
    val total: Int,
    @Json(name = "total_pages")
    val totalPages: Int,
    @Json(name = "results")
    val results: List<T>
)