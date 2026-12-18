package com.gas.pam_p14.repositori

import com.gas.pam_p14.modeldata.Siswa
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import kotlin.to

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>

    suspend fun postDataSiswa(siswa: Siswa)

    suspend fun getSatuSiswa(id: Long): Siswa?

    suspend fun editSatuSiswa(id: Long, siswa: Siswa)

    suspend fun hapusSatuSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { doc ->
                Siswa(
                    id = doc.getLong("id") ?: 0,
                    nama = doc.getString("nama") ?: "",
                    alamat = doc.getString("alamat") ?: "",
                    telepon = doc.getString("telpon") ?: ""
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
    
}