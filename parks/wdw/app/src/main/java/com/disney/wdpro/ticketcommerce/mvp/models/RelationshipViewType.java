package com.disney.wdpro.ticketcommerce.mvp.models;

/* JADX INFO: loaded from: classes28.dex */
public enum RelationshipViewType {
    UPGRADE("upgrade"),
    ADD_ON("addon"),
    UNDEFINED_VIEW_TYPE("UNDEFINED_VIEW_TYPE");

    private String text;

    RelationshipViewType(String str) {
        this.text = str;
    }

    public static RelationshipViewType fromString(String str) {
        if (str != null) {
            for (RelationshipViewType relationshipViewType : values()) {
                if (str.equalsIgnoreCase(relationshipViewType.text)) {
                    return relationshipViewType;
                }
            }
        }
        return UNDEFINED_VIEW_TYPE;
    }

    public String getText() {
        return this.text;
    }
}
