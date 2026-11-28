package com.myproject.vked2026.data.datasource.local.mappers

import androidx.room.TypeConverter
import com.myproject.vked2026.domain.models.Category

class CategoryConverter {
    @TypeConverter
    fun fromCategory(category: Category): String = category.name

    @TypeConverter
    fun toCategory(categoryName: String): Category = Category.valueOf(categoryName)
}