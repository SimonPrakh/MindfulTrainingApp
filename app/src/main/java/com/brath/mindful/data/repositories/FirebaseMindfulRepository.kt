package com.brath.mindful.data.repositories

import com.brath.mindful.data.models.Complex
import com.brath.mindful.data.models.Preset
import com.brath.mindful.data.models.Session
import com.brath.mindful.data.models.User
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class FirebaseMindfulRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : MindfulRepository {

    override fun getUser(uid: String): Flow<User?> = callbackFlow {
        val listener = firestore.collection("users").document(uid).addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            val user = snapshot?.toObject(User::class.java)
            trySend(user)
        }
        awaitClose { listener.remove() }
    }

    override suspend fun saveUser(user: User) {
        if (user.uid.isNotEmpty()) {
            firestore.collection("users").document(user.uid).set(user).await()
        }
    }

    override fun getPresets(userId: String): Flow<List<Preset>> = callbackFlow {
        val listener = firestore.collection("presets")
            .whereEqualTo("userId", userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val presets = snapshot?.toObjects(Preset::class.java) ?: emptyList()
                trySend(presets)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun savePreset(preset: Preset) {
        val ref = if (preset.id.isEmpty()) firestore.collection("presets").document() 
                  else firestore.collection("presets").document(preset.id)
        val newPreset = preset.copy(id = ref.id)
        ref.set(newPreset).await()
    }

    override suspend fun deletePreset(presetId: String) {
        firestore.collection("presets").document(presetId).delete().await()
    }

    override fun getComplexes(userId: String): Flow<List<Complex>> = callbackFlow {
        val listener = firestore.collection("complexes")
            .whereEqualTo("userId", userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val complexes = snapshot?.toObjects(Complex::class.java) ?: emptyList()
                trySend(complexes)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun saveComplex(complex: Complex) {
        val ref = if (complex.id.isEmpty()) firestore.collection("complexes").document() 
                  else firestore.collection("complexes").document(complex.id)
        val newComplex = complex.copy(id = ref.id)
        ref.set(newComplex).await()
    }

    override suspend fun deleteComplex(complexId: String) {
        firestore.collection("complexes").document(complexId).delete().await()
    }

    override fun getSessions(userId: String): Flow<List<Session>> = callbackFlow {
        val listener = firestore.collection("sessions")
            .whereEqualTo("userId", userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val sessions = snapshot?.toObjects(Session::class.java) ?: emptyList()
                trySend(sessions)
            }
        awaitClose { listener.remove() }
    }

    override suspend fun saveSession(session: Session) {
        val ref = if (session.id.isEmpty()) firestore.collection("sessions").document() 
                  else firestore.collection("sessions").document(session.id)
        val newSession = session.copy(id = ref.id)
        ref.set(newSession).await()
    }
}
