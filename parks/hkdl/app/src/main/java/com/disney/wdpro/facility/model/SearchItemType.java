package com.disney.wdpro.facility.model;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum SearchItemType {
    ATTRACTION("ATTRACTION"),
    BLOG("BLOG"),
    CAMPAIGN("CAMPAIGN"),
    CHARACTER_EXPERIENCE("CHARACTEREXPERIENCE"),
    DEEPLINK_CONTAINER("DLC"),
    ENCHANTING_EXTRA("ENCHANTINGEXTRA"),
    ENTERTAINMENT("ENTERTAINMENT"),
    EVENTS_TOURS("EVENTSTOURS"),
    FAQ("FAQ"),
    GUEST_SERVICES("GUESTSERVICES"),
    PLAN_DISNEY("PLANDISNEY"),
    RESORT("RESORT"),
    RESTAURANT("RESTAURANT"),
    STORE("STORE"),
    TICKETS("TICKETS");

    private String type;

    SearchItemType(String str) {
        this.type = str;
    }

    public static SearchItemType findByType(String str) {
        for (SearchItemType searchItemType : values()) {
            if (searchItemType.type.equalsIgnoreCase(str)) {
                return searchItemType;
            }
        }
        return null;
    }
}
