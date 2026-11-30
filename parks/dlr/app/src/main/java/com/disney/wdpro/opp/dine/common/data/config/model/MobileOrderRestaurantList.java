package com.disney.wdpro.opp.dine.common.data.config.model;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MobileOrderRestaurantList implements Serializable {
    private int availabilityTTLinSeconds;
    private String facet;
    private MobileOrderLocationsNearMe locationsNearMe;

    public int getAvailabilityTTLinSeconds() {
        return this.availabilityTTLinSeconds;
    }

    public String getFacet() {
        return this.facet;
    }

    public MobileOrderLocationsNearMe getLocationsNearMe() {
        return this.locationsNearMe;
    }
}
