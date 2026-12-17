
import { test, expect } from '@playwright/test';

test.describe('Orders UI Tests', () => {

    test('User can place a valid order successfully', async ({ page }) => {

        await page.goto('/');

        await page.getByLabel('Customer ID').fill('STUDENT_ID');

        await page.getByLabel('Quantity').fill('2');

        await page.getByLabel('Unit price').fill('30');

        await page.getByRole('button', { name: 'Place order' }).click();

        await expect(
            page.getByText(/PAID/)
        ).toBeVisible();

    });

    test('User sees an error when entering zero quantity', async ({ page }) => {

        await page.goto('/');

        await page.getByLabel('Customer ID').fill('C-2');

        await page.getByLabel('Quantity').fill('0');

        await page.getByLabel('Unit price').fill('30');

        await page.getByRole('button', { name: 'Place order' }).click();

        await expect(
            page.getByText('Request rejected: Quantity must be positive')
        ).toBeVisible();

    });

});
