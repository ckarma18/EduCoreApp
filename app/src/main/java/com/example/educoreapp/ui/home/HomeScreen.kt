package com.example.educoreapp.ui.home

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.compose.*
import androidx.navigation.NavHostController

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person

import com.example.educoreapp.ui.aboutus.AboutUsScreen
import com.example.educoreapp.ui.courses.CoursesScreen
import com.example.educoreapp.ui.assignments.AssignmentsScreen
import com.example.educoreapp.ui.profile.ProfileScreen

@Composable
fun HomeScreen(navController: NavHostController) {

    val navControllerBottom = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = false,
                    onClick = { navControllerBottom.navigate("about") },
                    label = { Text("About") },
                    icon = { Icon(Icons.Default.Info, contentDescription = "About") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navControllerBottom.navigate("courses") },
                    label = { Text("Courses") },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Courses") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navControllerBottom.navigate("assignments") },
                    label = { Text("Assignments") },
                    icon = { Icon(Icons.Default.List, contentDescription = "Assignments") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navControllerBottom.navigate("profile") },
                    label = { Text("Profile") },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") }
                )
            }
        }
    ) { paddingValues ->

        NavHost(
            navController = navControllerBottom,
            startDestination = "about",
            modifier = Modifier.padding(paddingValues)
        ) {

            composable("about") { AboutUsScreen() }
            composable("courses") { CoursesScreen() }
            composable("assignments") { AssignmentsScreen() }
            composable("profile") { ProfileScreen() }

        }
    }
}