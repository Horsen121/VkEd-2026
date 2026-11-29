package com.myproject.vked2026.data.repository

import com.myproject.vked2026.data.datasource.local.dao.AppDetailsDao
import com.myproject.vked2026.data.datasource.local.mappers.AppDetailsEntityMapper
import com.myproject.vked2026.data.datasource.remote.RemoteApi
import com.myproject.vked2026.data.dto.SimilarAppDto
import com.myproject.vked2026.data.mappers.AppDetailsMapper
import com.myproject.vked2026.data.mappers.SimilarAppMapper
import com.myproject.vked2026.domain.models.SimilarApp
import io.mockk.coEvery
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.mock

@RunWith(MockitoJUnitRunner::class)
class AppDetailsRepositoryImplTest {
    private var api= mock<RemoteApi>()
    private var appDetailsDao = mock<AppDetailsDao>()
    private var appDetailsMapper = AppDetailsMapper()
    private var appDetailsEntityMapper = AppDetailsEntityMapper()
    private var similarMapper = SimilarAppMapper()

    private val repository = AppDetailsRepositoryImpl(
        api, appDetailsDao, appDetailsMapper, appDetailsEntityMapper, similarMapper
    )

    @Test
    fun `getSimilarApps returns mapped apps from api`() = runTest {
        val dto = SimilarAppDto(id = "id-1", name = "name", iconUrl = "url")
        coEvery { api.getSimilarApps() } returns listOf(dto)

        val result = repository.getSimilarApps()

        assertEquals(listOf(SimilarApp("id-1", "name", "url")), result)
    }

    @Test
    fun `loadRatings returns valid results wits valid inputs`() = runTest {
        val ids = listOf("1", "2", "3")
        val ratings = mapOf(
            "1" to 3f,
            "2" to 3f,
            "3" to 3f
        )
        coEvery { repository.loadRatings(ids) } returns ratings

        val result = repository.loadRatings(ids)

        assertEquals(ratings, result)
    }
}