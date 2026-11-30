package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class TotalDiscountRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private boolean isRefunded;
    private int totalDiscount;

    public TotalDiscountRecyclerModel(boolean z, int i) {
        this.isRefunded = z;
        this.totalDiscount = i;
    }

    public int getTotalDiscount() {
        return this.totalDiscount;
    }

    public int getViewType() {
        return OPPAdapterConstants.REVIEW_PAYMENT_SUMMARY_TOTAL_DISCOUNT_DESCRIPTION_VIEW_TYPE;
    }

    public boolean isRefunded() {
        return this.isRefunded;
    }

    public TotalDiscountRecyclerModel(int i) {
        this.totalDiscount = i;
    }
}
