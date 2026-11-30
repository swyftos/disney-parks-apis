package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.google.common.base.s;
import com.google.common.collect.t1;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: classes20.dex */
public enum DiscountGroupType {
    STD_GST("STD_GST", "Standard Guest"),
    FL_RESIDENT("FL_RESIDENT", "Florida Resident");

    private static final String JSON_KEY = "discountGroups";
    private static final Map<String, DiscountGroupType> LOOKUP = t1.t();
    private final String id;
    private final String name;

    static {
        for (DiscountGroupType discountGroupType : EnumSet.allOf(DiscountGroupType.class)) {
            s.z(LOOKUP.put(discountGroupType.getDiscountGroupId(), discountGroupType) == null, "id needs to be unique");
        }
    }

    DiscountGroupType(String str, String str2) {
        this.id = str;
        this.name = str2;
    }

    public static DiscountGroupType findById(String str) {
        return LOOKUP.get(str);
    }

    public static String getJsonKey() {
        return JSON_KEY;
    }

    public String getDiscountGroupId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }
}
