package com.example.geomomentdiary.utils

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.Locale

object FileUtils {
    fun createImageFile(context: Context): File {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(System.currentTimeMillis())
        val storageDir = context.getExternalFilesDir("Pictures")
        if (storageDir != null && !storageDir.exists()) storageDir.mkdirs()
        return File.createTempFile("MOMEN_${timeStamp}_", ".jpg", storageDir)
    }
}