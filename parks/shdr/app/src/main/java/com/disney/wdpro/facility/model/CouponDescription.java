package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CouponDescription implements Serializable {
    private CouponProductLabel marketingTitle;
    private CouponProductLabel productLabel;
    private CouponProductLabel productMainPicture;

    public CouponProductLabel getMarketingTitle() {
        return this.marketingTitle;
    }

    public CouponProductLabel getProductLabel() {
        return this.productLabel;
    }

    public CouponProductLabel getProductMainPicture() {
        return this.productMainPicture;
    }

    public String toString() {
        return this.productLabel.toString() + this.productMainPicture.toString() + this.marketingTitle.toString();
    }
}
