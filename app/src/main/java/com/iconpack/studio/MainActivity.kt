package com.iconpack.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.iconpack.studio.ui.ApplyScreen
import com.iconpack.studio.ui.GuideScreen
import com.iconpack.studio.ui.HomeScreen
import com.iconpack.studio.ui.RequestScreen
import com.iconpack.studio.ui.theme.IconPackStudioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IconPackStudioTheme {
                MainAppContainer()
            }
        }
    }
}

@Composable
fun MainAppContainer() {
    val navController = rememberNavController()
    var selectedScreen by remember { mutableStateOf("home") }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedScreen == "home",
                    onClick = {
                        selectedScreen = "home"
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    },
                    icon = { Icon(Icons.Default.Apps, contentDescription = "Icons") },
                    label = { Text("Icons") }
                )
                NavigationBarItem(
                    selected = selectedScreen == "apply",
                    onClick = {
                        selectedScreen = "apply"
                        navController.navigate("apply") {
                            popUpTo("home")
                        }
                    },
                    icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Apply") },
                    label = { Text("Apply") }
                )
                NavigationBarItem(
                    selected = selectedScreen == "request",
                    onClick = {
                        selectedScreen = "request"
                        navController.navigate("request") {
                            popUpTo("home")
                        }
                    },
                    icon = { Icon(Icons.Default.MailOutline, contentDescription = "Request") },
                    label = { Text("Request") }
                )
                NavigationBarItem(
                    selected = selectedScreen == "guide",
                    onClick = {
                        selectedScreen = "guide"
                        navController.navigate("guide") {
                            popUpTo("home")
                        }
                    },
                    icon = { Icon(Icons.Default.HelpOutline, contentDescription = "Guide") },
                    label = { Text("Guide") }
                )
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            NavHost(navController = navController, startDestination = "home") {
                composable("home") { HomeScreen() }
                composable("apply") { ApplyScreen() }
                composable("request") { RequestScreen() }
                composable("guide") { GuideScreen() }
            }
        }
    }
}