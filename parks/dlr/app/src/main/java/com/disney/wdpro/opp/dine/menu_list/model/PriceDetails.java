package com.disney.wdpro.opp.dine.menu_list.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class PriceDetails implements Serializable {
    private String currency;
    private String type;
    private float withoutTax;

    public String getCurrency() {
        return this.currency;
    }

    public String getType() {
        return this.type;
    }

    public float getWithoutTax() {
        return this.withoutTax;
    }
}
