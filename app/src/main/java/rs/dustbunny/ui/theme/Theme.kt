package rs.dustbunny.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val Colors = lightColorScheme(
    primary = Ink, onPrimary = Paper,
    background = Paper, onBackground = Ink,
    surface = Paper, onSurface = Ink,
    outline = Ink,
)

@Composable
fun DustbunnyTheme(content: @Composable () -> Unit) =
    MaterialTheme(colorScheme = Colors, typography = Typography, content = content)