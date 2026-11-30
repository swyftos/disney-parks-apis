package ew;

import au.a0;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum f implements a0 {
    DISNEY_HOLLYWOOD_HOTEL(j0.disney_hollywood_hotel, "hotelDisneysHollywoodHotel;entityType=resort;destination=hkdl"),
    DISNEYLAND_HOTEL(j0.hong_kong_disneyland_hotel, "hotelHongKongDisneylandHotel;entityType=resort;destination=hkdl"),
    DISNEY_EXPLORERS_LODGE(j0.disney_explorers_lodge, "hotelDisneyExplorersLodge;entityType=resort;destination=hkdl");

    private final String facilityId;
    private final int nameResourceId;

    f(int i, String str) {
        this.nameResourceId = i;
        this.facilityId = str;
    }

    @Override // au.a0
    public String getFacilityId() {
        return this.facilityId;
    }

    @Override // au.a0
    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
