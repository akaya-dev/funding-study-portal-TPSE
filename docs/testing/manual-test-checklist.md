# Manual Test Checklist (UI)

The UI is tested manually because it is not sensibly automatable for us.
The backend is covered by automated tests (see [TESTING.md](../../TESTING.md)).

**When:** after a feature is finished (before its PR is merged) and before every meeting with the client (AG meeting).
**Who:** a team member who did **not** develop the feature.
**How:** start the app (`./gradlew bootRun`, open http://localhost:8080/form), work through every case,
copy [protocol-template.md](test-protocols/protocol-template.md) to `test-protocols/YYYY-MM-DD.md` and fill it in.

Use synthetic test data only (no real names, e-mails or bank data).

| ID   | Test case | Steps | Expected result |
|------|-----------|-------|-----------------|
| M-01 | Form loads | Open `/` and `/form` | Form with all sections is shown at both URLs, no console errors |
| M-02 | Live total calculation | Set participants = 10, money per participant = 12.50, extra costs = 5 | Total shows €130.00 and updates immediately on every change |
| M-03 | Required fields | Click "Submit Request" with empty fields | Browser blocks submit and marks the missing fields |
| M-04 | Word limit | Enter more than 150 words in the study description and submit | Error message about the 150-word limit, no submission |
| M-05 | Declaration template download | Click the download link in the Non-Funding Declaration section | `Non-Funding-Declaration.pdf` downloads and opens |
| M-06 | Wrong upload type | Upload a `.txt` or `.png` file as declaration | Error "Please upload a valid signed PDF document" |
| M-07 | Submit without PDF | Fill all fields, do not upload a PDF, submit | Error asking to upload the signed declaration |
| M-08 | Successful submission | Fill all fields with valid data, upload a PDF, submit | "Request pending" view is shown with the correct data and total; entry appears in `submissions.txt`, PDF in `uploads/` |
| M-09 | Reset / back to form | Click "Reset Form"; after a submission click the back button | All fields return to their default values, uploaded file is removed |
| M-10 | Backend not reachable | Stop the backend, submit the form | Error "Could not reach the server" is shown, the page does not crash |
| M-11 | Mobile layout | Open the form with browser dev tools in a mobile view (e.g. 375 px wide) | Everything is readable and usable, no horizontal scrolling |
