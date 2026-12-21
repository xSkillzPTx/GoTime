package pt.uptomar.dam2026.gotime

import android.app.Application
import pt.uptomar.dam2026.gotime.data.local.TokenStorage
import pt.uptomar.dam2026.gotime.data.repository.AuthRepository


/*
 * GoTimeApplication, required to share only one instance of each repository across the whole Application
 * @author Afonso Viana
 */
class GoTimeApplication : Application() {
  val tokenStorage : TokenStorage by lazy {
     TokenStorage(this)
 }

 val authRepository : AuthRepository by lazy {
   AuthRepository(tokenStorage)
 }
 }
