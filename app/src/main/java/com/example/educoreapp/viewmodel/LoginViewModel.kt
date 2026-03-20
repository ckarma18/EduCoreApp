package com.example.educoreapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*
import com.example.educoreapp.repository.LoginRepository

class LoginViewModel : ViewModel() {

    private val repository = LoginRepository()

    var loginSuccess by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf("")
        private set

    fun login(username: String, password: String) {

        if (username.isEmpty() || password.isEmpty()) {
            errorMessage = "Fields cannot be empty"
            return
        }

        val result = repository.loginUser(username, password)

        if (result) {
            loginSuccess = true
        } else {
            errorMessage = "Invalid credentials"
        }
    }
}