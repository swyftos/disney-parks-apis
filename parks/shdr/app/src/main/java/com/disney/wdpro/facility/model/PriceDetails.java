package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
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
