package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartEntryTitleRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private final int price;
    private final String title;

    public CartEntryTitleRecyclerModel(String str, int i) {
        this.title = str;
        this.price = i;
    }

    public int getPrice() {
        return this.price;
    }

    public String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return OPPAdapterConstants.REVIEW_CART_ITEM_TITLE_VIEW_TYPE;
    }
}
