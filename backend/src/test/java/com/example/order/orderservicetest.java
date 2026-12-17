package com.example.order;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class orderservicetest {

    @Mock
    private PaymentGateway paymentGateway;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(paymentGateway);
    }

    @Test
    void checkout_validOrder_returnsPaidAndExpectedTotal() {
        when(paymentGateway.charge("C-1", 60.0)).thenReturn(true);

        Order order = orderService.checkout("C-1", 2, 30.0);

        assertNotNull(order.getId());
        assertEquals("PAID", order.getStatus());
        assertEquals(60.0, order.getTotal());
        verify(paymentGateway).charge("C-1", 60.0);
    }

    @Test
    void checkout_declinedPayment_returnsFailed() {
        when(paymentGateway.charge("C-1", 60.0)).thenReturn(false);

        Order order = orderService.checkout("C-1", 2, 30.0);

        assertEquals("FAILED", order.getStatus());
        assertEquals(60.0, order.getTotal());
        verify(paymentGateway).charge("C-1", 60.0);
    }

    @Test
    void checkout_missingCustomerId_throwsExceptionAndDoesNotCallGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("  ", 1, 20.0));

        verifyNoInteractions(paymentGateway);
    }

    @Test
    void checkout_zeroQuantity_throwsExceptionAndDoesNotCallGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("C-1", 0, 20.0));

        verifyNoInteractions(paymentGateway);
    }

    @Test
    void checkout_negativeQuantity_throwsExceptionAndDoesNotCallGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("C-1", -1, 20.0));

        verifyNoInteractions(paymentGateway);
    }

    @Test
    void checkout_zeroOrNegativeUnitPrice_throwsExceptionAndDoesNotCallGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("C-1", 2, 0.0));
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("C-1", 2, -10.0));

        verifyNoInteractions(paymentGateway);
    }

    @Test
    void checkout_subtotalExactly100_noDiscountApplied() {
        when(paymentGateway.charge("C-1", 100.0)).thenReturn(true);

        Order order = orderService.checkout("C-1", 2, 50.0);

        assertEquals("PAID", order.getStatus());
        assertEquals(100.0, order.getTotal());
        verify(paymentGateway).charge("C-1", 100.0);
    }

    @Test
    void checkout_subtotalAbove100_appliesTenPercentDiscount() {
        when(paymentGateway.charge("C-1", 108.0)).thenReturn(true);

        Order order = orderService.checkout("C-1", 4, 30.0); // subtotal = 120.0 -> 108.0

        assertEquals("PAID", order.getStatus());
        assertEquals(108.0, order.getTotal());
        verify(paymentGateway).charge("C-1", 108.0);
    }
}