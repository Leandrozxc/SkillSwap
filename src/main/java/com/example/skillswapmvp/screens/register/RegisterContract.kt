package com.example.skillswapmvp.screens.register

interface RegisterContract {

    interface View {
        fun showUsernameError(message: String)
        fun showEmailError(message: String)
        fun showPasswordError(message: String)
        fun showConfirmPasswordError(message: String)
        fun showRegisterError(message: String)
        fun showLoading(isLoading: Boolean)
        fun showPasswordStrength(level: String)
        fun navigateToLogin()
        fun clearErrors()
    }

    interface Presenter {
        fun onRegisterClicked(
            username: String,
            email: String,
            password: String,
            confirmPassword: String
        )
        fun onPasswordChanged(password: String)
        fun onLoginClicked()
        fun detachView()
    }
}