package com.disney.wdpro.dlr.model;

import com.disney.wdpro.dlr.t;
import ro.a0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum EntertainmentVenue implements a0 {
    DOWNTOWN_DISNEY(t.downtown_disney, "336978;entityType=Entertainment-Venue");

    private String facilityId;
    private int nameResourceId;

    EntertainmentVenue(int i, String str) {
        this.nameResourceId = i;
        this.facilityId = str;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
