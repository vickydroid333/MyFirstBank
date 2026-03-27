# MyFirstBank (Android, SDUI + MVI)

This project is an Android-only implementation of the assignment (iOS explicitly excluded).

## Architecture

- **Pattern**: MVI with unidirectional data flow
- **State**: `SDUIState` (immutable data class)
- **Intents**: `SDUIIntent`
- **Reducer**: `SDUIReducer.reduce(state, intent)` (pure function)
- **Effects**: `SDUIViewModel` handles side effects (mock API fetch, action handling)

## Module Design

- `app`: activity shell, top/bottom bars, renderer wiring
- `design-system`: reusable Compose components (`Architect*`)
- `engine`: SDUI schema, parser, reducer, ViewModel, mock API repository
- `core`: reserved for shared cross-cutting concerns
- `feature/*`: feature modules, integrated through SDUI contracts

## Server-Driven UI and Navigation

All screen layouts and actions are served as mocked JSON payloads in:

- `engine/src/main/java/com/example/myfirstbank/engine/sdui/MockScreenJsonApi.kt`

Payloads are decoded into `SDUIScreen` using polymorphic serialization:

- `engine/src/main/java/com/example/myfirstbank/engine/sdui/SDUIJsonParser.kt`

Navigation is action-driven via JSON `SDUIAction.Navigate` (no hardcoded destination transitions in activity).

## JSON Contract (Core Shapes)

- `SDUIScreen`: `id`, `topBar`, `components`, `bottomNavigation`
- `SDUITopBar`: title + leading mode (`LOGO`, `PROFILE`, `BACK`, `NONE`) + optional `backAction`
- `SDUIComponent` (sealed): screen sections and widgets (`home_net_worth_summary`, `portfolio_account_card`, `beneficiary_grid`, ...)
- `SDUIAction` (sealed): `navigate`, `api_call`, `show_toast`, `open_url`
- `SDUIStyle`: background, margin, padding, corner radius, elevation for API-driven layout/styling

Payloads also expose `metadata.schemaVersion` for schema evolution.

## Component Mapping

- **Home**: `HomeNetWorthSummary`, `HomeActionTiles`, `RelationshipsSection`, `PortfolioGrowthPanel`, `HomeActivitySection`, `PromoBanner`
- **Payments**: `PaymentStepHeader`, `SourceAccountSelector`, `AmountInputCard`, `NoteInput`, `BeneficiaryGrid`, `TransferLimitCard`
- **Accounts**: `AccountsBalanceSummary`, `PortfolioAccountCard`, `RecentActivitySection`
- **Profile**: `ProfileHeader`, `SectionHeader`, `InfoCard`, `SettingsGroup`, `Footer`

Each component maps to reusable composables in:

- `design-system/src/main/java/com/example/myfirstbank/designsystem/components/BankingComponents.kt`

## Navigation Design

- Bottom nav item actions are JSON `navigate` actions.
- CTA buttons and card taps map to JSON actions.
- Back behavior for Add Beneficiary is controlled by `topBar.backAction` from JSON.

## Testing

Implemented tests in `engine/src/test/java/com/example/myfirstbank/engine/sdui`:

- `SDUIReducerTest`: reducer state transitions
- `SDUIJsonParsingTest`: JSON parsing and polymorphic decoding
- `SDUINavigationHandlingTest`: action-driven navigation handling
- `SDUIBootstrapNavigationTest`: API-driven initial route/bootstrap

## AI Usage (Workflow)

AI assistance was used for:

- SDUI schema expansion
- MVI reducer extraction
- JSON contract drafting and mock payload generation
- component generation and refactoring
- test scaffolding and coverage completion
- documentation consolidation

All generated output was manually reviewed and integrated to align with project architecture.

Detailed AI usage evidence is documented in:

- `docs/AI_USAGE.md`

## Run

```bash
./gradlew test
./gradlew :app:assembleDebug
```

On Windows (`cmd.exe`):

```bat
gradlew.bat test
gradlew.bat :app:assembleDebug
```
