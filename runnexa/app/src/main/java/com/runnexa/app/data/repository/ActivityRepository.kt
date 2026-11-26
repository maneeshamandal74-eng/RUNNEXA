package com.runnexa.app.data.repository

import com.runnexa.app.data.local.*
import kotlinx.coroutines.flow.Flow

/** Room is the single source of truth. Cloud sync (Milestone 3) reads from here and only updates syncState. */
class ActivityRepository(
    private val activities: ActivityDao,
    private val points: TrackPointDao,
) {
    fun observeAll(): Flow<List<ActivityEntity>> = activities.observeAll()
    fun observe(id: String): Flow<ActivityEntity?> = activities.observe(id)
    fun observeSince(from: Long): Flow<List<ActivityEntity>> = activities.observeSince(from)
    fun observePoints(id: String): Flow<List<TrackPointEntity>> = points.observe(id)

    suspend fun save(activity: ActivityEntity, trackPoints: List<TrackPointEntity>) {
        activities.upsert(activity)
        if (trackPoints.isNotEmpty()) points.insertAll(trackPoints)
    }

    suspend fun delete(id: String) = activities.delete(id) // track points cascade
}
