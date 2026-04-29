package com.example.skillswapmvp.screens.explore

import com.example.skillswapmvp.data.models.SkillMatch

class ExplorePresenter(
    private var view: ExploreContract.View?,
    private val model: ExploreModel
) : ExploreContract.Presenter {

    private var currentCategory: String = "All"
    private var currentQuery: String = ""

    override fun loadAllMatches() {
        view?.showLoading(true)
        val matches = model.getAllMatches()
        view?.showLoading(false)

        if (matches.isEmpty()) {
            view?.showEmptyState("No skill matches found.")
        } else {
            view?.hideEmptyState()
            view?.showMatches(matches)
        }
    }

    override fun onSearchQueryChanged(query: String) {
        currentQuery = query
        applyFilters()
    }

    override fun onCategorySelected(category: String) {
        currentCategory = category
        applyFilters()
    }

    private fun applyFilters() {
        view?.showLoading(true)

        var results = model.filterByCategory(currentCategory)

        if (currentQuery.isNotBlank()) {
            val lower = currentQuery.lowercase()
            results = results.filter {
                it.name.lowercase().contains(lower) ||
                        it.skillOffered.lowercase().contains(lower) ||
                        it.skillWanted.lowercase().contains(lower)
            }
        }

        view?.showLoading(false)

        if (results.isEmpty()) {
            view?.showEmptyState("No matches found for \"$currentQuery\".")
        } else {
            view?.hideEmptyState()
            view?.showMatches(results)
        }
    }

    override fun onRequestSwapClicked(match: SkillMatch) {
        view?.showRequestSentMessage(match.name)
    }

    override fun detachView() {
        view = null
    }
}