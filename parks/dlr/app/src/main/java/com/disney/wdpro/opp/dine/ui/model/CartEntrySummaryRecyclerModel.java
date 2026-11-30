package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class CartEntrySummaryRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private final int quantity;
    private final int totalPrice;

    public CartEntrySummaryRecyclerModel(int i, int i2) {
        this.quantity = i;
        this.totalPrice = i2;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public int getTotalPrice() {
        return this.totalPrice;
    }

    public int getViewType() {
        return OPPAdapterConstants.REVIEW_CART_ITEM_SUMMARY_VIEW_TYPE;
    }
}
