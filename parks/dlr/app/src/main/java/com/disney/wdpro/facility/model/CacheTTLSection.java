package com.disney.wdpro.facility.model;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class CacheTTLSection {

    @JsonProperty(AccessManager.DEFAULT_STATE)
    private int defaultTime;
    private int parkReservations;

    public int getDefaultTime() {
        return this.defaultTime;
    }

    public int getParkReservations() {
        return this.parkReservations;
    }
}
