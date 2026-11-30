package com.disney.wdpro.service.business;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum GuestRole {
    PARTICIPANT_GUEST_ROLE("PARTICIPANT"),
    OWNER_GUEST_ROLE("OWNER");

    private String role;

    GuestRole(String str) {
        this.role = str;
    }

    public String getGuestRole() {
        return this.role;
    }
}
