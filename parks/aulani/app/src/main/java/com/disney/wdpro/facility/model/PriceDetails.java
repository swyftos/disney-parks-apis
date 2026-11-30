package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PriceDetails implements Serializable {
    private String currency;
    private String type;
    private float withoutTax;

    public float getWithoutTax() {
        return this.withoutTax;
    }

    public String getType() {
        return this.type;
    }

    public String getCurrency() {
        return this.currency;
    }
}
