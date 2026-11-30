package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class FacilityPrice implements Serializable {
    private static final long serialVersionUID = 1;
    private String maxAmount;
    private String minAmount;
    private String priceDisclaimer;
    private String priceValue;
    private String type;

    private FacilityPrice() {
    }

    public String getMaxAmount() {
        return this.maxAmount;
    }

    public String getMinAmount() {
        return this.minAmount;
    }

    public String getPriceDisclaimer() {
        return this.priceDisclaimer;
    }

    public String getPriceValue() {
        return this.priceValue;
    }

    public String getType() {
        return this.type;
    }

    public FacilityPrice(String str, String str2, String str3, String str4, String str5) {
        this.minAmount = str;
        this.maxAmount = str2;
        this.priceDisclaimer = str3;
        this.priceValue = str4;
        this.type = str5;
    }
}
