package cl.inacap.appnoticias

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import cl.inacap.appnoticias.ui.theme.AppNoticiasFirebaseTheme
import com.google.firebase.firestore.FirebaseFirestore

class AgregarNoticiaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppNoticiasFirebaseTheme {
                FormAgregarNoticia()
            }
        }
    }
}

@Composable
fun FormAgregarNoticia() {
    var titulo by remember { mutableStateOf("") }
    var resumen by remember { mutableStateOf("") }
    var contenido by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var cargando by remember { mutableStateOf(false) }

    val db = FirebaseFirestore.getInstance()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Agregar Noticia",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = resumen,
            onValueChange = { resumen = it },
            label = { Text("Resumen") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = contenido,
            onValueChange = { contenido = it },
            label = { Text("Contenido") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 5
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = autor,
            onValueChange = { autor = it },
            label = { Text("Autor") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text("Fecha") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                if (titulo.isBlank() || resumen.isBlank() || contenido.isBlank() ||
                    autor.isBlank() || fecha.isBlank()) {
                    Toast.makeText(context, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                cargando = true

                val docRef = db.collection("noticias").document()
                val noticia = Noticia(
                    id = docRef.id,
                    titulo = titulo,
                    resumen = resumen,
                    contenido = contenido,
                    autor = autor,
                    fecha = fecha
                )

                docRef.set(noticia)
                    .addOnSuccessListener {
                        cargando = false
                        Toast.makeText(context, "Noticia guardada", Toast.LENGTH_SHORT).show()

                        // Limpiar formulario
                        titulo = ""
                        resumen = ""
                        contenido = ""
                        autor = ""
                        fecha = ""
                    }
                    .addOnFailureListener { e ->
                        cargando = false
                        Toast.makeText(context, "Error al guardar: ${e.message}", Toast.LENGTH_SHORT).show()
                    }

            },
            enabled = !cargando,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (cargando) "Guardando..." else "Guardar noticia")
        }
    }
}

