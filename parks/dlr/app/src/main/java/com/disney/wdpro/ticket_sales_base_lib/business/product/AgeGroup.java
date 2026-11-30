package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum AgeGroup {
    CHILD(SpecialEventCommerceConstants.CHILD, 3, 9),
    ADULT(SpecialEventCommerceConstants.ADULT, 10, Integer.MAX_VALUE),
    SENIOR("senior", 65, Integer.MAX_VALUE),
    ALL_AGES(SpecialEventCommerceConstants.ALL_AGES, 3, Integer.MAX_VALUE);

    private static final String JSON_KEY = "ageGroup";
    private static final Map<String, AgeGroup> LOOKUP = q1.t();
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
