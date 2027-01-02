# Quran First — Architecture Foundation
## Architecture style
A modular monolith in one Android Gradle application module, with Clean Architecture boundaries enforced by package ownership and dependency direction. Extract Gradle modules only when there is a concrete build, ownership, or reuse reason.
## Package ownership
- `presentation`: Compose UI, navigation, screen state, and UI components. No direct data-source access.
- `application`: use-case orchestration and the composition root.
- `domain`: business models, repository contracts, policies, and use cases. Pure Kotlin; no Android, Compose, Room, or SDK dependencies.
- `data`: repository implementations and local/remote data sources.
- `platform.android`: Android APIs for audio, microphone, services, permissions, and SDK adapters.
- `diagnostics`: logging, reporting, and monitoring.
## Dependency direction
- Presentation -> Application / Domain contracts
- Application -> Domain
- Data -> Domain contracts
- Platform adapters -> Domain / Application contracts
- Domain -> no outer layer
The domain layer must never import Android, Compose, Room, or third-party SDK types.
## Composition
Dependencies are assembled once in `QuranFirstApplication` through `QuranFirstContainer`. UI receives the container from the Activity root. Feature screens do not instantiate repositories or platform services.
## Feature boundaries
Quran Reader, Tilawa, and Focus remain separate presentation/application/domain feature packages. Tilawa SDK output is not a business decision. Qualification policy belongs to the application/domain boundary; Focus session access must have one authoritative controller. Uncertain, failed, or cancelled verification must never grant verified progress.
## Stage 1 scope
Android app identity, package structure, light visual tokens, composition root, one domain contract/use case, a temporary in-memory adapter, unit test, and CI. Splash/onboarding and persistent storage are Stage 2.
## Temporary implementation notes
The in-memory preferences adapter is bootstrap-only. Replace it with DataStore before exposing editable preferences. Do not add Room, SQLCipher, audio capture, Tilawa SDK, or Focus services to this foundation milestone.
