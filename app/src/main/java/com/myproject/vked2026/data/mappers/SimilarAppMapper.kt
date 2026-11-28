package com.myproject.vked2026.data.mappers

import com.myproject.vked2026.data.dto.SimilarAppDto
import com.myproject.vked2026.domain.models.SimilarApp

class SimilarAppMapper {
    fun toDomain(dto: SimilarAppDto): SimilarApp = SimilarApp(
        id = dto.id,
        name = dto.name,
        iconUrl = dto.iconUrl,
    )
}