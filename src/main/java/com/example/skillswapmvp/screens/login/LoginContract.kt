package com.example.skillswapmvp.screens.login

interface LoginContract {

    interface View {
        fun showSuccessMessage()
        fun showInvalidCredentialMessage()
        fun showEmptyMessage()
        fun navigateToHomeScreen()
    }

    interface Presenter {
        fun login(username: String, password: String)
    }
}