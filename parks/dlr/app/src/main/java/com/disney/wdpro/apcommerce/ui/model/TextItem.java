package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TextItem implements g {
    private String text;
    private int viewType;
    private String webBaseUrl;

    public TextItem(String str, int i) {
        this.text = str;
        this.viewType = i;
    }

    public String getText() {
        return this.text;
    }

    public int getViewType() {
        return this.viewType;
    }

    public String getWebBaseUrl() {
        return this.webBaseUrl;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setWebBaseUrl(String str) {
        this.webBaseUrl = str;
    }
}
