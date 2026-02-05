package com.accountilibuddy.model

data class User(
    val uid: String = "",
    val email: String = "",
    val username: String = "",
    val profilePhotoUrl: String? = null,
    val friends: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis()
)

data class Friend(
    val uid: String = "",
    val username: String = "",
    val profilePhotoUrl: String? = null,
    val isOnline: Boolean = false,
    val currentChallengeId: String? = null
)