package com.mashakulabukhova.organizationofevents.data.remote.utils

import android.util.Log
import com.mashakulabukhova.organizationofevents.data.remote.utils.NetworkResult
import retrofit2.Response

class BaseApiResponse {

    suspend fun <T> safeApiCall(api: suspend () -> Response<T>): NetworkResult<T> {
        return try {
            val response = api()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    NetworkResult.Success(body)
                } else {
                    NetworkResult.Error(message = "Body is empty")
                }
            } else {
                NetworkResult.Error(
                    code = response.code(),
                    message = response.message()
                )
            }
        } catch (e: Exception) {
            NetworkResult.Error(message = e.message ?: "Unknown error")
        }
    }

    suspend fun safeApiCallNoBody(api: suspend() -> Response<Void>): NetworkResult<Unit> {
        return try {
            val response = api()
            Log.d("BaseApiResponse", "Response: $response")
            if (response.isSuccessful) {
                NetworkResult.Success(Unit)
            } else {
                NetworkResult.Error(
                    code = response.code(),
                    message = response.message()
                )
            }
        } catch (e: Exception) {
            Log.d("BaseApiResponse", "Exception: $e")
            NetworkResult.Error(message = e.message ?: "Unknown error")
        }
    }

}