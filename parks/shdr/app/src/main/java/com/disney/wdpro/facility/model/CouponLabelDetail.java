package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CouponLabelDetail implements Serializable {
    private String html;
    private String text;

    public String getHtml() {
        return this.html;
    }

    public String getText() {
        return this.text;
    }

    public String toString() {
        return this.text + this.html;
    }
}
