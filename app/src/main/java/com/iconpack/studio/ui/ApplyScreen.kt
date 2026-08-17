package com.iconpack.studio.ui

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.iconpack.studio.utils.LauncherApplyHelper
import com.iconpack.studio.utils.ThemeParkHelper

data class LauncherItem(
    val id: String,
    val name: String,
    val description: String,
    val isThemePark: Boolean = false
)

@Composable
fun ApplyScreen() {
    val context = LocalContext.current

    val launchers = listOf(
        LauncherItem("samsung_themepark", "Samsung Theme Park (Good Lock)", "Official One UI third-party icon applier", true),
        LauncherItem("nova", "Nova Launcher", "Direct 1-tap theme apply"),
        LauncherItem("lawnchair", "Lawnchair Launcher", "Direct Lawnchair v2/v12 apply"),
        LauncherItem("smart_launcher", "Smart Launcher 6", "Direct GSL theme apply"),
        LauncherItem("niagara", "Niagara Launcher", "Minimalist list launcher apply"),
        LauncherItem("action", "Action Launcher", "Direct Quicktheme apply"),
        LauncherItem("adw", "ADW Launcher 2", "Classic launcher apply"),
        LauncherItem("go", "GO Launcher EX", "GO theme manager apply"),
        LauncherItem("apex", "Apex Launcher", "Apex theme apply")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Apply Icon Pack",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Select your active launcher below to apply icons automatically or view step-by-step instructions.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(launchers) { launcher ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (launcher.isThemePark) {
                                ThemeParkHelper.launchThemePark(context)
                            } else {
                                val success = LauncherApplyHelper.applyLauncher(context, launcher.id)
                                if (!success) {
                                    Toast.makeText(context, "Please install ${launcher.name} or open its Settings.", Toast.LENGTH_LONG).show()
                                }
                            }
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (launcher.isThemePark)
                            MaterialTheme.colorScheme.primaryContainer
                        else
                            MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (launcher.isThemePark) Icons.Default.Palette else Icons.Default.RocketLaunch,
                            contentDescription = null,
                            tint = if (launcher.isThemePark) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(launcher.name, fontWeight = FontWeight.Bold)
                            Text(launcher.description, style = MaterialTheme.typography.bodySmall)
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null)
                    }
                }
            }
        }
    }
}