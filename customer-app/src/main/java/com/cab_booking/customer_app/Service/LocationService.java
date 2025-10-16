package com.cab_booking.customer_app.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class LocationService {

    @KafkaListener(topics = "cab-location", groupId = "customer-group")
    public void listenCabLocation(String location) {
        System.out.println("Received cab location update: " + location);
        // Process the cab location update (e.g., update database, notify users, etc.)
    }
}
