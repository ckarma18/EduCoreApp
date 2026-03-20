package com.example.educoreapp.ui.assignments

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AssignmentsScreen() {

    Column(modifier = Modifier.padding(20.dp)) {

        Text("Assignments", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(10.dp))

        Text("Submit your assignments here.")
    }
}