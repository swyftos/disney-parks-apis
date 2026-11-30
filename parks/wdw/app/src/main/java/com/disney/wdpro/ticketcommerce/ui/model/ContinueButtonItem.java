package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: classes28.dex */
public class ContinueButtonItem implements g {
    private boolean isEnabled;
    private String text;

    public ContinueButtonItem(String str, boolean z) {
        this.text = str;
        this.isEnabled = z;
    }

    public String getText() {
        return this.text;
    }

    public int getViewType() {
        return 7;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public void setText(String str) {
        this.text = str;
    }
}
