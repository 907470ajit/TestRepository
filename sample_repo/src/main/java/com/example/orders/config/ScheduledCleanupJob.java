package com.example.orders.config;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduledCleanupJob {

    @Scheduled(cron = "0 0 2 * * *")
    public void cleanupStaleOrders() {
        // nightly cleanup
    }
}
