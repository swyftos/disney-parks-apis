package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OfferDetailsNameRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private final String name;

    public OfferDetailsNameRecyclerModel(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getViewType() {
        return OPPAdapterConstants.OFFER_DETAILS_NAME_VIEW_TYPE;
    }
}
