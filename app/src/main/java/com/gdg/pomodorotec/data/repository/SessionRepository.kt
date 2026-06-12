package com.gdg.pomodorotec.data.repository

import com.gdg.pomodorotec.data.db.SessionDao
import com.gdg.pomodorotec.data.db.SessionEntity
import java.util.Calendar
import kotlinx.coroutines.flow.Flow

class SessionRepository(
    private val sessionDao: SessionDao
) {
    val sessions: Flow<List<SessionEntity>> = sessionDao.observeSessions()

    fun completedFocusSessionsToday(): Flow<Int> {
        val startOfDayMillis = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
        return sessionDao.observeCompletedToday(FOCUS_MODE, startOfDayMillis)
    }

    suspend fun addFocusSession(startTimeMillis: Long, durationSeconds: Int) {
        sessionDao.insertSession(
            SessionEntity(
                startTimeMillis = startTimeMillis,
                durationSeconds = durationSeconds,
                mode = FOCUS_MODE,
                note = "Sesión completada automáticamente"
            )
        )
    }

    suspend fun clearHistory() {
        sessionDao.clearSessions()
    }

    companion object {
        const val FOCUS_MODE = "Concentración"
    }
}
