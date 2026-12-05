package com.myproject.vked2026.data.mappers

import com.myproject.vked2026.data.dto.AppDetailsDto
import com.myproject.vked2026.domain.models.AppDetails
import com.myproject.vked2026.domain.models.Category
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.BlockJUnit4ClassRunner

@RunWith(BlockJUnit4ClassRunner::class)
class AppDetailsMapperTest {

    private val mapper = AppDetailsMapper()

    @Test
    fun `check toDomain with all valid values`() {
        val appDto = AppDetailsDto(
            id = "",
            name = "name",
            category = Category.APP,
            icon = "url",
            description = "",
        )
        val app = AppDetails(
            id = "",
            name = "name",
            category = Category.APP,
            iconUrl = "url",
            description = "",
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app, result)
    }

    @Test
    fun `check toDomain for id value`() {
        val appDto = AppDetailsDto(
            id = "",
            name = "name",
            category = Category.APP,
            icon = "url",
            description = "",
        )
        val app = AppDetails(
            id = "",
            name = "name",
            category = Category.APP,
            iconUrl = "url",
            description = "",
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app.id, result.id)
    }

    @Test
    fun `check toDomain for name value`() {
        val appDto = AppDetailsDto(
            id = "",
            name = "name",
            category = Category.APP,
            icon = "url",
            description = "",
        )
        val app = AppDetails(
            id = "",
            name = "name",
            category = Category.APP,
            iconUrl = "url",
            description = "",
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app.name, result.name)
    }

    @Test
    fun `check toDomain for category value`() {
        val appDto = AppDetailsDto(
            id = "",
            name = "name",
            category = Category.APP,
            icon = "url",
            description = "",
        )
        val app = AppDetails(
            id = "",
            name = "name",
            category = Category.APP,
            iconUrl = "url",
            description = "",
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app.category, result.category)
    }

    @Test
    fun `check toDomain for iconUrl value`() {
        val appDto = AppDetailsDto(
            id = "",
            name = "name",
            category = Category.APP,
            icon = "url",
            description = "",
        )
        val app = AppDetails(
            id = "",
            name = "name",
            category = Category.APP,
            iconUrl = "url",
            description = "",
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app.iconUrl, result.iconUrl)
    }

    @Test
    fun `check toDomain for description value`() {
        val appDto = AppDetailsDto(
            id = "",
            name = "name",
            category = Category.APP,
            icon = "url",
            description = "",
        )
        val app = AppDetails(
            id = "",
            name = "name",
            category = Category.APP,
            iconUrl = "url",
            description = "",
        )

        val result = mapper.toDomain(appDto)

        assertEquals(app.description, result.description)
    }
}