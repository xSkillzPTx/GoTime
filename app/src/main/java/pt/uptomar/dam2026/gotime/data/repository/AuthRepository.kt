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
        username: String,
        password: String,
    ) {
        val authRequest = AuthRequest(username, password)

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
        if (tokenStorage.readToken() == null) {
            _currentUser.value = null
            return
        }
    }

    companion object {
        const val TAG: String = "AuthRepository"
    }
}
