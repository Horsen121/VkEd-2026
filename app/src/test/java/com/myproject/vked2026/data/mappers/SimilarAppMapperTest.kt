package com.myproject.vked2026.data.mappers

import com.myproject.vked2026.data.dto.SimilarAppDto
import com.myproject.vked2026.domain.models.SimilarApp
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.BlockJUnit4ClassRunner

@RunWith(BlockJUnit4ClassRunner::class)
class SimilarAppMapperTest {

    private val mapper = SimilarAppMapper()

    @Test
    fun `check toDomain with all valid values`() {
        val appDto = SimilarAppDto(
            id = "id-1",
            name = "name",
            iconUrl = "url"
        )
        val app = SimilarApp(
            id = "id-1",
            name = "name",
            iconUrl = "url"
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app, result)
    }

    @Test
    fun `check toDomain for id value`() {
        val appDto = SimilarAppDto(
            id = "id-1",
            name = "name",
            iconUrl = "url"
        )
        val app = SimilarApp(
            id = "id-1",
            name = "name",
            iconUrl = "url"
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app.id, result.id)
    }

    @Test
    fun `check toDomain for name value`() {
        val appDto = SimilarAppDto(
            id = "id-1",
            name = "name",
            iconUrl = "url"
        )
        val app = SimilarApp(
            id = "id-1",
            name = "name",
            iconUrl = "url"
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app.name, result.name)
    }

    @Test
    fun `check toDomain for iconUrl value`() {
        val appDto = SimilarAppDto(
            id = "id-1",
            name = "name",
            iconUrl = "url"
        )
        val app = SimilarApp(
            id = "id-1",
            name = "name",
            iconUrl = "url"
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app.iconUrl, result.iconUrl)
    }
}