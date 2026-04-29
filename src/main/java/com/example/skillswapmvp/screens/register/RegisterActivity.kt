package com.example.skillswapmvp.screens.register

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswapmvp.R
import com.example.skillswapmvp.screens.login.LoginActivity

class RegisterActivity : AppCompatActivity(), RegisterContract.View {

    private lateinit var presenter: RegisterContract.Presenter

    private lateinit var etUsername: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var tvPasswordStrength: TextView
    private lateinit var btnRegister: Button
    private lateinit var tvLoginInstead: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvRegisterError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Bind views
        etUsername = findViewById(R.id.etUsername)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        tvPasswordStrength = findViewById(R.id.tvPasswordStrength)
        btnRegister = findViewById(R.id.btnRegister)
        tvLoginInstead = findViewById(R.id.tvLoginInstead)
        progressBar = findViewById(R.id.progressBar)
        tvRegisterError = findViewById(R.id.tvRegisterError)

        // Attach presenter
        presenter = RegisterPresenter(this, RegisterModel())

        // Observe password changes for strength indicator
        etPassword.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                presenter.onPasswordChanged(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()
            presenter.onRegisterClicked(username, email, password, confirmPassword)
        }

        tvLoginInstead.setOnClickListener {
            presenter.onLoginClicked()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    // --- RegisterContract.View implementations ---

    override fun showUsernameError(message: String) {
        etUsername.error = message
        etUsername.requestFocus()
    }

    override fun showEmailError(message: String) {
        etEmail.error = message
        etEmail.requestFocus()
    }

    override fun showPasswordError(message: String) {
        etPassword.error = message
        etPassword.requestFocus()
    }

    override fun showConfirmPasswordError(message: String) {
        etConfirmPassword.error = message
        etConfirmPassword.requestFocus()
    }

    override fun showRegisterError(message: String) {
        tvRegisterError.text = message
        tvRegisterError.visibility = View.VISIBLE
    }

    override fun showLoading(isLoading: Boolean) {
        progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        btnRegister.isEnabled = !isLoading
    }

    override fun showPasswordStrength(level: String) {
        tvPasswordStrength.text = level
        tvPasswordStrength.visibility = View.VISIBLE
    }

    override fun navigateToLogin() {
        Toast.makeText(this, "Registration successful! Please log in.", Toast.LENGTH_LONG).show()
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    override fun clearErrors() {
        etUsername.error = null
        etEmail.error = null
        etPassword.error = null
        etConfirmPassword.error = null
        tvRegisterError.visibility = View.GONE
    }

    override fun onDestroy() {
        presenter.detachView()
        super.onDestroy()
    }
}