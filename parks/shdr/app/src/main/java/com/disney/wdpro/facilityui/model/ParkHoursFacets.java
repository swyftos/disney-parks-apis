package com.disney.wdpro.facilityui.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface ParkHoursFacets {

    public enum ParkHoursFacetsTypes {
        FIREWORKS_NIGHTTIME_SPECTACULAR,
        PARADES,
        SHOWS_STAGE_SHOWS
    }

    String getFacetId();

    ParkHoursFacetsTypes getType();
}
