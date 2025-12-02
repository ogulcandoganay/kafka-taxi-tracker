package com.ogulcan.tech.taxi_tracker.producer;


import com.ogulcan.tech.taxi_tracker.model.TaxiLocation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@EnableScheduling // zamanlayiciyi her saniye calismasi icin aktif eder.
public class GpsSimulator {

    private final KafkaTemplate<String, TaxiLocation> kafkaTemplate;

    @Value("${taxi.kafka.topic}")
    private String topicName;

    // hafizadaki sanal taksiler
    private final List<TaxiLocation> taxis = new ArrayList<>();

    public GpsSimulator(KafkaTemplate<String, TaxiLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        initTaxis();
    }

    private void initTaxis() {
        taxis.add(new TaxiLocation("34TAKSI01", 41.0082, 28.9784, System.currentTimeMillis())); // Sultanahmet
        taxis.add(new TaxiLocation("34TAKSI02", 41.0422, 29.0067, System.currentTimeMillis())); // Beşiktaş
        taxis.add(new TaxiLocation("34TAKSI03", 40.9829, 29.0234, System.currentTimeMillis())); // Kadıköy
        taxis.add(new TaxiLocation("34TAKSI04", 41.0256, 28.9741, System.currentTimeMillis())); // Galata
        taxis.add(new TaxiLocation("34TAKSI05", 41.1176, 29.0250, System.currentTimeMillis())); // Maslak
    }

    // her saniyede bir calisir (1000ms)
    @Scheduled(fixedRate = 1000)
    public void simulateTaxiMovement() {

        for (TaxiLocation taxi : taxis) {
            //taksinin konumunu guncelle
            moveTaxi(taxi);
            taxi.setTimestamp(System.currentTimeMillis());

            // KAFKA'YA GONDERME
            // key olarak plateNumber verilecek, boylece her taksinin verisi
            // her zaman aynı partition'a gonderilir.bu da siralama garantisi saglar.

            kafkaTemplate.send(topicName, taxi.getPlateNumber(),taxi);
            System.out.println("GONDERILDI -> PLAKA : " + taxi.getPlateNumber() +
                    " | Lat: " + taxi.getLatitude() +
                    " | Lon: " + taxi.getLongitude());

        }
    }

    private void moveTaxi(TaxiLocation taxi) {
        // enlemde ve boylamda cok ufak sayilar ekleyerek, hareket simulasyonu
        double latChange = (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.001;
        double lonChange = (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.001;

        taxi.setLatitude(taxi.getLatitude() + latChange);
        taxi.setLongitude(taxi.getLongitude() + lonChange);
    }


}
