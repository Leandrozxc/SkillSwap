package com.example.skillswapmvp.screens.register

import com.example.skillswapmvp.data.repositories.AuthRepository

class RegisterModel {
    private val repository = AuthRepository()

    fun register(username: String, email: String, password: String): Boolean {
        return repository.register(username, email, password)
    }
}