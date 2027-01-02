package com.agasmus.quranfirst.application
import com.agasmus.quranfirst.domain.repository.UserPreferencesRepository
import com.agasmus.quranfirst.domain.usecase.GetPreferredLanguageUseCase
class DefaultQuranFirstContainer(preferencesRepository: UserPreferencesRepository) : QuranFirstContainer {
    override val getPreferredLanguage = GetPreferredLanguageUseCase(preferencesRepository)
}
