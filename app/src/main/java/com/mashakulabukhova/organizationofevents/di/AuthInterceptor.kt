package com.mashakulabukhova.organizationofevents.di

import com.mashakulabukhova.organizationofevents.data.local.TokenManager
import com.mashakulabukhova.organizationofevents.data.remote.utils.NoAuth
import okhttp3.Interceptor
import okhttp3.Response
import retrofit2.Invocation

class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val token = TokenManager.getToken()

        val hasNoAuth = originalRequest.tag(Invocation::class.java)?.method()?.isAnnotationPresent(
            NoAuth::class.java) == true

        val newRequest = if (!hasNoAuth && token.isNotEmpty()) {
            originalRequest.newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            originalRequest
        }

        return chain.proceed(newRequest)
    }
}