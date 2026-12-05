package com.mashakulabukhova.organizationofevents.di

import com.mashakulabukhova.organizationofevents.data.remote.api.AuthService
import com.mashakulabukhova.organizationofevents.data.repository.AuthRepositoryImpl
import com.mashakulabukhova.organizationofevents.domain.repository.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ApiModule {
    private const val BASE_URL = "http://172.20.10.5:4000/"

    fun getBaseUrl(): String = BASE_URL


    @Provides
    @Singleton
    fun providesJson(): Json = Json {
        ignoreUnknownKeys = true   // сервер может прислать лишние поля — не падаем
        isLenient = true           // терпимее к формату
        explicitNulls = false      // null-поля не сериализуются (удобно для запросов)
    }

    @Provides
    @Singleton
    fun providesAuthInterceptor() = AuthInterceptor()

    @Singleton
    @Provides
    fun providesHttpLoggingInterceptor() =
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

    @Singleton
    @Provides
    fun providesOkHttpClient(
        httpLoggingInterceptor: HttpLoggingInterceptor,
        authInterceptor: AuthInterceptor
    ) =
        OkHttpClient.Builder()
            .addInterceptor(httpLoggingInterceptor)
            .addInterceptor(authInterceptor)
            .build()

    @Singleton
    @Provides
    fun providesRetrofit(okHttpClient: OkHttpClient, json: Json) =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .client(okHttpClient)
            .build()

    @Singleton
    @Provides
    fun providesAuthService(retrofit: Retrofit) =
        retrofit.create(AuthService::class.java)

    @Provides
    @Singleton
    fun providesAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository = impl

}