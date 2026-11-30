package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;

/* JADX INFO: loaded from: classes28.dex */
public enum AgeGroup {
    ADULT(TicketsAndPassesConstants.ADULT, 10),
    CHILD(TicketsAndPassesConstants.CHILD, 3),
    ALL_AGES("allAges", 3),
    UNDEFINED_AGE_GROUP("UNDEFINED_AGE_GROUP", -1);

    private int startAge;
    private String text;

    AgeGroup(String str, int i) {
        this.text = str;
        this.startAge = i;
    }

    public static AgeGroup fromString(String str) {
        if (str != null) {
            for (AgeGroup ageGroup : values()) {
                if (str.toLowerCase().contains(ageGroup.text.toLowerCase())) {
                    return ageGroup;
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
