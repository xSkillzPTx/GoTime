
package pt.uptomar.dam2026.gotime.ui.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import pt.uptomar.dam2026.gotime.ui.auth.AuthViewModel

@Composable
fun profileScreen(
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel =
        viewModel(factory = AuthViewModel.Factory),
) {
    val user by viewModel.currentUser.collectAsStateWithLifecycle()
    Column(modifier = modifier) {
        Text("Perfil")
        Text(user?.email ?: "")
        Button(onClick = { viewModel.logout() }) {
            Text("Terminar Sessão")
        }
    }
}
