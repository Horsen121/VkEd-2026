package com.myproject.vked2026.domain.repository

import com.myproject.vked2026.domain.models.AppDetails
import com.myproject.vked2026.domain.models.SimilarApp
import kotlinx.coroutines.flow.Flow

interface AppDetailsRepository {
    suspend fun getApps(): Flow<List<AppDetails>>
    suspend fun getAppDetails(id: String): Flow<AppDetails>
    suspend fun getSimilarApps(): List<SimilarApp>
    suspend fun loadRatings(ids: List<String>): Map<String, Float>
}