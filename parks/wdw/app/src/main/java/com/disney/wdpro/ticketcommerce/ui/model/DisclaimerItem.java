package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes28.dex */
public class DisclaimerItem implements g {
    private static int viewType = 805;
    private String disclaimerText;

    public DisclaimerItem(String str) {
        this.disclaimerText = str;
    }

    public String getDisclaimerText() {
        return this.disclaimerText;
    }

    public int getViewType() {
        return viewType;
    }

    public void setDisclaimerText(String str) {
        this.disclaimerText = str;
    }
}
