package com.example.apptrackingjaminan.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apptrackingjaminan.R
import com.example.apptrackingjaminan.data.user.DummyUserData
import com.example.apptrackingjaminan.ui.main.MainActivity
import com.example.apptrackingjaminan.ui.register.RegisterActivity
import com.example.apptrackingjaminan.utils.sessionManager
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    private lateinit var emailEditText: TextInputEditText
    private lateinit var passwordEditText: TextInputEditText
    private lateinit var loginButton: Button
    private lateinit var registerText: TextView
    private lateinit var sessionManager: sessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Inisialisasi SessionManager
        sessionManager = sessionManager(this)
        if (sessionManager.isLoggedIn()) {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Inisialisasi view
        emailEditText = findViewById(R.id.emailEditText)
        passwordEditText = findViewById(R.id.passwordEditText)
        loginButton = findViewById(R.id.loginButton)
        registerText = findViewById(R.id.btn_register)

        // Tombol Login
        loginButton.setOnClickListener {
            val emailInput = emailEditText.text.toString().trim()
            val passwordInput = passwordEditText.text.toString().trim()

            val matchedUser = DummyUserData.users.find { user ->
                user.email == emailInput && user.password == passwordInput
            }

            if (matchedUser != null) {
                // Simpan session login
                sessionManager.login(matchedUser.email)

                // Arahkan ke MainActivity
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Akun tidak ditemukan!", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol "Belum punya akun?"
        registerText.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}
