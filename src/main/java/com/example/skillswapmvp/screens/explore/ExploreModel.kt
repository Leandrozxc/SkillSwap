package com.example.skillswapmvp.screens.explore

import com.example.skillswapmvp.data.models.SkillMatch
import com.example.skillswapmvp.data.repositories.SkillRepository

class ExploreModel {
    private val repository = SkillRepository()

    fun getAllMatches(): List<SkillMatch> {
        return repository.getAllMatches()
    }

    fun filterByCategory(category: String): List<SkillMatch> {
        return repository.filterByCategory(category)
    }
}