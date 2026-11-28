package com.myproject.vked2026.domain.usecases

import com.myproject.vked2026.domain.repository.AppDetailsRepository

class LoadRatingsUseCase(
    private val appDetailsRepository: AppDetailsRepository
) {
    suspend operator fun invoke(ids: List<String>): Map<String, Float> {
        return appDetailsRepository.loadRatings(ids)
    }
}