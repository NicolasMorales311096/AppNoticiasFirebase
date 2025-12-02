package cl.inacap.appnoticias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import cl.inacap.appnoticias.ui.theme.AppNoticiasFirebaseTheme
import cl.inacap.appnoticias.ui.theme.DetalleNoticiaScreen

class DetalleNoticiaActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ID que viene desde MainActivity
        val idNoticia = intent.getStringExtra("idNoticia") ?: ""

        setContent {
            AppNoticiasFirebaseTheme {
                DetalleNoticiaScreen(idNoticia)
            }
        }
    }
}
