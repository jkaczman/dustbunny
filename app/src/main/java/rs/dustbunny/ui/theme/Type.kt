package rs.dustbunny.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import rs.dustbunny.R

val Excalifont = FontFamily(Font(R.font.excalifont))
val Typography = Typography(
    displaySmall = TextStyle(fontFamily = Excalifont, fontSize = 44.sp, lineHeight = 55.sp),
    titleMedium = TextStyle(fontFamily = Excalifont, fontSize = 24.sp, lineHeight = 30.sp),
    labelLarge = TextStyle(fontFamily = Excalifont, fontSize = 26.sp, lineHeight = 32.5.sp),
)