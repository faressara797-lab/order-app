
import { defineConfig } from '@playwright/test';

export default defineConfig({
  testDir: './tests',
  timeout: 30_000,
  retries: 1,
  reporter: [
    ['list'],
    ['html', { outputFolder: 'playwright-report', open: 'never' }]
  ],
  use: {
    baseURL: 'http://localhost:8080',
    channel: process.env.CI ? undefined : 'msedge',
    trace: 'on-first-retry',
    screenshot: 'only-on-failure'
  }
});
