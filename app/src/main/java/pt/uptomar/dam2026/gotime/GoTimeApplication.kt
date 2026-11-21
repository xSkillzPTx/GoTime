package pt.uptomar.dam2026.gotime

import android.app.Application
import pt.uptomar.dam2026.gotime.data.repository.AuthRepository


/*
 * GoTimeApplication, required to share only one instance of each repository across the whole Application
 * @author Afonso Viana
 */
class GoTimeApplication : Application() {
 val authRepository : AuthRepository by lazy {
   AuthRepository()
 }
}
