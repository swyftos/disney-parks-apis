package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes3.dex */
public class CacheTTLSection {

    @JsonProperty("default")
    private int defaultTime;
    private int parkReservations;

    public int getDefaultTime() {
        return this.defaultTime;
    }

    public int getParkReservations() {
        return this.parkReservations;
    }
}
