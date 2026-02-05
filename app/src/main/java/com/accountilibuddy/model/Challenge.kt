package com.accountilibuddy.model

enum class ChallengeStatus {
    PENDING,      // Created, waiting for mutual acceptance
    ACTIVE,       // Both accepted, countdown running
    COMPLETED,    // Both successfully completed
    FAILED,       // One or both failed
    CANCELLED     // Cancelled before start
}

data class Challenge(
    val id: String = "",
    val creatorId: String = "",
    val creatorUsername: String = "",
    val recipientId: String = "",
    val recipientUsername: String = "",
    val targetApps: List<String> = emptyList(), // Package names like "com.instagram.android"
    val durationHours: Int = 1,
    val startTime: Long = 0, // Timestamp when countdown starts
    val endTime: Long = 0,   // Calculated startTime + duration
    val status: ChallengeStatus = ChallengeStatus.PENDING,
    val creatorAccepted: Boolean = false,
    val recipientAccepted: Boolean = false,
    val creatorFailed: Boolean = false,
    val recipientFailed: Boolean = false,
    val failureReason: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val completedAt: Long? = null
)

// Target apps that can be blocked
data class BlockableApp(
    val packageName: String,
    val appName: String,
    val iconRes: Int? = null
)

val DEFAULT_BLOCKABLE_APPS = listOf(
    BlockableApp("com.instagram.android", "Instagram"),
    BlockableApp("com.zhiliaoapp.musically", "TikTok"),
    BlockableApp("com.snapchat.android", "Snapchat"),
    BlockableApp("com.twitter.android", "Twitter/X"),
    BlockableApp("com.facebook.katana", "Facebook"),
    BlockableApp("com.whatsapp", "WhatsApp"),
    BlockableApp("com.youtube.android", "YouTube"),
    BlockableApp("com.reddit.frontpage", "Reddit"),
    BlockableApp("com.discord", "Discord"),
    BlockableApp("com.netflix.mediaclient", "Netflix")
)