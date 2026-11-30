package com.disney.wdpro.commercecheckout.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class TextItem implements g {
    private String text;
    private int viewType;

    public TextItem(String str, int i) {
        this.text = str;
        this.viewType = i;
    }

    public String getText() {
        return this.text;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return this.viewType;
    }

    public void setText(String str) {
        this.text = str;
    }
}
