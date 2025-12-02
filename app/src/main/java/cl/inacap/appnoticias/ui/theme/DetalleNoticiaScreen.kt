package cl.inacap.appnoticias.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.inacap.appnoticias.Noticia
import cl.inacap.appnoticias.NoticiasRepository

@Composable
fun DetalleNoticiaScreen(idNoticia: String) {

    val repo = NoticiasRepository()
    var noticia by remember { mutableStateOf<Noticia?>(null) }
    var cargando by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(idNoticia) {
        try {
            noticia = repo.getNoticiaById(idNoticia)
        } catch (e: Exception) {
            error = "Error al cargar la noticia"
        } finally {
            cargando = false
        }
    }

    when {
        cargando -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        error != null -> {
            Text(
                text = error!!,
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.error
            )
        }

        noticia != null -> {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = noticia!!.titulo,
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Por ${noticia!!.autor} - ${noticia!!.fecha}",
                    style = MaterialTheme.typography.bodySmall
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = noticia!!.resumen,
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = noticia!!.contenido,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
