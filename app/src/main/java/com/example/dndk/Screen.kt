package com.example.dndk

// Lớp sealed dùng để định nghĩa các "màn hình" (route) trong Navigation Compose
sealed class Screen(val route: String) {
    object Signin : Screen("signin")
    object Signup : Screen("signup")
    object Home : Screen("home")
}
