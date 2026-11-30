package com.disney.wdpro.facility.model;

import com.disney.id.android.OneIDSCALPController;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class CacheTTLSection {

    @JsonProperty(OneIDSCALPController.USE_VERSION_DEFAULT)
    private int defaultTime;
    private int parkReservations;

    public int getDefaultTime() {
        return this.defaultTime;
    }

    public int getParkReservations() {
        return this.parkReservations;
    }
}
