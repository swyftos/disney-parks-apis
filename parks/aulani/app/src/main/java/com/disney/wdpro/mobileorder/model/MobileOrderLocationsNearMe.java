package com.disney.wdpro.mobileorder.model;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileOrderLocationsNearMe extends MobileOrderItemBase {
    private int maxDistance;
    private int maxLocations;

    @Nullable
    public int getMaxLocations() {
        return this.maxLocations;
    }

    @Nullable
    public int getMaxDistance() {
        return this.maxDistance;
    }
}
