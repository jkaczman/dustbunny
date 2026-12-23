package rs.dustbunny

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

enum class Role { Camera, Viewer }

/// This is the introductory screen that users see upon initially opening the app for the first time.
/// We have two 'roles' in this application:
///   [1] the "Camera Phone"
///   [2] the "Viewer Phone"
/// Before pairing, the user must clarify on each of the two phones which is which.
@Composable
fun ChooseScreen(onChoose: (Role) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(horizontal = 34.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.weight(1f))
        Image(painterResource(R.drawable.dustbunny_icon), contentDescription = null, Modifier.size(width = 115.dp, height = 155.dp))
        Spacer(Modifier.height(34.dp))
        Text("dustbunny", style = MaterialTheme.typography.displaySmall)
        Spacer(Modifier.height(16.dp))
        Text("Let's get you set up!", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.weight(0.92f))
        RoleButton("Assume camera role", filled = true) { onChoose(Role.Camera) }
        Spacer(Modifier.height(24.dp))
        RoleButton("Connect to camera", filled = false) { onChoose(Role.Viewer) }
        Spacer(Modifier.height(96.dp))
    }
}

@Composable
private fun RoleButton(text: String, filled: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(17.dp)
    val modifier = Modifier.fillMaxWidth().height(68.dp)
    if (filled) Button(onClick, modifier, shape = shape) { Text(text) }
    else OutlinedButton(onClick, modifier, shape = shape, border = BorderStroke(3.dp, MaterialTheme.colorScheme.outline)) { Text(text) }
}