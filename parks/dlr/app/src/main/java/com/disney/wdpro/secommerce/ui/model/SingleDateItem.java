package com.disney.wdpro.secommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SingleDateItem implements g {
    private String date;
    private String priceDetails;
    private String title;
    private int viewType = 15;

    public SingleDateItem(String str, String str2, String str3) {
        this.date = str;
        this.priceDetails = str2;
        this.title = str3;
    }

    public String getDate() {
        return this.date;
    }

    public String getPriceDetails() {
        return this.priceDetails;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return this.viewType;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }
}
