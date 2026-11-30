package com.disney.wdpro.commercecheckout.ui.mvp.model;

import com.disney.wdpro.dine.util.DineConstants;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public enum ModalAgeGroup {
    ADULT(DineConstants.KEY_TYPE_PERSON_ADULT, 10),
    CHILD(DineConstants.KEY_TYPE_PERSON_CHILD, 3),
    ALL_AGES("allAges", 3),
    UNDEFINED_AGE_GROUP("UNDEFINED_AGE_GROUP", -1);

    private int startAge;
    private String text;

    ModalAgeGroup(String str, int i) {
        this.text = str;
        this.startAge = i;
    }

    public static ModalAgeGroup fromString(String str) {
        if (str != null) {
            for (ModalAgeGroup modalAgeGroup : values()) {
                if (modalAgeGroup.text.equalsIgnoreCase(str)) {
                    return modalAgeGroup;
                }
            }
        }
        return UNDEFINED_AGE_GROUP;
    }

    public String getName() {
        return this.text;
    }

    public int getStartAge() {
        return this.startAge;
    }
}
