package com.myproject.vked2026.data.datasource.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.myproject.vked2026.data.datasource.local.entity.AppDetailsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDetailsDao {

    @Query("SELECT * FROM app_details")
    fun getApps(): Flow<List<AppDetailsEntity>>

    @Query("SELECT * FROM app_details WHERE id = :id")
    fun getAppDetails(id: String): Flow<AppDetailsEntity?>

    @Insert(onConflict = REPLACE)
    fun insertAppDetails(appDetails: AppDetailsEntity)
}