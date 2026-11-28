package com.myproject.vked2026.data.repository

import com.myproject.vked2026.data.datasource.local.dao.AppDetailsDao
import com.myproject.vked2026.data.datasource.local.mappers.AppDetailsEntityMapper
import com.myproject.vked2026.data.datasource.remote.RemoteApi
import com.myproject.vked2026.data.mappers.AppDetailsMapper
import com.myproject.vked2026.data.mappers.SimilarAppMapper
import com.myproject.vked2026.domain.models.AppDetails
import com.myproject.vked2026.domain.models.SimilarApp
import com.myproject.vked2026.domain.repository.AppDetailsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    private val api: RemoteApi,
    private val appDetailsDao: AppDetailsDao,
    private val appDetailsMapper: AppDetailsMapper,
    private val appDetailsEntityMapper: AppDetailsEntityMapper,
    private val similarMapper: SimilarAppMapper,
): AppDetailsRepository {

    override suspend fun getApps(): Flow<List<AppDetails>> =
        appDetailsDao.getApps().map { entities ->
            if (entities.isNotEmpty()) {
                entities.map { app -> appDetailsEntityMapper.toDomain(app) }
            } else {
                val dtos = api.getApps()
                val domains = dtos.map { dto -> appDetailsMapper.toDomain(dto) }
                val entitys = domains.map { domain -> appDetailsEntityMapper.toEntity(domain) }
                withContext(Dispatchers.IO) {
                    entitys.forEach { entity -> appDetailsDao.insertAppDetails(entity) }
                }
                domains
            }
        }

    override suspend fun getAppDetails(id: String): Flow<AppDetails> =
         appDetailsDao.getAppDetails(id).map { entity ->
            if (entity != null) {
                appDetailsEntityMapper.toDomain(entity)
            } else {
                val dto = api.getAppDetails(id)
                val domain = appDetailsMapper.toDomain(dto)
                val entity = appDetailsEntityMapper.toEntity(domain)
                withContext(Dispatchers.IO) {
                    appDetailsDao.insertAppDetails(entity)
                }
                domain
            }
        }

    override suspend fun getSimilarApps(): List<SimilarApp> =
        api.getSimilarApps().map(similarMapper::toDomain)

    override suspend fun loadRatings(ids: List<String>): Map<String, Float> = coroutineScope {
        ids.map { id ->
            async { id to api.getRating(id) }
        }.awaitAll().toMap()
    }
}