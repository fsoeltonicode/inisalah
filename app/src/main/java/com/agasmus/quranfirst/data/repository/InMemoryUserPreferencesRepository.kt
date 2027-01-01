package com.agasmus.quranfirst.data.repository
import com.agasmus.quranfirst.domain.model.AppLanguage
import com.agasmus.quranfirst.domain.repository.UserPreferencesRepository
/** Temporary bootstrap adapter. Replace with DataStore before preferences become user-facing. */
class InMemoryUserPreferencesRepository(
    private val language: AppLanguage = AppLanguage.INDONESIAN
) : UserPreferencesRepository {
    override suspend fun getPreferredLanguage(): AppLanguage = language
}
