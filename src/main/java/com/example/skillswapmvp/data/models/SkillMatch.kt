package com.example.skillswapmvp.data.models

data class SkillMatch(
    val userId: String,
    val name: String,
    val course: String,
    val yearLevel: String,
    val skillOffered: String,
    val skillWanted: String,
    val matchPercent: Int
)