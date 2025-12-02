package cl.inacap.appnoticias

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegistrarActivity : ComponentActivity() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RegistrarScreen(
                onRegistrar = { email, pass, pass2 ->

                    // Validaciones
                    if (email.isBlank() || pass.isBlank() || pass2.isBlank()) {
                        Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                        return@RegistrarScreen
                    }

                    if (!email.contains("@") || !email.contains(".")) {
                        Toast.makeText(this, "Correo inválido", Toast.LENGTH_SHORT).show()
                        return@RegistrarScreen
                    }

                    if (pass.length < 6) {
                        Toast.makeText(this, "La contraseña debe tener mínimo 6 caracteres", Toast.LENGTH_SHORT).show()
                        return@RegistrarScreen
                    }

                    if (pass != pass2) {
                        Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                        return@RegistrarScreen
                    }

                    // Crear usuario en FirebaseAuth
                    auth.createUserWithEmailAndPassword(email, pass)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {

                                val uid = auth.currentUser!!.uid

                                // Guardar en Firestore
                                val data = mapOf(
                                    "email" to email,
                                    "id" to uid
                                )

                                db.collection("usuarios").document(uid).set(data)

                                Toast.makeText(this, "Usuario registrado", Toast.LENGTH_SHORT).show()
                                finish()

                            } else {
                                Toast.makeText(
                                    this,
                                    "Error: ${task.exception?.message}",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                },
                onVolver = {
                    finish()
                }
            )
        }
    }
}

@Composable
fun RegistrarScreen(
    onRegistrar: (String, String, String) -> Unit,
    onVolver: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var pass2 by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Crear cuenta", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = pass2,
            onValueChange = { pass2 = it },
            label = { Text("Confirmar contraseña") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { onRegistrar(email, pass, pass2) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar")
        }

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedButton(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al inicio")
        }
    }
}

