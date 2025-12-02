package cl.inacap.appnoticias.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormAgregarNoticia() {
    val db = FirebaseFirestore.getInstance()

    var titulo by remember { mutableStateOf(TextFieldValue("")) }
    var resumen by remember { mutableStateOf(TextFieldValue("")) }
    var contenido by remember { mutableStateOf(TextFieldValue("")) }
    var autor by remember { mutableStateOf(TextFieldValue("")) }
    var fecha by remember { mutableStateOf(TextFieldValue("")) }

    var mensajeError by remember { mutableStateOf<String?>(null) }
    var mostrarExito by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Agregar noticia", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = resumen,
            onValueChange = { resumen = it },
            label = { Text("Resumen") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = contenido,
            onValueChange = { contenido = it },
            label = { Text("Contenido") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = autor,
            onValueChange = { autor = it },
            label = { Text("Autor") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text("Fecha") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                // Validaciones básicas
                if (titulo.text.isBlank() ||
                    resumen.text.isBlank() ||
                    contenido.text.isBlank() ||
                    autor.text.isBlank() ||
                    fecha.text.isBlank()
                ) {
                    mensajeError = "Completa todos los campos antes de guardar."
                    return@Button
                }

                val data = hashMapOf(
                    "titulo" to titulo.text,
                    "resumen" to resumen.text,
                    "contenido" to contenido.text,
                    "autor" to autor.text,
                    "fecha" to fecha.text
                )

                db.collection("noticias")
                    .add(data)
                    .addOnSuccessListener {
                        // Limpiar formulario
                        titulo = TextFieldValue("")
                        resumen = TextFieldValue("")
                        contenido = TextFieldValue("")
                        autor = TextFieldValue("")
                        fecha = TextFieldValue("")
                        mensajeError = null
                        mostrarExito = true
                    }
                    .addOnFailureListener { e ->
                        mensajeError = "Error al guardar la noticia: ${e.message}"
                    }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar noticia")
        }

        // Mensaje de error
        mensajeError?.let { msg ->
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = msg, color = MaterialTheme.colorScheme.error)
        }
    }

    // AlertDialog de éxito
    if (mostrarExito) {
        AlertDialog(
            onDismissRequest = { mostrarExito = false },
            confirmButton = {
                TextButton(onClick = { mostrarExito = false }) {
                    Text("Aceptar")
                }
            },
            title = { Text("Noticia agregada") },
            text = { Text("La noticia se guardó correctamente en Firestore.") }
        )
    }
}
