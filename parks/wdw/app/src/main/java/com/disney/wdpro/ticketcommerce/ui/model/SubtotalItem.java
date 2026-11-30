package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes28.dex */
public class SubtotalItem implements g {
    private String contentDescription;
    private String disclaimerPolicies;
    private String formattedSubtotal;
    private boolean isVisible;

    public SubtotalItem(String str, String str2) {
        this.formattedSubtotal = str;
        this.disclaimerPolicies = str2;
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public String getDisclaimerPolicies() {
        return this.disclaimerPolicies;
    }

    public String getFormattedSubtotal() {
        return this.formattedSubtotal;
    }

    public int getViewType() {
        return 6;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }

    public void setDisclaimerPolicies(String str) {
        this.disclaimerPolicies = str;
    }

    public void setFormattedSubtotal(String str) {
        this.formattedSubtotal = str;
    }

    public void setVisible(boolean z) {
        this.isVisible = z;
    }
}
