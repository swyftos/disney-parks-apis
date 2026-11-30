package com.disney.wdpro.ticket_sales_base_lib.business.checkout;

import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum VisitDayName {
    GOOD_TO_GO("goodToGo"),
    BLOCKED_OUT("blockedOut");

    private static final Map<String, VisitDayName> LOOKUP = q1.t();
    private final String id;

    static {
        for (VisitDayName visitDayName : EnumSet.allOf(VisitDayName.class)) {
            s.z(LOOKUP.put(visitDayName.getId(), visitDayName) == null, "id needs to be unique");
        }
    }

    VisitDayName(String str) {
        this.id = str;
    }

    public static VisitDayName findById(String str) {
        return LOOKUP.get(str);
    }

    public String getId() {
        return this.id;
    }
}
