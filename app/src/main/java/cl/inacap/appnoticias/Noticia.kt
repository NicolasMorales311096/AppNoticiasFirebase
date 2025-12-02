package cl.inacap.appnoticias

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

// ===========================
// MODELO DE DATOS NOTICIA
// ===========================
data class Noticia(
    val id: String = "",
    val titulo: String = "",
    val resumen: String = "",
    val contenido: String = "",   // 👈 CAMPO NUEVO (OBLIGATORIO)
    val autor: String = "",
    val fecha: String = ""
)

// ===========================
// HOME (lista de noticias)
// ===========================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNoticiaClick: (Noticia) -> Unit,
    onAgregarClick: () -> Unit
) {
    val repo = remember { NoticiasRepository() }

    var noticias by remember { mutableStateOf<List<Noticia>>(emptyList()) }
    var cargando by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }

    // Cargar noticias desde Firestore
    LaunchedEffect(Unit) {
        try {
            noticias = repo.getNoticias()
        } catch (e: Exception) {
            error = "Error al cargar las noticias"
        } finally {
            cargando = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("App Noticias") },
                actions = {
                    IconButton(onClick = onAgregarClick) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "Agregar noticia"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                cargando -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                error != null -> {
                    Text(
                        text = error ?: "",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                noticias.isEmpty() -> {
                    Text(
                        text = "No hay noticias disponibles",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(noticias) { noticia ->
                            NoticiaCard(
                                noticia = noticia,
                                onClick = { onNoticiaClick(noticia) }
                            )
                        }
                    }
                }
            }
        }
    }
}

// ===========================
// CARD DE CADA NOTICIA
// ===========================
@Composable
fun NoticiaCard(
    noticia: Noticia,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = noticia.titulo,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = noticia.resumen,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Por ${noticia.autor} - ${noticia.fecha}",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}
