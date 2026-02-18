package com.example.appexamenpmdm.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appexamenpmdm.data.model.UserDto

import com.example.appexamenpmdm.data.remote.UserNetwork
import com.example.appexamenpmdm.data.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    // Instancia del repositorio
    private val repository = UserRepository(UserNetwork.api)

    // Estado inicial: Loading
    var state by mutableStateOf<UiState<List<UserDto>>>(UiState.Loading)
        private set

    init {
        loadUsers()
    }

    fun loadUsers(page: Int = 1) {
        viewModelScope.launch {
            state = UiState.Loading
            state = try {

                val result = repository.getUsers(page)
                UiState.Success(result)
            } catch (e: Exception) {
                UiState.Error(e.message ?: "Error desconocido cargando usuarios")
            }
        }
    }
}