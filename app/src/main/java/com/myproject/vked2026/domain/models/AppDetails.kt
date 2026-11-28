package com.myproject.vked2026.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class AppDetails(
    val id: String,
    val name: String,
//    val developer: String,
    val category: Category,
//    val ageRating: Int,
//    val size: Float,
    val iconUrl: String,
//    val screenshotUrlList: List<String>?,
    val description: String,
)
