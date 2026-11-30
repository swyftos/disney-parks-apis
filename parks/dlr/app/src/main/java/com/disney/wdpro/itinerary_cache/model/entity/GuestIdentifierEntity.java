package com.disney.wdpro.itinerary_cache.model.entity;

import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class GuestIdentifierEntity {
    private final SecurityStringWrapper guestId;
    private final String type;
    private final String value;

    public GuestIdentifierEntity(SecurityStringWrapper securityStringWrapper, String str, String str2) {
        this.guestId = securityStringWrapper;
        this.value = str;
        this.type = str2;
    }

    public SecurityStringWrapper getGuestId() {
        return this.guestId;
    }

    public String getType() {
        return this.type;
    }

    public String getValue() {
        return this.value;
    }
}
