package com.example.jetpackcomposecontacts.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.palette.graphics.Palette
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

object ImageUtils {
    
    suspend fun getDominantColor(context: Context, imageUri: Uri?): Color {
        if (imageUri == null) return Color.Gray
        
        return withContext(Dispatchers.IO) {
            try {
                val inputStream = context.contentResolver.openInputStream(imageUri)
                val bitmap = BitmapFactory.decodeStream(inputStream)
                inputStream?.close()
                
                if (bitmap != null) {
                    val palette = Palette.from(bitmap).generate()
                    val dominantColor = palette.getDominantColor(Color.Gray.toArgb())
                    bitmap.recycle()
                    Color(dominantColor)
                } else {
                    Color.Gray
                }
            } catch (e: IOException) {
                e.printStackTrace()
                Color.Gray
            }
        }
    }
    
    fun getRandomMaterialColor(): Color {
        val colors = listOf(
            Color(0xFFE57373), // Red
            Color(0xFFF06292), // Pink
            Color(0xFFBA68C8), // Purple
            Color(0xFF9575CD), // Deep Purple
            Color(0xFF7986CB), // Indigo
            Color(0xFF64B5F6), // Blue
            Color(0xFF4FC3F7), // Light Blue
            Color(0xFF4DD0E1), // Cyan
            Color(0xFF4DB6AC), // Teal
            Color(0xFF81C784), // Green
            Color(0xFFAED581), // Light Green
            Color(0xFFFF8A65), // Deep Orange
            Color(0xFFA1887F), // Brown
        )
        return colors.random()
    }
}
