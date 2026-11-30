package com.disney.wdpro.ticketcommerce.mvp.models;

/* JADX INFO: loaded from: classes28.dex */
public enum RelationshipBookingType {
    UPGRADE("upgrade"),
    ADDON("addon"),
    CROSS_SELL("cross_sell"),
    UNDEFINED_ITEM_TYPE("UNDEFINED_ITEM_TYPE");

    private String text;

    RelationshipBookingType(String str) {
        this.text = str;
    }

    public static RelationshipBookingType fromString(String str) {
        if (str != null) {
            for (RelationshipBookingType relationshipBookingType : values()) {
                if (str.equalsIgnoreCase(relationshipBookingType.text)) {
                    return relationshipBookingType;
                }
            }
        }
        return UNDEFINED_ITEM_TYPE;
    }

    public String getText() {
        return this.text;
    }
}
