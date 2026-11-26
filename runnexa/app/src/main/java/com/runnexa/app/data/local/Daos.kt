package com.runnexa.app.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ActivityDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsert(a: ActivityEntity)
    @Query("SELECT * FROM activities ORDER BY startTime DESC") fun observeAll(): Flow<List<ActivityEntity>>
    @Query("SELECT * FROM activities WHERE id = :id") fun observe(id: String): Flow<ActivityEntity?>
    @Query("SELECT * FROM activities WHERE startTime >= :from") fun observeSince(from: Long): Flow<List<ActivityEntity>>
    @Query("SELECT * FROM activities WHERE syncState != 'SYNCED'") suspend fun pending(): List<ActivityEntity>
    @Query("UPDATE activities SET syncState = :state WHERE id = :id") suspend fun setSync(id: String, state: String)
    @Query("DELETE FROM activities WHERE id = :id") suspend fun delete(id: String)
}

@Dao
interface TrackPointDao {
    @Insert suspend fun insertAll(points: List<TrackPointEntity>)
    @Query("SELECT * FROM track_points WHERE activityId = :id ORDER BY time") fun observe(id: String): Flow<List<TrackPointEntity>>
    @Query("SELECT * FROM track_points WHERE activityId = :id ORDER BY time") suspend fun get(id: String): List<TrackPointEntity>
}
