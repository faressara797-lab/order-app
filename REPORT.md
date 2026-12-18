
# Order App - Testing Report

## 1. Defects Found

The first defect found was an incorrect discount condition.

Test that exposed the defect:

`checkout_subtotalExactly100_noDiscountApplied`

Fix applied:

Changed the discount condition from `>= 100` to `> 100`.

This ensures that the 10% discount is applied only when the subtotal is greater than 100.

## 2. Test Execution Speed

| Test Level | Execution Time |
|---|---|
| Unit Tests | Not recorded |
| API Tests | Approximately 214 ms (sum of displayed test durations) |
| UI Tests | 6.0 seconds |

The fastest tests were API tests.

The slowest tests were UI tests because they require browser interaction.

## 3. Test Pipeline Order

UI tests run last because they are slower and require a browser.

Unit tests run first because they are faster and detect basic logic errors early.

API tests run after unit tests to verify backend endpoints.

If UI tests ran first, the pipeline would take longer to detect simple errors.

## 4. Running Tests in CI Pipeline

The following changes were needed:

- Configure Java 25.
- Configure Node.js.
- Install Playwright dependencies.
- Install Chromium for UI tests.
- Start the Spring Boot backend.
- Wait until the backend is ready.
- Configure GitHub Actions workflow with three sequential jobs.

## 5. Flaky or Unexpected Test Failure

Unexpected failure:

Playwright UI tests initially failed because Chrome was not installed on the local machine.

Cause:

The Playwright configuration was set to use Google Chrome, but the browser was not available at the expected path.

Solution:

Configured Playwright to use the installed Microsoft Edge browser locally, while GitHub Actions uses Chromium in the CI environment.
