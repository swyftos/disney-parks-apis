package com.disney.wdpro.opp.dine.common.data.config.model;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderAwarenessNotifications extends MobileOrderItemBase {
    private long dineMobileOrderBeaconRangingDurationMillis;
    private String minAppVersionForDineMobileOrderBeaconDetection;

    public long getDineMobileOrderBeaconRangingDurationMillis() {
        return this.dineMobileOrderBeaconRangingDurationMillis;
    }

    public String getMinAppVersionForDineMobileOrderBeaconDetection() {
        return this.minAppVersionForDineMobileOrderBeaconDetection;
    }
}
