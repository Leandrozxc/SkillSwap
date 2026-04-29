package com.example.skillswapmvp.screens.login

import com.example.skillswapmvp.data.models.User
import com.example.skillswapmvp.data.repositories.AuthRepository

class LoginModel {
    private val repository = AuthRepository()

    fun login(email: String, password: String): Boolean {
        return repository.login(email, password) != null
    }
}