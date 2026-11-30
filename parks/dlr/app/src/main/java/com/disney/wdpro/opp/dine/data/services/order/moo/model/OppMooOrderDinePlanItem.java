package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class OppMooOrderDinePlanItem implements Serializable {
    private static final long serialVersionUID = 1;
    private String couponCode;
    private String diningPlanId;
    private int entitlementCost;
    List<OppMooOrderDinePlanProduct> items;
    private int year;

    public String getCouponCode() {
        return this.couponCode;
    }

    public String getDinePlanId() {
        return this.diningPlanId;
    }

    public int getEntitlementCost() {
        return this.entitlementCost;
    }

    public List<OppMooOrderDinePlanProduct> getItems() {
        return this.items;
    }

    public int getYear() {
        return this.year;
    }
}
