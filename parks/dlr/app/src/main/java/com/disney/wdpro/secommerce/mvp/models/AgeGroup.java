package com.disney.wdpro.secommerce.mvp.models;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum AgeGroup {
    ADULT(SpecialEventCommerceConstants.ADULT),
    CHILD(SpecialEventCommerceConstants.CHILD),
    ALL_AGES(SpecialEventCommerceConstants.ALL_AGES),
    UNDEFINED_AGE_GROUP("UNDEFINED_AGE_GROUP");

    private String text;

    AgeGroup(String str) {
        this.text = str;
    }

    public static AgeGroup fromString(String str) {
        if (str != null) {
            for (AgeGroup ageGroup : values()) {
                if (ageGroup.text.equalsIgnoreCase(str)) {
                    return ageGroup;
                }
            }
        }
        return UNDEFINED_AGE_GROUP;
    }

    public String getName() {
        return this.text;
    }
}
