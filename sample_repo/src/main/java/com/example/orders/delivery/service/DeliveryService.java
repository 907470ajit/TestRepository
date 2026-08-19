package com.example.orders.delivery.service;

import com.example.orders.common.DeliverySchedulingException;
import com.example.orders.delivery.client.CourierServiceClient;
import com.example.orders.delivery.messaging.DeliveryEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {

    private static final Logger log = LoggerFactory.getLogger(DeliveryService.class);

    private final CourierServiceClient courierServiceClient;
    private final DeliveryEventPublisher eventPublisher;

    public DeliveryService(CourierServiceClient courierServiceClient,
                           DeliveryEventPublisher eventPublisher) {
        this.courierServiceClient = courierServiceClient;
        this.eventPublisher = eventPublisher;
    }

    /**
     * Schedules delivery via courier-service (AC7) and publishes Kafka event (AC5).
     * Failures from either are surfaced as DeliverySchedulingException.
     */
    public void scheduleDelivery(String orderId) {
        try {
            String courierRef = courierServiceClient.scheduleDelivery(orderId);
            log.info("Courier scheduled for order={} ref={}", orderId, courierRef);
        } catch (Exception ex) {
            log.error("Courier service failed for order={}", orderId, ex);
            throw new DeliverySchedulingException(orderId, ex);
        }
        try {
            eventPublisher.publish(orderId);
            log.info("DeliveryScheduled event published for order={}", orderId);
        } catch (Exception ex) {
            log.error("Failed to publish delivery event for order={}", orderId, ex);
            throw new DeliverySchedulingException(orderId, ex);
        }
    }
}
