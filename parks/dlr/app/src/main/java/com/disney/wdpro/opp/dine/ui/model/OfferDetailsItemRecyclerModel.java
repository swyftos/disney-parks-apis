package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OfferDetailsItemRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final String detail;

    public OfferDetailsItemRecyclerModel(String str) {
        this.detail = str;
    }

    public String getDetail() {
        return this.detail;
    }

    public int getViewType() {
        return OPPAdapterConstants.OFFER_DETAILS_ITEM_VIEW_TYPE;
    }
}
