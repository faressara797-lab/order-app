
# Order App - Testing Report

## 1. Defects Found

The first defect found was:

[Write the first defect discovered during testing.]

Test that exposed the defect:

[Write the test name.]

Fix applied:

[Explain how the defect was fixed.]

## 2. Test Execution Speed

| Test Level | Execution Time |
|---|---|
| Unit Tests | [Write actual time] |
| API Tests | [Write actual time] |
| UI Tests | [Write actual time] |

The fastest tests were: [Write your answer].

The slowest tests were: [Write your answer].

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
- Configure GitHub Actions workflow.

## 5. Flaky or Unexpected Test Failure

Unexpected failure:

[Describe a real failure you encountered.]

Cause:

[Explain the actual reason.]

Solution:

[Explain how you fixed it.]
