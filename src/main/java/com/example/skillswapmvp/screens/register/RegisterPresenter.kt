package com.example.skillswapmvp.screens.register

class RegisterPresenter(
    private var view: RegisterContract.View?,
    private val model: RegisterModel
) : RegisterContract.Presenter {

    override fun onRegisterClicked(
        username: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {
        view?.clearErrors()

        if (username.isBlank()) {
            view?.showUsernameError("Username is required.")
            return
        }

        if (username.length < 3) {
            view?.showUsernameError("Username must be at least 3 characters.")
            return
        }

        if (email.isBlank()) {
            view?.showEmailError("University email is required.")
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            view?.showEmailError("Please enter a valid email address.")
            return
        }

        if (password.isBlank()) {
            view?.showPasswordError("Password is required.")
            return
        }

        if (password.length < 6) {
            view?.showPasswordError("Password must be at least 6 characters.")
            return
        }

        if (confirmPassword != password) {
            view?.showConfirmPasswordError("Passwords do not match.")
            return
        }

        view?.showLoading(true)

        val success = model.register(username, email, password)

        view?.showLoading(false)

        if (success) {
            view?.navigateToLogin()
        } else {
            view?.showRegisterError("An account with this email already exists.")
        }
    }

    override fun onPasswordChanged(password: String) {
        val strength = when {
            password.length < 6 -> "Weak"
            password.length < 10 -> "Medium"
            password.any { it.isDigit() } && password.any { !it.isLetterOrDigit() } -> "Strong"
            else -> "Medium"
        }
        view?.showPasswordStrength(strength)
    }

    override fun onLoginClicked() {
        // Navigation handled by the View (Activity)
    }

    override fun detachView() {
        view = null
    }
}
