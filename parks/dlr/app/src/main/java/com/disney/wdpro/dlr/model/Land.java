package com.disney.wdpro.dlr.model;

import com.disney.wdpro.dlr.t;
import ro.a0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum Land implements a0 {
    STAR_WARS(t.star_wars_land, "19025523;entityType=land");

    private String facilityId;
    private int nameResourceId;

    Land(int i, String str) {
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
