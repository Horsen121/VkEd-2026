package com.myproject.vked2026.data.mappers

import com.myproject.vked2026.data.dto.AppDetailsDto
import com.myproject.vked2026.domain.models.AppDetails

class AppDetailsMapper {
    fun toDomain(dto: AppDetailsDto): AppDetails = AppDetails(
        id = dto.id,
        name = dto.name,
//        developer = dto.developer,
        category = dto.category,
//        ageRating = dto.ageRating,
//        size = dto.size.toFloat(),
        iconUrl = dto.icon,
//        screenshotUrlList = dto.screenshots,
        description = dto.description,
    )
}