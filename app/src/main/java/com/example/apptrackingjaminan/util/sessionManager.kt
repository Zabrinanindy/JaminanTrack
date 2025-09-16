package com.example.apptrackingjaminan.utils

import android.content.Context
import android.content.SharedPreferences

class sessionManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    companion object {
        const val KEY_IS_LOGGED_IN = "is_logged_in"
        const val KEY_EMAIL = "user_email"
    }

    fun setNama(nama: String) {
        prefs.edit().putString("nama", nama).apply()
    }

    fun getNama(): String {
        return prefs.getString("nama", "") ?: ""
    }

    fun setEmail(email: String) {
        prefs.edit().putString("email", email).apply()
    }

    fun getEmail(): String {
        return prefs.getString("email", "") ?: ""
    }

    fun setPassword(password: String) {
        prefs.edit().putString("password", password).apply()
    }

    fun getPassword(): String {
        return prefs.getString("password", "") ?: ""
    }

    fun login(email: String) {
        prefs.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, true)
            putString(KEY_EMAIL, email)
            apply()
        }
    }

    fun logout() {
        prefs.edit().clear().apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getUserEmail(): String? {
        return prefs.getString(KEY_EMAIL, null)
    }
}
