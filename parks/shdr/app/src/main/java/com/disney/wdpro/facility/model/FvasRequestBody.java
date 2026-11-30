package com.disney.wdpro.facility.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FvasRequestBody implements Serializable {
    private CompareVersion coupon;
    private CompareVersion facility;
    private CompareVersion ticket;
    private String version;

    public CompareVersion getCoupon() {
        return this.coupon;
    }

    public CompareVersion getFacility() {
        return this.facility;
    }

    public CompareVersion getTicket() {
        return this.ticket;
    }

    public String getVersion() {
        return this.version;
    }

    public void setCoupon(CompareVersion compareVersion) {
        this.coupon = compareVersion;
    }

    public void setFacility(CompareVersion compareVersion) {
        this.facility = compareVersion;
    }

    public void setTicket(CompareVersion compareVersion) {
        this.ticket = compareVersion;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
