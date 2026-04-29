package com.example.skillswapmvp.data.repositories

import com.example.skillswapmvp.data.models.User

class AuthRepository {

    // Simulated user store for demo purposes
    private val registeredUsers = mutableListOf(
        User(
            id = "001",
            username = "leandromiguel",
            universityEmail = "leandro@university.edu",
            password = "2006",
            skillsOffered = listOf("Python Programming", "Web Dev"),
            skillsWanted = listOf("Guitar", "Cooking")
        )
    )

    fun login(email: String, password: String): User? {
        return registeredUsers.find {
            it.universityEmail == email
            it.password == password
        }
    }

    fun register(username: String, email: String, password: String): Boolean {
        val alreadyExists = registeredUsers.any {
            it.universityEmail == email
            it.password == password
        }
        if (alreadyExists) return false
        val newUser = User(
            id = (registeredUsers.size + 1).toString(),
            username = username,
            universityEmail = email,
            password = password
        )
        registeredUsers.add(newUser)
        return true
    }
}