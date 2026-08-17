package com.iconpack.studio.ui

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class RequestedApp(
    val appName: String,
    val packageName: String,
    val activityName: String
)

@Composable
fun RequestScreen() {
    val context = LocalContext.current
    val sampleApps = remember {
        listOf(
            RequestedApp("Duolingo", "com.duolingo", "com.duolingo.splash.SplashActivity"),
            RequestedApp("Notion", "notion.id", "notion.id.MainActivity"),
            RequestedApp("Uber", "com.ubercab", "com.ubercab.presidio.app.core.root.RootActivity"),
            RequestedApp("Binance", "com.binance.dev", "com.binance.dev.splash.SplashActivity"),
            RequestedApp("Strava", "com.strava", "com.strava.sport.landing.LandingActivity")
        )
    }
    val selectedApps = remember { mutableStateListOf<RequestedApp>() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Icon Request", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(
            "Select un-themed applications to generate an XML component list and send to the icon designer via email.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(sampleApps) { app ->
                val isSelected = selectedApps.contains(app)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (isSelected) selectedApps.remove(app) else selectedApps.add(app)
                        },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(app.appName, fontWeight = FontWeight.SemiBold)
                            Text(app.packageName, style = MaterialTheme.typography.bodySmall)
                        }
                        Icon(
                            imageVector = if (isSelected) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
                            contentDescription = null,
                            tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (selectedApps.isEmpty()) {
                    Toast.makeText(context, "Please select at least one app", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                val bodyText = buildString {
                    appendLine("<!-- Missing Icon Requests -->")
                    selectedApps.forEach {
                        appendLine("<item component=\"ComponentInfo{${it.packageName}/${it.activityName}}\" drawable=\"${it.appName.lowercase().replace(" ", "_")}\" />")
                    }
                }
                val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:")
                    putExtra(Intent.EXTRA_EMAIL, arrayOf("dev@example.com"))
                    putExtra(Intent.EXTRA_SUBJECT, "Icon Request (${selectedApps.size} apps)")
                    putExtra(Intent.EXTRA_TEXT, bodyText)
                }
                try {
                    context.startActivity(Intent.createChooser(emailIntent, "Send Request via Email"))
                } catch (e: Exception) {
                    Toast.makeText(context, "No email client found", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.Send, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Send Request (${selectedApps.size} selected)")
        }
    }
}