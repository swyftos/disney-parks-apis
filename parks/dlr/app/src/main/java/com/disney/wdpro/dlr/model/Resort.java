package com.disney.wdpro.dlr.model;

import com.disney.wdpro.dlr.t;
import ro.a0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum Resort implements a0 {
    PARADISE_PIER_HOTEL(t.pier_hotel, "334394;entityType=resort"),
    GRAND_CALIFORNIAN_HOTEL(t.grand_california_hotel, "334222;entityType=resort"),
    DISNEYLAND_HOTEL(t.disneyland_hotel, "334223;entityType=resort");

    private String facilityId;
    private int nameResourceId;

    Resort(int i, String str) {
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
