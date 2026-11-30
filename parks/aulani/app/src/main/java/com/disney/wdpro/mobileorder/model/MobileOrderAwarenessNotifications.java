package com.disney.wdpro.mobileorder.model;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileOrderAwarenessNotifications extends MobileOrderItemBase {
    private long dineMobileOrderBeaconRangingDurationMillis;
    private String minAppVersionForDineMobileOrderBeaconDetection;

    @Nullable
    public String getMinAppVersionForDineMobileOrderBeaconDetection() {
        return this.minAppVersionForDineMobileOrderBeaconDetection;
    }

    @Nullable
    public long getDineMobileOrderBeaconRangingDurationMillis() {
        return this.dineMobileOrderBeaconRangingDurationMillis;
    }
}
