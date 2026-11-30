package com.disney.wdpro.service.business;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public enum GuestLocatorGroupsType {
    GUEST_PASSES("GUEST_PASSES"),
    MY_FAMILY("MY_FAMILY"),
    TRIPS_PARTY("TRIPS_PARTY");

    private String itemType;

    GuestLocatorGroupsType(String str) {
        this.itemType = str;
    }

    public String getItemType() {
        return this.itemType;
    }
}
