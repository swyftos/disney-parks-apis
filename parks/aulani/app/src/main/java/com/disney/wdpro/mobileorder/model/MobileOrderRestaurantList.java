package com.disney.wdpro.mobileorder.model;

import java.io.Serializable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileOrderRestaurantList implements Serializable {
    private String facet;
    private MobileOrderLocationsNearMe locationsNearMe;

    @Nullable
    public MobileOrderLocationsNearMe getLocationsNearMe() {
        return this.locationsNearMe;
    }

    @Nullable
    public String getFacet() {
        return this.facet;
    }
}
