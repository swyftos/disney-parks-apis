package com.disney.wdpro.service.business.dining;

import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class FeatureToggleWrapper {
    public static final String IS_DINE_BOOKING_ENDPOINT_ENABLED = "isDineBookingEndpointEnabled";
    private boolean isNewDineBookingEndpointEnabled;

    @Inject
    public FeatureToggleWrapper(@Named(IS_DINE_BOOKING_ENDPOINT_ENABLED) boolean z) {
        this.isNewDineBookingEndpointEnabled = z;
    }

    public boolean isNewDineBookingEndpointEnabled() {
        return this.isNewDineBookingEndpointEnabled;
    }
}
