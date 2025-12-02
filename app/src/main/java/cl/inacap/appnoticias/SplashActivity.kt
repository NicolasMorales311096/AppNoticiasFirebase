package cl.inacap.appnoticias

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.inacap.appnoticias.ui.theme.AppNoticiasFirebaseTheme
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppNoticiasFirebaseTheme {
                SplashScreen(
                    onFinish = {
                        val user = FirebaseAuth.getInstance().currentUser
                        if (user != null) {
                            startActivity(Intent(this, MainActivity::class.java))
                        } else {
                            startActivity(Intent(this, LoginActivity::class.java))
                        }
                        finish()
                    }
                )
            }
        }
    }
}

@Composable
fun SplashScreen(onFinish: () -> Unit) {

    // Coroutine que reemplaza el Thread.sleep
    LaunchedEffect(Unit) {
        delay(1500)
        onFinish()
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            CircularProgressIndicator(modifier = Modifier.size(70.dp))
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Cargando Noticias...",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

