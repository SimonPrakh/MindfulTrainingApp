package com.brath.mindful.data.repositories

import com.brath.mindful.data.models.Complex
import com.brath.mindful.data.models.Preset
import com.brath.mindful.data.models.Session
import com.brath.mindful.data.models.User
import kotlinx.coroutines.flow.Flow

interface MindfulRepository {
    // User
    fun getUser(uid: String): Flow<User?>
    suspend fun saveUser(user: User)

    // Presets
    fun getPresets(userId: String): Flow<List<Preset>>
    suspend fun savePreset(preset: Preset)
    suspend fun deletePreset(presetId: String)

    // Complexes
    fun getComplexes(userId: String): Flow<List<Complex>>
    suspend fun saveComplex(complex: Complex)
    suspend fun deleteComplex(complexId: String)

    // Sessions
    fun getSessions(userId: String): Flow<List<Session>>
    suspend fun saveSession(session: Session)
}
