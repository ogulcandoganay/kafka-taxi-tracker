package com.ogulcan.tech.taxi_tracker.consumer;

import com.ogulcan.tech.taxi_tracker.model.TaxiLocation;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class TaxiDashboardService {

    private final SimpMessagingTemplate messagingTemplate;

    public TaxiDashboardService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // KAFKA'YI DİNLE
    @KafkaListener(topics = "${taxi.kafka.topic}", groupId = "dashboard-group")
    public void consumeTaxiLocation(TaxiLocation location) {

        // Gelen veriyi konsola bas (Debug için)
        System.out.println("CONSUMER ALDI -> " + location.getPlateNumber());

        // WEBSOCKET İLE FRONTEND'E PUSH ET
        // "/topic/locations" kanalına abone olan herkese bu veriyi fırlat
        messagingTemplate.convertAndSend("/topic/locations", location);
    }
}