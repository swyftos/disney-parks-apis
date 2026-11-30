package com.disney.shdr.geo_location;

import android.app.Activity;
import com.disney.shdr.geo_location.service.POIApiClient;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface GeoLocationComponent {
    GeoLocationConfiguration getGeoLocationConfiguration();

    GeoLocationServiceEnvironment getGeoLocationServiceEnvironment();

    POIApiClient getPOIApiClient();

    void inject(Activity activity);
}
