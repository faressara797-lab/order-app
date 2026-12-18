
import { test, expect } from '@playwright/test';

test.describe('Orders API Tests', () => {

    test('Create a valid order successfully', async ({ request }) => {

        const response = await request.post('/api/orders', {
            data: {
                customerId: '202310443',
                quantity: 2,
                unitPrice: 30
            }
        });

        expect(response.status()).toBe(201);

        const order = await response.json();

        expect(order.id).toBeTruthy();
        expect(order.customerId).toBe('202310443');
        expect(order.status).toBe('PAID');
        expect(order.total).toBe(60);

    });

    test('Reject order with empty customer ID', async ({ request }) => {

        const response = await request.post('/api/orders', {
            data: {
                customerId: '',
                quantity: 2,
                unitPrice: 30
            }
        });

        expect(response.status()).toBe(400);

    });

    test('Reject order with zero quantity', async ({ request }) => {

        const response = await request.post('/api/orders', {
            data: {
                customerId: 'C-1',
                quantity: 0,
                unitPrice: 30
            }
        });

        expect(response.status()).toBe(400);

    });

    test('Return 404 when order does not exist', async ({ request }) => {

        const response = await request.get('/api/orders/non-existing-id');

        expect(response.status()).toBe(404);

    });

    test('Create an order and retrieve it successfully', async ({ request }) => {

        const createResponse = await request.post('/api/orders', {
            data: {
                customerId: '202310443',
                quantity: 2,
                unitPrice: 30
            }
        });

        expect(createResponse.status()).toBe(201);

        const createdOrder = await createResponse.json();

        const getResponse = await request.get(
            `/api/orders/${createdOrder.id}`
        );

        expect(getResponse.status()).toBe(200);

        const retrievedOrder = await getResponse.json();

        expect(retrievedOrder.id).toBe(createdOrder.id);
        expect(retrievedOrder.customerId).toBe('202310443');

    });

});
