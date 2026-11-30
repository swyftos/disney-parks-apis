package com.disney.wdpro.configuration;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface FacilityServicesConfiguration {

    public enum CoordinateSystemType {
        WGS,
        GCJ,
        BD
    }

    CoordinateSystemType getCoordinateSystemType();
}
