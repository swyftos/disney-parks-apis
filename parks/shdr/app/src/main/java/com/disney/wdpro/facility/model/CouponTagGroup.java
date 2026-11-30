package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CouponTagGroup implements Serializable {
    private String color;
    private int displayOrder;
    private String id;
    private CouponTagName names;

    public String getColor() {
        return this.color;
    }

    public int getDisplayOrder() {
        return this.displayOrder;
    }

    public String getId() {
        return this.id;
    }

    public CouponTagName getNames() {
        return this.names;
    }

    public String toString() {
        return this.id + this.names.toString() + this.displayOrder + this.color;
    }
}
