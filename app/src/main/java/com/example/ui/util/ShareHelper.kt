package com.example.ui.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent

object ShareHelper {

    fun shareViaSystemSheet(
        context: Context,
        text: String,
        chooserTitle: String
    ) {
        if (text.isBlank()) return
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        val chooser = Intent.createChooser(sendIntent, chooserTitle).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
    }

    fun shareDirectlyToWhatsApp(
        context: Context,
        text: String,
        chooserTitle: String,
        onWhatsAppNotInstalled: () -> Unit
    ) {
        if (text.isBlank()) return
        val packagesToTry = listOf("com.whatsapp", "com.whatsapp.w4b")
        for (pkg in packagesToTry) {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                setPackage(pkg)
                putExtra(Intent.EXTRA_TEXT, text)
            }
            if (intent.resolveActivity(context.packageManager) != null) {
                context.startActivity(intent)
                return
            }
        }
        onWhatsAppNotInstalled()
        shareViaSystemSheet(context, text, chooserTitle)
    }

    fun copyToClipboard(
        context: Context,
        label: String,
        text: String
    ) {
        if (text.isBlank()) return
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
    }
}
