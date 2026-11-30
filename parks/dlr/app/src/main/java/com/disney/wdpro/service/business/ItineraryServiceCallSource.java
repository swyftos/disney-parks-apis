package com.disney.wdpro.service.business;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum ItineraryServiceCallSource {
    DASHBOARD("DASHBOARD"),
    DINING("DINING"),
    FASTPASS("FASTPASS"),
    FINDER("FINDER"),
    MY_PLANS("MY_PLANS"),
    RESORT(SpecialEventCommerceConstants.RESORT),
    UNIFIED_CHECKOUT("UNIFIED_CHECKOUT"),
    TEST("TEST"),
    RECOMMENDER("RECOMMENDER"),
    VIRTUAL_QUEUE("VIRTUAL_QUEUE"),
    UNKNOWN("UNKNOWN"),
    FLUTTER_DASHBOARD("FLUTTER_DASHBOARD"),
    FLUTTER_DINING("FLUTTER_DINING"),
    FLUTTER_FASTPASS("FLUTTER_FASTPASS"),
    FLUTTER_FINDER("FLUTTER_FINDER"),
    FLUTTER_MY_PLANS("FLUTTER_MY_PLANS"),
    FLUTTER_RESORT("FLUTTER_RESORT"),
    FLUTTER_UNIFIED_CHECKOUT("FLUTTER_UNIFIED_CHECKOUT"),
    FLUTTER_RECOMMENDER("FLUTTER_RECOMMENDER"),
    FLUTTER_VIRTUAL_QUEUE("FLUTTER_VIRTUAL_QUEUE");

    private final String servicesCallSource;

    ItineraryServiceCallSource(String str) {
        this.servicesCallSource = str;
    }

    public static ItineraryServiceCallSource findStatus(String str) {
        return y.b(str) ? UNKNOWN : valueOf(str.toUpperCase());
    }

    public String getName() {
        return this.servicesCallSource;
    }
}
