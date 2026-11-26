package com.runnexa.app

import android.app.Application
import com.runnexa.app.data.local.RunnexaDatabase
import com.runnexa.app.data.repository.ActivityRepository

class RunnexaApp : Application() {
    val database by lazy { RunnexaDatabase.get(this) }
    val activityRepository by lazy { ActivityRepository(database.activityDao(), database.trackPointDao()) }
}
