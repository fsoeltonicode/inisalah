package com.agasmus.quranfirst.domain.repository
import com.agasmus.quranfirst.domain.model.AppLanguage
interface UserPreferencesRepository {
    suspend fun getPreferredLanguage(): AppLanguage
}
