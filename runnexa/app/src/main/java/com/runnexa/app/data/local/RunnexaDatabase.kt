package com.runnexa.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ActivityEntity::class, TrackPointEntity::class], version = 1, exportSchema = false)
abstract class RunnexaDatabase : RoomDatabase() {
    abstract fun activityDao(): ActivityDao
    abstract fun trackPointDao(): TrackPointDao

    companion object {
        @Volatile private var instance: RunnexaDatabase? = null
        fun get(context: Context): RunnexaDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(context.applicationContext, RunnexaDatabase::class.java, "runnexa.db")
                .build().also { instance = it }
        }
    }
}
