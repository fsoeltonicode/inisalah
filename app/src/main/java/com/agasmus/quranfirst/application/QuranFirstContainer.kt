package com.agasmus.quranfirst.application
import com.agasmus.quranfirst.domain.usecase.GetPreferredLanguageUseCase
interface QuranFirstContainer {
    val getPreferredLanguage: GetPreferredLanguageUseCase
}
