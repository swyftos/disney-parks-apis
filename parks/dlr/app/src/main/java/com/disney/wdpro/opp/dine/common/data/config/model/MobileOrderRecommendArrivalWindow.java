package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderRecommendArrivalWindow implements Serializable {
    private int holdOfferTtlInSeconds;
    private int mainScreenFooterDelay;

    public int getHoldOfferTtlInSeconds() {
        return this.holdOfferTtlInSeconds;
    }

    public int getMainScreenFooterDelay() {
        return this.mainScreenFooterDelay;
    }
}
