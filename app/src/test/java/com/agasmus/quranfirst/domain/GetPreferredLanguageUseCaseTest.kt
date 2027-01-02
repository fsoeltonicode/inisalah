package com.agasmus.quranfirst.domain
import com.agasmus.quranfirst.domain.model.AppLanguage
import com.agasmus.quranfirst.domain.repository.UserPreferencesRepository
import com.agasmus.quranfirst.domain.usecase.GetPreferredLanguageUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
class GetPreferredLanguageUseCaseTest {
    @Test
    fun returnsLanguageFromRepository() = runBlocking {
        val repository = FakePreferencesRepository(AppLanguage.ENGLISH)
        val result = GetPreferredLanguageUseCase(repository).invoke()
        assertEquals(AppLanguage.ENGLISH, result)
    }
    private class FakePreferencesRepository(private val language: AppLanguage) : UserPreferencesRepository {
        override suspend fun getPreferredLanguage(): AppLanguage = language
    }
}
