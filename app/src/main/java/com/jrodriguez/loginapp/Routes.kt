package com.jrodriguez.loginapp

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    object LoginScreen : Screen()

    @Serializable
    object RegisterScreen : Screen()
}