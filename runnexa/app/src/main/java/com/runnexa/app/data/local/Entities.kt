package com.runnexa.app.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class ActivityType { RUN, WALK, CYCLE, HIKE, INDOOR_RUN }
/** PENDING = not yet uploaded, SYNCED = in cloud, FAILED = retry later. Local data is never deleted on failure. */
enum class SyncState { PENDING, SYNCED, FAILED }
enum class Privacy { PUBLIC, FOLLOWERS, PRIVATE }

@Entity(tableName = "activities", indices = [Index("startTime"), Index("syncState")])
data class ActivityEntity(
    /** Client-generated UUID, reused as the Firestore doc id later so uploads are idempotent (no duplicates). */
    @PrimaryKey val id: String,
    val type: String,
    val title: String,
    val startTime: Long,
    val endTime: Long,
    val elapsedSec: Long,
    val movingSec: Long,
    val distanceM: Double,
    val elevationGainM: Double,
    val calories: Int,
    val avgSpeedMps: Double,
    val maxSpeedMps: Double,
    val privacy: String = Privacy.PRIVATE.name,
    val syncState: String = SyncState.PENDING.name,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(
    tableName = "track_points",
    foreignKeys = [ForeignKey(
        entity = ActivityEntity::class,
        parentColumns = ["id"],
        childColumns = ["activityId"],
        onDelete = ForeignKey.CASCADE,
    )],
    indices = [Index("activityId")],
)
data class TrackPointEntity(
    @PrimaryKey(autoGenerate = true) val pid: Long = 0,
    val activityId: String,
    val latitude: Double,
    val longitude: Double,
    val altitude: Double?,
    val accuracyM: Float,
    val speedMps: Float,
    val time: Long,
    /** Incremented on each pause/resume so gaps are not drawn or measured as distance. */
    val segment: Int,
)
