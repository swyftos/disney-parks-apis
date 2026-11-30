package com.disney.wdpro.opp.dine.common;

/* JADX INFO: loaded from: classes16.dex */
public class OppErrorBannerData {
    private final String message;
    private final String title;

    public OppErrorBannerData() {
        this.title = OppStringUtils.EMPTY_STRING;
        this.message = OppStringUtils.EMPTY_STRING;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTitle() {
        return this.title;
    }

    public OppErrorBannerData(String str, String str2) {
        this.title = str;
        this.message = str2;
    }
}
