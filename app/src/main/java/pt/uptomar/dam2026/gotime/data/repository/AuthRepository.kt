package pt.uptomar.dam2026.gotime.data.repository

import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import pt.uptomar.dam2026.gotime.RetrofitInstance
import pt.uptomar.dam2026.gotime.api.AuthApi
import pt.uptomar.dam2026.gotime.api.model.AuthRequest
import pt.uptomar.dam2026.gotime.data.local.TokenStorage
import pt.uptomar.dam2026.gotime.data.model.User

class AuthRepository(
    private val tokenStorage: TokenStorage,
) {
    private val _currentUser: MutableStateFlow<User?> = MutableStateFlow<User?>(null)
    val currentUser = _currentUser.asStateFlow()

    private val api: AuthApi = RetrofitInstance.authApi

    suspend fun signOnWithEmailAndPassword(
        email: String,
        password: String,
    ) {
        val authRequest = AuthRequest(email, password)

        val success = api.postAuthRequest(authRequest)

        if (!success.isSuccessful) {
            Log.e(TAG, "Ocorreu um erro na autenticação! Code :" + success.code())
            return
        }
        val response = success.body() ?: return

        if (!response.success) {
            Log.d(TAG, "Credenciais erradas")
            return
        }

        if (response.user == null || response.token == null) {
            Log.d(TAG, "Credenciais erradas")
            return
        }

        tokenStorage.saveToken(response.token)
        _currentUser.value = response.user
    }

    suspend fun signOnWithToken() {
        val token = tokenStorage.readToken()
        if (token == null) {
            _currentUser.value = null
            return
        }
        try {
            val result = api.getTokenValidation("Bearer $token")
            val body = result.body()
            if (!result.isSuccessful || body == null || body.success == false || body.user == null) {
                tokenStorage.deleteToken()
                return
            }
            _currentUser.value = body.user
        } catch (e: Exception) {
            Log.e(TAG, "Erro a validar a sessão", e)
        }
    }

    suspend fun signOut() {
        tokenStorage.deleteToken()
        _currentUser.value = null
    }

    companion object {
        const val TAG: String = "AuthRepository"
    }
}
