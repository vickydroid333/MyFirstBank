# AI Usage Log

This project used AI-assisted development intentionally and iteratively rather than as blind code generation.

## Tools Used

- GitHub Copilot / AI coding assistant workflow for:
  - schema drafting
  - renderer expansion
  - Compose component generation
  - reducer extraction
  - mock API contract generation
  - test scaffolding
  - documentation synthesis

## How AI Was Used

### 1. Architecture setup
- expanded the SDUI schema to support server-driven screen contracts
- separated responsibilities across `app`, `design-system`, and `engine`

### 2. Schema design
- defined sealed `SDUIComponent` and `SDUIAction` models
- introduced `SDUITopBar`, `ScreenRequest`, `ScreenResponse`, and repository interfaces
- added `metadata.schemaVersion` to mocked payloads

### 3. UI implementation
- generated reusable Compose components in `design-system`
- mapped JSON-driven screen sections to those shared components in `ComponentRenderer`

### 4. State management refinement
- extracted reducer logic into `SDUIReducer`
- preserved immutable state and intent-driven updates in `SDUIViewModel`

### 5. Testing and hardening
- created reducer tests, JSON parsing tests, bootstrap tests, and navigation tests
- reviewed schema/discriminator conflicts and corrected them (`button_type`)

## Manual Review / Validation

AI-generated output was manually reviewed and adjusted for:

- sealed-class JSON discriminator correctness
- top-bar behavior driven from JSON instead of hardcoded activity logic
- MVI flow consistency
- visual alignment with the provided banking mockups

## Outcome

AI was used as a productivity accelerator for architecture, schema design, UI generation, testing, and documentation while preserving manual control over correctness and project structure.
