package com.myproject.vked2026.domain.usecases

import com.myproject.vked2026.domain.models.SimilarApp
import com.myproject.vked2026.domain.repository.AppDetailsRepository

class GetSimilarAppsUseCase(
    private val appDetailsRepository: AppDetailsRepository
) {
    suspend operator fun invoke(): List<SimilarApp> {
        return appDetailsRepository.getSimilarApps().take(9)
    }
}