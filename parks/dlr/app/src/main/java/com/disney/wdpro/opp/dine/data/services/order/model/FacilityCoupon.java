package com.disney.wdpro.opp.dine.data.services.order.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class FacilityCoupon implements Serializable {
    private static final long serialVersionUID = 1;
    private String couponCode;
    private int entitlementCost;
    private String id;
    private int year;

    public String getCouponCode() {
        return this.couponCode;
    }

    public int getEntitlementCost() {
        return this.entitlementCost;
    }

    public String getId() {
        return this.id;
    }

    public int getYear() {
        return this.year;
    }
}
