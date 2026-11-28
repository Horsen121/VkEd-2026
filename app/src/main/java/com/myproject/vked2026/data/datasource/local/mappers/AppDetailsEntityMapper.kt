package com.myproject.vked2026.data.datasource.local.mappers

import com.myproject.vked2026.data.datasource.local.entity.AppDetailsEntity
import com.myproject.vked2026.domain.models.AppDetails

class AppDetailsEntityMapper {

    fun toEntity(domain: AppDetails): AppDetailsEntity = AppDetailsEntity(
        id = domain.id,
        name = domain.name,
//        developer = domain.developer,
        category = domain.category,
//        ageRating = domain.ageRating,
//        size = domain.size,
        iconUrl = domain.iconUrl,
//        screenshots = null,
        description = domain.description
    )

    fun toDomain(entity: AppDetailsEntity): AppDetails = AppDetails(
        id = entity.id,
        name = entity.name,
//        developer = entity.developer,
        category = entity.category,
//        ageRating = entity.ageRating,
//        size = entity.size,
        iconUrl = entity.iconUrl,
//        screenshotUrlList = null,
        description = entity.description
    )
}