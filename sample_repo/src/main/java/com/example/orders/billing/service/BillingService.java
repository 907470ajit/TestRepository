package com.example.orders.billing.service;

import com.example.orders.billing.client.PaymentGatewayClient;
import com.example.orders.common.PaymentFailedException;
import com.example.orders.delivery.service.DeliveryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BillingService {

    private static final Logger log = LoggerFactory.getLogger(BillingService.class);

    private final PaymentGatewayClient paymentGatewayClient;
    private final DeliveryService deliveryService;

    public BillingService(PaymentGatewayClient paymentGatewayClient,
                          DeliveryService deliveryService) {
        this.paymentGatewayClient = paymentGatewayClient;
        this.deliveryService = deliveryService;
    }

    /**
     * Charges via payment-gateway (AC8) and hands off to delivery (AC1/AC2).
     * Failures are surfaced rather than swallowed.
     */
    public void initiateCheckout(String cartId) {
        try {
            String chargeRef = paymentGatewayClient.charge(cartId);
            log.info("Payment charged for order={} chargeRef={}", cartId, chargeRef);
        } catch (Exception ex) {
            log.error("Payment gateway rejected charge for order={}", cartId, ex);
            throw new PaymentFailedException(cartId, ex);
        }
        deliveryService.scheduleDelivery(cartId);
    }
}
