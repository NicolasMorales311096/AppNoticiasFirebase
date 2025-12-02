package cl.inacap.appnoticias

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.google.firebase.auth.FirebaseAuth
import cl.inacap.appnoticias.ui.theme.AppNoticiasFirebaseTheme
import cl.inacap.appnoticias.Noticia

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {

    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (auth.currentUser == null) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        setContent {
            AppNoticiasFirebaseTheme {

                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = { Text("Noticias") },
                            actions = {
                                TextButton(
                                    onClick = {
                                        auth.signOut()
                                        startActivity(Intent(this@MainActivity, LoginActivity::class.java))
                                        finish()
                                    }
                                ) {
                                    Text("Cerrar sesión")
                                }
                            }
                        )
                    }
                ) { padding ->

                    Column(modifier = Modifier.padding(padding)) {

                        HomeScreen(
                            onNoticiaClick = { noticia: Noticia ->
                                val intent = Intent(this@MainActivity, DetalleNoticiaActivity::class.java)
                                intent.putExtra("idNoticia", noticia.id)
                                startActivity(intent)
                            },
                            onAgregarClick = {
                                val intent = Intent(this@MainActivity, AgregarNoticiaActivity::class.java)
                                startActivity(intent)
                            }
                        )
                    }
                }
            }
        }
    }
}
