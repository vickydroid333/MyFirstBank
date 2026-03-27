# Assignment Compliance (Android Scope)

This document tracks compliance for the assignment requirements. iOS is excluded per current submission scope.

## Scope

- Platform in scope: Android (Jetpack Compose)
- Platform excluded: iOS SwiftUI 5

## Criteria Matrix

| Requirement | Status | Implementation |
|---|---|---|
| Production-grade mocked app | Met (assignment scope) | End-to-end mocked flow exists with JSON-backed SDUI, reducer-based state, repository contracts, and reusable design system |
| MVI + unidirectional flow + immutable state | Met | `SDUIState` immutable, intents via `SDUIIntent`, pure reducer in `SDUIReducer` |
| Jetpack Compose | Met | UI built with Compose in app + design-system |
| Modularization (`core`, `design-system`, `engine`, feature layers) | Met | Modules present and integrated |
| Reusable UI in design-system | Met | Shared `Architect*` components in design-system module |
| Server-driven UI via JSON | Met | Screens fetched as mocked JSON (`MockScreenJsonApi`) and decoded to `SDUIScreen`; styles also flow through `SDUIStyle` |
| Dynamic navigation API-driven | Met | Navigation via JSON `SDUIAction.Navigate` and interpreted by ViewModel |
| API contracts and mocking | Met | `ScreenRequest`, `ScreenResponse`, `ScreenRepository`, `MockScreenRepository` |
| No real backend dependency | Met | All payloads served from mock JSON provider |
| Strict reducer-based transformations | Met | State updates centralized through `SDUIReducer.reduce(...)` |
| Code quality / clean separation | Met | Responsibilities split across app shell, engine contracts/reducer/repository, and design-system composables |
| Unit tests: reducer | Met | `SDUIReducerTest` |
| Unit tests: JSON parsing | Met | `SDUIJsonParsingTest` |
| Unit tests: navigation handling | Met | `SDUINavigationHandlingTest`, `SDUIBootstrapNavigationTest` |
| Documentation of architecture/schemas/mapping/nav/AI usage | Met | `README.md` + `docs/ASSIGNMENT_COMPLIANCE.md` + `docs/AI_USAGE.md` |

## Key Files

- SDUI models: `engine/src/main/java/com/example/myfirstbank/engine/sdui/SDUISchema.kt`
- Reducer: `engine/src/main/java/com/example/myfirstbank/engine/sdui/SDUIReducer.kt`
- ViewModel: `engine/src/main/java/com/example/myfirstbank/engine/sdui/SDUIViewModel.kt`
- Mock API + contracts:
  - `engine/src/main/java/com/example/myfirstbank/engine/sdui/MockScreenRepository.kt`
  - `engine/src/main/java/com/example/myfirstbank/engine/sdui/MockScreenJsonApi.kt`
  - `engine/src/main/java/com/example/myfirstbank/engine/sdui/SDUIJsonParser.kt`
- Renderer: `engine/src/main/java/com/example/myfirstbank/engine/sdui/ComponentRenderer.kt`
- Shared UI components: `design-system/src/main/java/com/example/myfirstbank/designsystem/components/BankingComponents.kt`
- App shell + top/bottom bars: `app/src/main/java/com/example/myfirstbank/MainActivity.kt`
- Tests: `engine/src/test/java/com/example/myfirstbank/engine/sdui/*`

## Optional Hardening (Not required for current assignment scope)

1. Add dependency injection for repository/parser provisioning.
2. Add CI checks for unit tests and formatting.
3. Add integration tests for full screen load + action chains.
4. Expand style-token coverage beyond the current `SDUIStyle` wrapper approach.
