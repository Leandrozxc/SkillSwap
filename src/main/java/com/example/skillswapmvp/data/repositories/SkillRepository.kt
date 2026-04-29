package com.example.skillswapmvp.data.repositories

import com.example.skillswapmvp.data.models.SkillMatch

class SkillRepository {

    // Simulated data — in production, fetch from a remote API or local database
    private val allMatches = listOf(
        SkillMatch(
            userId = "u1",
            name = "Jay Vince",
            course = "Business Admin",
            yearLevel = "Year 2",
            skillOffered = "Guitar",
            skillWanted = "Python",
            matchPercent = 95
        ),
        SkillMatch(
            userId = "u2",
            name = "Noe Knight",
            course = "Fine Arts",
            yearLevel = "Year 3",
            skillOffered = "Photography",
            skillWanted = "Web Dev",
            matchPercent = 85
        ),
        SkillMatch(
            userId = "u3",
            name = "Leo Wang",
            course = "Business Admin",
            yearLevel = "Year 3",
            skillOffered = "Spanish",
            skillWanted = "Graphic Design",
            matchPercent = 67
        ),
        SkillMatch(
            userId = "u4",
            name = "Emily Torres",
            course = "Computer Science",
            yearLevel = "Year 1",
            skillOffered = "Mobile Dev",
            skillWanted = "Photography",
            matchPercent = 72
        ),
        SkillMatch(
            userId = "u5",
            name = "Marco Reyes",
            course = "Music",
            yearLevel = "Year 2",
            skillOffered = "Music Theory",
            skillWanted = "Financial Literacy",
            matchPercent = 60
        )
    )

    fun getAllMatches(): List<SkillMatch> = allMatches

    fun searchMatches(query: String): List<SkillMatch> {
        if (query.isBlank()) return allMatches
        val lower = query.lowercase()
        return allMatches.filter {
            it.name.lowercase().contains(lower) ||
                    it.skillOffered.lowercase().contains(lower) ||
                    it.skillWanted.lowercase().contains(lower) ||
                    it.course.lowercase().contains(lower)
        }
    }

    fun filterByCategory(category: String): List<SkillMatch> {
        if (category == "All") return allMatches
        return allMatches.filter {
            it.skillOffered.lowercase().contains(category.lowercase()) ||
                    it.skillWanted.lowercase().contains(category.lowercase())
        }
    }
}