package com.mashakulabukhova.organizationofevents.data.local

import android.content.Context
import java.io.File

object TokenManager {

    private lateinit var appContext: Context
    private var token: String = ""
    private lateinit var tokenFile: File

    fun init(context: Context) {
        appContext = context.applicationContext
        tokenFile = File(appContext.filesDir, "token.txt")
        if (tokenFile.exists()) {
            token = tokenFile.readText()
        }
    }

    fun getToken(): String = token

    fun saveToken(newToken: String) {
        token = newToken
        tokenFile.writeText(newToken)
    }

    fun clearToken() {
        token = ""
        if (tokenFile.exists()) {
            tokenFile.delete()
        }
    }
}