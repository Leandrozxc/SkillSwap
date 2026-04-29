package com.example.skillswapmvp.data.models

data class User(
    val id: String,
    val username: String,
    val universityEmail: String,
    val password: String,
    val skillsOffered: List<String> = emptyList(),
    val skillsWanted: List<String> = emptyList()
)