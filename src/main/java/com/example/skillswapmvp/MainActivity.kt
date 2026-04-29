package com.example.skillswapmvp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.skillswapmvp.screens.login.LoginActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Redirect immediately to LoginActivity as the app entry point
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}