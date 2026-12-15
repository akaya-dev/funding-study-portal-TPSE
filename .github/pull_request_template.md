
# Code Review Checklist

## Review Process
- Every change is made on its own branch and merged into `main` only via a Pull Request.
- No direct pushes to `main`.
- Every PR needs at least 1 approval before merging.
- All team members take turns reviewing (no fixed reviewer).
- The author does not review their own PR.
- Feedback is written as comments in the PR so it stays traceable.

## General
- [ ] The PR has a clear title and a short description of what was changed and why.
- [ ] The PR is linked to the related GitHub issue.
- [ ] The PR is small and focused on one topic.
- [ ] The code builds and the application starts without errors.
- [ ] No unused code, commented-out code or leftover debug output.

## Code Quality
- [ ] Names of classes, methods and variables are clear and meaningful.
- [ ] Methods are short and do one thing.
- [ ] No duplicated code.
- [ ] Code follows the existing project structure (controller / service / repository in the backend, components in the frontend).

## Functionality
- [ ] The change does what the issue describes.
- [ ] Edge cases are handled (empty fields, negative numbers, wrong file types).
- [ ] Input is validated in the backend, not only in the frontend.
- [ ] Error messages are understandable for the user.

## Security and Data Protection
- [ ] No real personal or bank data in the code, tests or repository. Only synthetic test data.
- [ ] No passwords, tokens or secrets in the code.
- [ ] No internal details are sent to the client (server file paths, stack traces, exception messages).
- [ ] Only users with the correct role can access the new functionality.
- [ ] Sensitive data (e.g. IBAN, BIC) is stored and transferred securely.

## Testing
- [ ] New backend logic is covered by JUnit tests.
- [ ] All existing tests pass and the CI check is green.
- [ ] Frontend changes were tested manually by another team member using `docs/testing/manual-test-checklist.md` and a protocol was added to `docs/testing/test-protocols/`.

## Frontend
- [ ] Texts and labels are correct for our project (no leftover placeholder text).
- [ ] The UI works on desktop, and the participant view also works on mobile.
- [ ] Form fields have proper validation and clear error messages.

## Documentation
- [ ] README is updated if setup or run instructions changed.
- [ ] New configuration options are documented.