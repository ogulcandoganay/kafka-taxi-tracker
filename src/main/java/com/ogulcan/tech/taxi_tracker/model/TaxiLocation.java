package com.ogulcan.tech.taxi_tracker.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaxiLocation implements Serializable {

    private String plateNumber; // plaka numarasi
    private double latitude; // enlem
    private double longitude; // boylam
    private long timestamp; // verinin üretildigi zaman


}
