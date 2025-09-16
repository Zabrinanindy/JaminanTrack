package com.example.apptrackingjaminan.data.user

data class UserData(
    val userName: String,
    val password: String,
    val email: String
)

object DummyUserData {
    val users = mutableListOf(
        UserData("Zabrina Nindy", "123", "nindy@email.com"),
        UserData("user", "password456", "user@email.com"),
        UserData("admin", "admin123", "admin@email.com")
    )
}
