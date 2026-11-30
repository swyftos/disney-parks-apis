package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CouponTagName implements Serializable {
    private CouponLabelDetail tagLabel;

    public CouponLabelDetail getTagLabel() {
        return this.tagLabel;
    }

    public String toString() {
        return this.tagLabel.toString();
    }
}
