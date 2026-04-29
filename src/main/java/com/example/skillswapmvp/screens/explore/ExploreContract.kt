package com.example.skillswapmvp.screens.explore

import com.example.skillswapmvp.data.models.SkillMatch

interface ExploreContract {

    interface View {
        fun showMatches(matches: List<SkillMatch>)
        fun showEmptyState(message: String)
        fun hideEmptyState()
        fun showLoading(isLoading: Boolean)
        fun showRequestSentMessage(userName: String)
    }

    interface Presenter {
        fun loadAllMatches()
        fun onSearchQueryChanged(query: String)
        fun onCategorySelected(category: String)
        fun onRequestSwapClicked(match: SkillMatch)
        fun detachView()
    }
}