package com.iconpack.studio.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

object ThemeParkHelper {

    private const val THEME_PARK_PACKAGE = "com.samsung.android.themedesigner"
    private const val GOOD_LOCK_PACKAGE = "com.samsung.android.goodlock"

    fun launchThemePark(context: Context) {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(THEME_PARK_PACKAGE)
            ?: context.packageManager.getLaunchIntentForPackage(GOOD_LOCK_PACKAGE)

        if (launchIntent != null) {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(launchIntent)
        } else {
            Toast.makeText(
                context,
                "Samsung Theme Park / Good Lock not found. Opening Galaxy Store...",
                Toast.LENGTH_LONG
            ).show()
            try {
                val storeIntent = Intent(Intent.ACTION_VIEW, Uri.parse("samsungapps://ProductDetail/$THEME_PARK_PACKAGE"))
                storeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(storeIntent)
            } catch (e: Exception) {
                val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://galaxystore.samsung.com/detail/$THEME_PARK_PACKAGE"))
                webIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(webIntent)
            }
        }
    }
}