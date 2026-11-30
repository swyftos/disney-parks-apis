package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class PlaceOrderRequestEntitlementCost implements Serializable {
    private static final long serialVersionUID = 1;
    private final String couponCode;
    private final int entitlementCount;
    private final int year;

    public PlaceOrderRequestEntitlementCost(String str, int i, int i2) {
        this.couponCode = str;
        this.year = i;
        this.entitlementCount = i2;
    }

    public String getCouponCode() {
        return this.couponCode;
    }

    public int getEntitlementCount() {
        return this.entitlementCount;
    }

    public int getYear() {
        return this.year;
    }
}
