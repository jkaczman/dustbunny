package rs.dustbunny

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import rs.dustbunny.ui.theme.DustbunnyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DustbunnyTheme {
                var role by rememberSaveable { mutableStateOf<Role?>(null) }
                Scaffold(Modifier.fillMaxSize()) { padding ->
                    when (role) {
                        null -> ChooseScreen(onChoose = { role = it }, Modifier.padding(padding))
                        Role.Camera -> Text("camera", Modifier.padding(padding))
                        Role.Viewer -> Text("viewer", Modifier.padding(padding))
                    }
                }
            }
        }
    }
}