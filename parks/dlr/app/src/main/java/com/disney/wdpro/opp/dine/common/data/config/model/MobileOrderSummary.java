package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderSummary implements Serializable {
    private String minAppVersionExpandedPackagingOptions;
    private String minAppVersionPickupInstructionsEnabled;

    public String getMinAppVersionExpandedPackagingOptions() {
        return this.minAppVersionExpandedPackagingOptions;
    }

    public String getMinAppVersionPickupInstructionsEnabled() {
        return this.minAppVersionPickupInstructionsEnabled;
    }
}
