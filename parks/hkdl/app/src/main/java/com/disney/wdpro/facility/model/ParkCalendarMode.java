package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum ParkCalendarMode implements Serializable {
    SIMPLE_DAY("day-simple"),
    ALL_DAY("day-all"),
    FIVE_DAYS("5-days"),
    MONTH("month");

    private String value;

    ParkCalendarMode(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
