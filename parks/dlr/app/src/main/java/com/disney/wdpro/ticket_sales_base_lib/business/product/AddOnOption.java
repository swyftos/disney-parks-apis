package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum AddOnOption {
    PARK_HOPPER("park-hopper", "Park Hopper"),
    PARK_HOPPER_PLUS("park-hopper-plus", "Park Hopper Plus"),
    MAX_PASS("maxpass", "Max Pass"),
    WATER_PARKS_FUN_MORE("water-parks-fun-more", "Water Parks Fun More");

    private static final String JSON_KEY = "addOns";
    private static final Map<String, AddOnOption> LOOKUP = q1.t();
    private final String id;
    private final String name;

    static {
        for (AddOnOption addOnOption : EnumSet.allOf(AddOnOption.class)) {
            s.z(LOOKUP.put(addOnOption.getId(), addOnOption) == null, "id needs to be unique");
        }
    }

    AddOnOption(String str, String str2) {
        this.id = str;
        this.name = str2;
    }

    public static AddOnOption findById(String str) {
        return LOOKUP.get(str);
    }

    public static String getJsonKey() {
        return JSON_KEY;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }
}
