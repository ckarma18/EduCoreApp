package com.example.educoreapp.ui.courses

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CoursesScreen() {

    val courses = listOf("Math", "Science", "Computer", "English")

    LazyColumn(modifier = Modifier.padding(20.dp)) {

        items(courses) { course ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {

                Text(
                    text = course,
                    modifier = Modifier.padding(20.dp)
                )
            }
        }
    }
}