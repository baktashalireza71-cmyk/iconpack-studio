package com.iconpack.studio.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun GuideScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Launcher Guides", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Step-by-step instructions for popular launchers.", color = MaterialTheme.colorScheme.onSurfaceVariant)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                GuideCard(
                    title = "Samsung Theme Park (One UI / Good Lock)",
                    steps = listOf(
                        "1. Open Good Lock > Theme Park",
                        "2. Tap 'Icon' tab at the bottom",
                        "3. Tap 'Create New'",
                        "4. Tap 'Iconpack' button at the top",
                        "5. Select this Icon Pack from the list",
                        "6. Tap Download icon in top-right, give it a name, and tap Apply!"
                    )
                )
            }
            item {
                GuideCard(
                    title = "Nova Launcher",
                    steps = listOf(
                        "1. Open Nova Settings",
                        "2. Tap 'Look & feel'",
                        "3. Tap 'Icon style' > 'Icon theme'",
                        "4. Select this Icon Pack"
                    )
                )
            }
            item {
                GuideCard(
                    title = "Smart Launcher 6",
                    steps = listOf(
                        "1. Open Smart Launcher Settings",
                        "2. Tap 'Global appearance'",
                        "3. Tap 'Icon appearance' > 'Icon pack'",
                        "4. Select this Icon Pack"
                    )
                )
            }
        }
    }
}

@Composable
fun GuideCard(title: String, steps: listOf<String>) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            steps.forEach { step ->
                Text(step, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}