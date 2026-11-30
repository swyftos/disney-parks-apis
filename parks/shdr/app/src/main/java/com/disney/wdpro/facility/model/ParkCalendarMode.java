package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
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
