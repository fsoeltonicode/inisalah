package com.agasmus.quranfirst.domain.usecase
import com.agasmus.quranfirst.domain.model.AppLanguage
import com.agasmus.quranfirst.domain.repository.UserPreferencesRepository
class GetPreferredLanguageUseCase(private val repository: UserPreferencesRepository) {
    suspend operator fun invoke(): AppLanguage = repository.getPreferredLanguage()
}
