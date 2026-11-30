package com.disney.wdpro.bookingservices.product;

import com.disney.wdpro.dine.util.DineConstants;
import com.google.common.base.s;
import com.google.common.collect.t1;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public enum AgeGroup {
    CHILD(DineConstants.KEY_TYPE_PERSON_CHILD, 3, 9),
    ADULT(DineConstants.KEY_TYPE_PERSON_ADULT, 10, 64),
    SENIOR("senior", 65, Integer.MAX_VALUE),
    ALL_AGES("allAges", 3, Integer.MAX_VALUE);

    private static final String JSON_KEY = "ageGroup";
    private static final Map<String, AgeGroup> LOOKUP = t1.t();
    private final String category;
    private final Integer maxAge;
    private final Integer minAge;

    static {
        for (AgeGroup ageGroup : EnumSet.allOf(AgeGroup.class)) {
            s.z(LOOKUP.put(ageGroup.getCategory(), ageGroup) == null, "ageGroup category needs to be unique");
        }
    }

    AgeGroup(String str, int i, int i2) {
        this.category = str;
        this.minAge = Integer.valueOf(i);
        this.maxAge = Integer.valueOf(i2);
    }

    public static AgeGroup findByCategory(String str) {
        return LOOKUP.get(str);
    }

    public static String getJsonKey() {
        return JSON_KEY;
    }

    public String getCategory() {
        return this.category;
    }

    public Integer getMaxAge() {
        return this.maxAge;
    }

    public Integer getMinAge() {
        return this.minAge;
    }
}
