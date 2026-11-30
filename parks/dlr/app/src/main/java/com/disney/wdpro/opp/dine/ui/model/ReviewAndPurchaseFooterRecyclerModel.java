package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ReviewAndPurchaseFooterRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private final String ctaText;

    public ReviewAndPurchaseFooterRecyclerModel(String str) {
        this.ctaText = str;
    }

    public String getCtaText() {
        return this.ctaText;
    }

    public int getViewType() {
        return OPPAdapterConstants.REVIEW_FOOTER_VIEW_TYPE;
    }
}
