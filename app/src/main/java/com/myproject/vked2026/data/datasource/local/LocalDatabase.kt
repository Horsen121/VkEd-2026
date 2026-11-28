package com.myproject.vked2026.data.datasource.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.myproject.vked2026.data.datasource.local.dao.AppDetailsDao
import com.myproject.vked2026.data.datasource.local.entity.AppDetailsEntity

@Database(
    entities = [
        AppDetailsEntity::class
    ],
    version=1
)
abstract class LocalDatabase : RoomDatabase() {
    abstract fun appDetailsDao(): AppDetailsDao

    companion object {
        @Volatile
        private var INSTANCE: LocalDatabase? = null

        fun getInstance(context: Context): LocalDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    LocalDatabase::class.java,
                    "Some_database"
                )
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}