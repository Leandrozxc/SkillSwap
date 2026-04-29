package com.example.skillswapmvp.screens.login

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswapmvp.R
import com.example.skillswapmvp.screens.explore.ExploreActivity

class LoginActivity : AppCompatActivity(), LoginContract.View {

    private lateinit var presenter: LoginContract.Presenter

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvForgotPassword: TextView
    private lateinit var tvRegisterNow: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvForgotPassword = findViewById(R.id.tvForgotPassword)
        tvRegisterNow = findViewById(R.id.tvRegisterNow)

        // Attach presenter
        presenter = LoginPresenter(this, LoginModel())

        btnLogin.setOnClickListener {
            val username = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            presenter.login(username, password)
        }
    }

    override fun showSuccessMessage() = Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()
    override fun showInvalidCredentialMessage() = Toast.makeText(this, "Invalid credentials!", Toast.LENGTH_SHORT).show()
    override fun showEmptyMessage() = Toast.makeText(this, "Fields cannot be empty!", Toast.LENGTH_SHORT).show()
    override fun navigateToHomeScreen() {
        startActivity(Intent(this, ExploreActivity::class.java))
    }
}