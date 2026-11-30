package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class DinePlanItem implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean combinationFull;
    private String combinationId;
    private String couponCode;
    private String diningPlanId;
    private int entitlementCost;
    private List<DinePlanProduct> items;
    private int year;

    public String getCombinationId() {
        return this.combinationId;
    }

    public String getCouponCode() {
        return this.couponCode;
    }

    public String getDinePlanId() {
        return this.diningPlanId;
    }

    public int getEntitlementCost() {
        return this.entitlementCost;
    }

    public List<DinePlanProduct> getItems() {
        return this.items;
    }

    public int getYear() {
        return this.year;
    }

    public boolean isCombinationFull() {
        return this.combinationFull;
    }
}
