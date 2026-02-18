package com.example.appexamenpmdm.data.model

import com.squareup.moshi.Json

data class UserDto(
    val _id: String? = null,
    val id: Int? = null,
    @Json(name = "first_name") val firstName: String,
    @Json(name = "last_name") val lastName: String,
    val username: String,
    val email: String? = null,
    val image: String,
    val password: String? = null
)
