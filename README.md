# CuisineCruise

Android recipe, ingredient and shopping list management application.

## Team

- S1 – Ignjatije
- S2 – Staša
- S3 – Sofija

## Technologies

- Java
- Android Studio
- XML
- Firebase Authentication
- Cloud Firestore

## Git Workflow

### Branches

- `main` – stable version
- `develop` – shared development branch
- `feature/*` – new functionality
- `fix/*` – bug fixes
- `chore/*` – project configuration

Branch examples:

- `feature/s1-authentication`
- `feature/s2-recipe-search`
- `feature/s3-home-screen`

### Starting a New Task

```bash
git switch develop
git pull origin develop
git switch -c feature/s1-authentication
```

### Commit Messages

Format: `type(scope): description`

Commit messages must be written in English.

| Type | Purpose |
|------|---------|
| feat | New functionality |
| fix | Bug fix |
| refactor | Code restructuring |
| docs | Documentation |
| test | Tests |
| chore | Project configuration |

Examples:

- `feat(auth): implement user registration`
- `fix(profile): validate user input`
- `feat(recipe): add recipe details`
- `chore(firebase): configure authentication`
- `docs(readme): update setup instructions`

### Pull Requests

- Base branch: `develop`
- Compare branch: feature or fix branch
- Test changes before merging.

Title example:

`[S1] Implement user authentication`

PR description:

- Summary
- Changes
- Testing

Start every new task from an updated `develop` branch.
Do not commit directly to `main`.

### Code Conventions

- Use English for all code and application content.
- Classes: PascalCase.
- Methods and variables: camelCase.
- Constants: UPPER_SNAKE_CASE.
- XML resources: snake_case.
- Never commit private keys, passwords or access tokens.

## Getting Started

1. Clone the repository.
2. Open it in Android Studio.
3. Synchronize Gradle.
4. Start an Android emulator.
5. Run the application.

Firebase configuration instructions will be added later.