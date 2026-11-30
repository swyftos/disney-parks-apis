package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ItemCountRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private String totalNumberOfItems;

    public ItemCountRecyclerModel(String str) {
        this.totalNumberOfItems = str;
    }

    public String getTotalNumberOfItems() {
        return this.totalNumberOfItems;
    }

    public int getViewType() {
        return OPPAdapterConstants.REVIEW_PAYMENT_SUMMARY_ITEM_COUNT_VIEW_TYPE;
    }
}
