package com.example.educoreapp.repository

class LoginRepository {

    fun loginUser(
        username: String,
        password: String
    ): Boolean {

        // Fake login logic
        return username == "admin" && password == "1234"
    }
}