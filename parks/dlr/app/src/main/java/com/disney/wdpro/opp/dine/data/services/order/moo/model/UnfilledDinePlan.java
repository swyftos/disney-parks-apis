package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class UnfilledDinePlan implements Serializable {
    private static final long serialVersionUID = 1;
    private String foodCategory;
    private int quantity;

    public String getFoodCategory() {
        return this.foodCategory;
    }

    public int getQuantity() {
        return this.quantity;
    }
}
