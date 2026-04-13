package com.brath.mindful.data.models

data class User(
    val uid: String = "",
    val email: String = "",
    val displayName: String = "",
    val streaks: Int = 0,
    val settings: UserSettings = UserSettings()
)

data class UserSettings(
    val hapticsEnabled: Boolean = true,
    val wearOsLinked: Boolean = false,
    val theme: String = "auto"
)
