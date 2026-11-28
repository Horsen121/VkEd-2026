package com.myproject.vked2026.domain.usecases

import com.myproject.vked2026.domain.models.AppDetails
import com.myproject.vked2026.domain.repository.AppDetailsRepository
import kotlinx.coroutines.flow.Flow

class GetAppDetailsUseCase(
    private val appDetailsRepository: AppDetailsRepository
) {
    suspend operator fun invoke(): Flow<List<AppDetails>> {
        return appDetailsRepository.getApps()
    }
}