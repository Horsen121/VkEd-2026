package com.myproject.vked2026.di

import android.content.Context
import androidx.room.Room
import com.myproject.vked2026.data.datasource.local.LocalDatabase
import com.myproject.vked2026.data.datasource.local.dao.AppDetailsDao
import com.myproject.vked2026.data.datasource.local.mappers.AppDetailsEntityMapper
import com.myproject.vked2026.data.datasource.remote.RemoteApi
import com.myproject.vked2026.data.mappers.AppDetailsMapper
import com.myproject.vked2026.data.mappers.SimilarAppMapper
import com.myproject.vked2026.data.repository.AppDetailsRepositoryImpl
import com.myproject.vked2026.domain.repository.AppDetailsRepository
import com.myproject.vked2026.domain.usecases.GetAppDetailsUseCase
import com.myproject.vked2026.domain.usecases.GetAppUseCase
import com.myproject.vked2026.domain.usecases.GetSimilarAppsUseCase
import com.myproject.vked2026.domain.usecases.LoadRatingsUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppItemProvidesModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): LocalDatabase {
        return Room.databaseBuilder(
            context,
            LocalDatabase::class.java,
            "app_database.db",
        ).build()
    }

    @Provides
    fun provideAppItemDao(database: LocalDatabase, ): AppDetailsDao {
        return database.appDetailsDao()
    }

    @Provides
    @Singleton
    fun provideAppDetailsEntityMapper(): AppDetailsEntityMapper {
        return AppDetailsEntityMapper()
    }

    @Provides
    @Singleton
    fun provideAppDetailsMapper(): AppDetailsMapper {
        return AppDetailsMapper()
    }

    @Provides
    @Singleton
    fun provideSimilarAppMapper(): SimilarAppMapper = SimilarAppMapper()

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://185.103.109.134")
            .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @Provides
    fun getAppUseCase(repository: AppDetailsRepository): GetAppUseCase {
        return GetAppUseCase(repository)
    }

    @Provides
    fun getAppDetailsUseCase(repository: AppDetailsRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    fun getSimilarAppsUseCase(repository: AppDetailsRepository): GetSimilarAppsUseCase {
        return GetSimilarAppsUseCase(repository)
    }

    @Provides
    fun loadRatingsUseCase(repository: AppDetailsRepository): LoadRatingsUseCase {
        return LoadRatingsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideAppApi(retrofit: Retrofit): RemoteApi {
        return retrofit.create(RemoteApi::class.java)
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class AppItemBindsModule {

    @Binds
    abstract fun provideAppItemRepository(appItemRepositoryImpl: AppDetailsRepositoryImpl): AppDetailsRepository

}