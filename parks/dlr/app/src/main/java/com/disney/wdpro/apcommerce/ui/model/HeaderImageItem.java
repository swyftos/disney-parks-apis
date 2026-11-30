package com.disney.wdpro.apcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class HeaderImageItem implements g {
    private String imageURL;
    private final int viewType;

    public HeaderImageItem(int i) {
        this.viewType = i;
    }

    public String getImageURL() {
        return this.imageURL;
    }

    public int getViewType() {
        return this.viewType;
    }

    public void setImageURL(String str) {
        this.imageURL = str;
    }
}
