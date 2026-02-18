package com.example.appexamenpmdm.data.repository

import com.example.appexamenpmdm.data.model.UserDto
import com.example.appexamenpmdm.data.remote.UserApi

class UserRepository(private val api: UserApi) {

    suspend fun getUsers(page: Int = 1): List<UserDto> {
        return api.getUsers(page).results
    }
}