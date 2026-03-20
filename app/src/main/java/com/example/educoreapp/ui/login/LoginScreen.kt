package com.example.educoreapp.ui.login

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.educoreapp.viewmodel.LoginViewModel

@Composable
fun LoginScreen(navController: NavHostController) {

    val viewModel: LoginViewModel = viewModel()

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("EduCore", style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            viewModel.login(username, password)
        }) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Error message
        if (viewModel.errorMessage.isNotEmpty()) {
            Text(viewModel.errorMessage, color = MaterialTheme.colorScheme.error)
        }

        // Correct navigation handling
        LaunchedEffect(viewModel.loginSuccess) {
            if (viewModel.loginSuccess) {
                navController.navigate("home") {
                    popUpTo("login") { inclusive = true }
                }
            }
        }
    }
}