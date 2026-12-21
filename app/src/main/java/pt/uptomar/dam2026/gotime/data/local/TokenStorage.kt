package pt.uptomar.dam2026.gotime.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "TokenStorage")


class TokenStorage (private val context : Context) { 
  suspend fun saveToken(token : String){
    context.dataStore.edit { prefs ->
      prefs[TOKEN_KEY] = token
    }
  }

  suspend fun deleteToken(){
    context.dataStore.edit { prefs -> 
      prefs.remove(TOKEN_KEY)
    }
  }

  suspend fun readToken() : String?{
     return context.dataStore.data.map { prefs ->  
        prefs[TOKEN_KEY]
     }.first()
  }

  companion object {
    private val TOKEN_KEY = stringPreferencesKey("sessionToken")
  }
}
