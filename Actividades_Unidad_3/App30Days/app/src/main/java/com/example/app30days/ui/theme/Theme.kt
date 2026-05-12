import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Dentro de tu archivo Theme.kt
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF00FF41), // Verde Terminal
    secondary = Color(0xFF003B00),
    tertiary = Color(0xFF0D0208)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF216931),
    secondary = Color(0xFF53634F),
    background = Color(0xFFFFFBFE)
)