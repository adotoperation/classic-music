package com.example.classicguide.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ClassicLightColorScheme = lightColorScheme(
    primary = Color(0xFF6B2D38),          // 클래식 버건디
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFF6E4E7),
    onPrimaryContainer = Color(0xFF3E121A),
    secondary = Color(0xFF8C6D3F),        // 앤티크 골드
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF4ECDF),
    onSecondaryContainer = Color(0xFF3A2B12),
    background = Color(0xFFFAF7F2),       // 따뜻한 양피지 배경
    onBackground = Color(0xFF1E1B18),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1E1B18),
    surfaceVariant = Color(0xFFF1ECE4),
    onSurfaceVariant = Color(0xFF5A5248),
    outline = Color(0xFFD6CEC2)
)

@Composable
fun ClassicGuideTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ClassicLightColorScheme,
        content = content
    )
}
