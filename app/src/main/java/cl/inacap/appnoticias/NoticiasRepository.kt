package cl.inacap.appnoticias

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class NoticiasRepository {

    private val db = FirebaseFirestore.getInstance()

    // ======================================
    // OBTENER TODAS LAS NOTICIAS
    // ======================================
    suspend fun getNoticias(): List<Noticia> {
        return try {
            val snapshot = db.collection("noticias").get().await()
            snapshot.documents.map { doc ->
                Noticia(
                    id = doc.id,
                    titulo = doc.getString("titulo") ?: "",
                    resumen = doc.getString("resumen") ?: "",
                    contenido = doc.getString("contenido") ?: "",
                    autor = doc.getString("autor") ?: "",
                    fecha = doc.getString("fecha") ?: ""
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    // ======================================
    // OBTENER UNA NOTICIA POR ID
    // ======================================
    suspend fun getNoticiaById(id: String): Noticia? {
        return try {
            val doc = db.collection("noticias").document(id).get().await()
            if (doc.exists()) {
                Noticia(
                    id = doc.id,
                    titulo = doc.getString("titulo") ?: "",
                    resumen = doc.getString("resumen") ?: "",
                    contenido = doc.getString("contenido") ?: "",
                    autor = doc.getString("autor") ?: "",
                    fecha = doc.getString("fecha") ?: ""
                )
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}
