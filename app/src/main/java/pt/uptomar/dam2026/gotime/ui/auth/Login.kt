package pt.uptomar.dam2026.gotime.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import pt.uptomar.dam2026.gotime.R

@Composable
fun loginScreen(
    modifier: Modifier = Modifier.fillMaxSize(),
    viewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory),
) {
    val username = rememberTextFieldState()
    val password = rememberTextFieldState()

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()

    Column(
        modifier = modifier.padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = stringResource(R.string.login_logo_description),
            contentScale = ContentScale.Fit,
            modifier =
                Modifier
                    .clip(CircleShape)
                    .size(200.dp),
        )
        Spacer(Modifier.height(16.dp))

        Text(stringResource(R.string.login_prompt), fontSize = 25.sp)

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            state = username,
            label = { Text(stringResource(R.string.login_email)) },
            enabled = !uiState.isLoading, // bloqueia os campos durante o pedido
        )
        OutlinedSecureTextField(
            state = password,
            label = { Text(stringResource(R.string.login_password)) },
            enabled = !uiState.isLoading,
        )

        // Mostra o erro, se houver.
        uiState.errorMessage?.let { message ->
            Spacer(Modifier.height(8.dp))
            Text(message, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(16.dp))
        Row {
            Button(
                onClick = {
                },
                enabled = !uiState.isLoading,
            )
            {
                Text(stringResource(R.string.login_create_account))
            }
            Spacer(Modifier.width(20.dp))

            Button(
                // A UI só AVISA o ViewModel; a lógica está toda lá.
                onClick = {
                    viewModel.login(username.text.toString(), password.text.toString())
                },
                enabled = !uiState.isLoading, // evita cliques enquanto carrega
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                } else {
                    Text(stringResource(R.string.login_sign_in))
                }
            }
        }
    }
}
