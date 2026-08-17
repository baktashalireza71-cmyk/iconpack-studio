package com.iconpack.studio.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent

object LauncherApplyHelper {

    fun applyLauncher(context: Context, launcherId: String): Boolean {
        val packageName = context.packageName

        return when (launcherId) {
            "nova" -> {
                val intent = Intent("com.teslacoilsw.launcher.APPLY_ICON_THEME").apply {
                    putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_PACKAGE", packageName)
                    putExtra("com.teslacoilsw.launcher.extra.ICON_THEME_TYPE", "GO")
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                safelyStartActivity(context, intent)
            }
            "smart_launcher" -> {
                val intent = Intent("ginlemon.smartlauncher.setGSLTHEME").apply {
                    putExtra("package", packageName)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                safelyStartActivity(context, intent)
            }
            "lawnchair" -> {
                val intent = Intent("ch.deletescape.lawnchair.APPLY_ICONS").apply {
                    putExtra("packageName", packageName)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                safelyStartActivity(context, intent)
            }
            "action" -> {
                val intent = Intent("com.actionlauncher.playstore.APPLY_ICON_PACK").apply {
                    putExtra("apply_icon_pack", packageName)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                safelyStartActivity(context, intent)
            }
            "adw" -> {
                val intent = Intent("org.adw.launcher.SET_THEME").apply {
                    putExtra("org.adw.launcher.theme.NAME", packageName)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                safelyStartActivity(context, intent)
            }
            "go" -> {
                val intent = Intent("com.gau.go.launcherex.theme").apply {
                    putExtra("type", 1)
                    putExtra("pkgname", packageName)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                safelyStartActivity(context, intent)
            }
            "apex" -> {
                val intent = Intent("com.anddoes.launcher.SET_THEME").apply {
                    putExtra("com.anddoes.launcher.THEME_PACKAGE_NAME", packageName)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                safelyStartActivity(context, intent)
            }
            else -> false
        }
    }

    private fun safelyStartActivity(context: Context, intent: Intent): Boolean {
        return try {
            context.startActivity(intent)
            true
        } catch (e: ActivityNotFoundException) {
            false
        }
    }
}