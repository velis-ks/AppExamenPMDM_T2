package com.example.appexamenpmdm.data.remote

import com.example.appexamenpmdm.data.model.PagedResponse
import com.example.appexamenpmdm.data.model.UserDto
import retrofit2.http.GET
import retrofit2.http.Query

interface UserApi {
    @GET("api/users")
    suspend fun getUsers(
        @Query("page") page: Int = 1): PagedResponse<UserDto>


}