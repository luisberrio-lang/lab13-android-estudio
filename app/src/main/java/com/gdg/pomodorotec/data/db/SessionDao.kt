package com.gdg.pomodorotec.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {
    @Query("SELECT * FROM sessions ORDER BY startTimeMillis DESC")
    fun observeSessions(): Flow<List<SessionEntity>>

    @Query("SELECT COUNT(*) FROM sessions WHERE mode = :mode AND startTimeMillis >= :startOfDayMillis")
    fun observeCompletedToday(mode: String, startOfDayMillis: Long): Flow<Int>

    @Insert
    suspend fun insertSession(session: SessionEntity)

    @Query("DELETE FROM sessions")
    suspend fun clearSessions()
}
