package com.disney.wdpro.opp.dine.data.services.order.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class OppOrderEntitlementCost implements Serializable, EntitlementCost {
    private static final long serialVersionUID = 1;
    private final String couponCode;
    private final int entitlementCost;
    private final int year;

    public OppOrderEntitlementCost(String str, int i, int i2) {
        this.couponCode = str;
        this.year = i;
        this.entitlementCost = i2;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.model.EntitlementCost
    public String getCouponCode() {
        return this.couponCode;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.model.EntitlementCost
    public int getEntitlementCost() {
        return this.entitlementCost;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.model.EntitlementCost
    public int getYear() {
        return this.year;
    }
}
