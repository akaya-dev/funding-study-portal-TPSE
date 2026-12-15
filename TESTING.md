# Testing

## What is tested and how

| Level | What | Tool | Where |
|-------|------|------|-------|
| Unit tests | `FormController` logic: calculating the total, saving the submission to the txt file and the PDF, rejecting non-PDF files | JUnit 5 | `src/test/java/.../controller/FormControllerTests.java` |
| Integration tests | `/api/submit` and `/form` via real HTTP requests through Spring MVC: valid submission, missing PDF, wrong file type, missing required fields, forwarding to the React app | JUnit 5 + Spring MockMvc | `src/test/java/.../controller/FormControllerWebTests.java` |
| Smoke test | The Spring application context starts | Spring Boot Test | `src/test/java/.../StudentFundingPortalApplicationTests.java` |
| Coverage | Line and branch coverage of the backend | JaCoCo | `build/reports/jacoco/test/html/index.html` |
| Manual UI tests | Form behaviour, client-side validation, upload, live total, mobile layout | Checklist | [docs/testing/manual-test-checklist.md](docs/testing/manual-test-checklist.md) |

The UI (React frontend) is tested manually with the checklist because automated UI tests are not worthwhile for us right now.

## Continuous Integration

GitHub Actions ([.github/workflows/ci.yml](.github/workflows/ci.yml)) runs `./gradlew build` on **every push and every pull request**.
That builds the backend and frontend, runs all automated tests and creates the coverage report.
A PR may only be merged when CI has passed.

Run locally: `./gradlew build` (or `./gradlew test`).

## When and who

| What | When | Who |
|------|------|-----|
| Automated tests | Automatically on every push / PR (CI); locally before pushing | Written by the developer of a feature, together with the feature |
| Fixing failing tests | As soon as CI turns red | Developer of the change that broke it |
| Manual UI checklist | After a feature is finished (before merging its PR) and before every AG meeting | A team member who did **not** develop the feature (rotating: <name 1>, <name 2>, <name 3>, ...) |

## Where to find results

- **CI runs and test results:** GitHub repository → *Actions* tab → workflow "CI"
- **Test and coverage reports:** in each CI run under *Artifacts* (`test-report`, `coverage-report`)
- **Manual test protocols:** [docs/testing/test-protocols/](docs/testing/test-protocols/)
