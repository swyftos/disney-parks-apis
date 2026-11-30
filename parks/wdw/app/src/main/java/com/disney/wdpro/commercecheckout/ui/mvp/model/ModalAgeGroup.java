package com.disney.wdpro.commercecheckout.ui.mvp.model;

/* JADX INFO: loaded from: classes35.dex */
public enum ModalAgeGroup {
    ADULT("adult", 10),
    CHILD("child", 3),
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
