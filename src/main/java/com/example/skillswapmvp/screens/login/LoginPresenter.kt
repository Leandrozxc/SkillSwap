package com.example.skillswapmvp.screens.login

class LoginPresenter(
    private var view: LoginContract.View,
    private val model: LoginModel
) : LoginContract.Presenter {

     override fun login(username: String, password: String) {
        if (username.isEmpty() || password.isEmpty()) {
            view.showEmptyMessage()
            return
        }

        if (model.login(username, password)) {
            view.showSuccessMessage()
            view.navigateToHomeScreen()
        } else {
            view.showInvalidCredentialMessage()
        }
    }
}