package com.disney.wdpro.facilityui.maps;

import android.location.Location;
import com.disney.wdpro.commons.utils.t;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class s implements com.disney.wdpro.facilityui.maps.provider.g {
    protected r mapConfiguration;
    protected com.disney.wdpro.facilityui.maps.provider.h mapProvider;

    public s(r rVar, com.disney.wdpro.facilityui.maps.provider.h hVar) {
        this.mapConfiguration = rVar;
        this.mapProvider = hVar;
    }

    private boolean isLocationInDestinationPropertyBounds(Location location) {
        if (location == null) {
            return false;
        }
        return t.c(this.mapConfiguration.getDestinationPropertyBounds(), location);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.g
    public void onLocationChange(Location location) {
        setLocateMeProperties(isLocationInDestinationPropertyBounds(location));
    }

    protected void setLocateMeProperties(boolean z) {
        this.mapProvider.setMyLocationEnabled(z);
    }
}
