package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OfferDetailsDisclaimerRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    private String offerDisclaimer;

    public OfferDetailsDisclaimerRecyclerModel(String str) {
        this.offerDisclaimer = str;
    }

    public String getOfferDisclaimer() {
        return this.offerDisclaimer;
    }

    public int getViewType() {
        return OPPAdapterConstants.OFFER_DETAILS_DISCLAIMER;
    }
}
