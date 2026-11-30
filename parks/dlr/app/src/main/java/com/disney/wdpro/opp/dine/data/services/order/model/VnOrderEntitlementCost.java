package com.disney.wdpro.opp.dine.data.services.order.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class VnOrderEntitlementCost implements Serializable, EntitlementCost {
    private static final long serialVersionUID = 1;
    private String coupon_code;
    private int entitlement_cost;
    private int year;

    @Override // com.disney.wdpro.opp.dine.data.services.order.model.EntitlementCost
    public String getCouponCode() {
        return this.coupon_code;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.model.EntitlementCost
    public int getEntitlementCost() {
        return this.entitlement_cost;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.order.model.EntitlementCost
    public int getYear() {
        return this.year;
    }
}
