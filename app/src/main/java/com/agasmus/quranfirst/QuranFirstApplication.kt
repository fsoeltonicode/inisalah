package com.agasmus.quranfirst

import android.app.Application
import com.agasmus.quranfirst.application.DefaultQuranFirstContainer
import com.agasmus.quranfirst.application.QuranFirstContainer
import com.agasmus.quranfirst.data.repository.InMemoryUserPreferencesRepository

class QuranFirstApplication : Application() {
    lateinit var container: QuranFirstContainer
        private set
    override fun onCreate() {
        super.onCreate()
        container = DefaultQuranFirstContainer(InMemoryUserPreferencesRepository())
    }
}
