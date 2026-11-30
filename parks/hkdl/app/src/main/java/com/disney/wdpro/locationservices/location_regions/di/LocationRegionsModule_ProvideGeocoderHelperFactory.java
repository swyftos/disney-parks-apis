package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideGeocoderHelperFactory implements e<GeocoderHelper> {
    private final j<Context> appContextProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideGeocoderHelperFactory(LocationRegionsModule locationRegionsModule, j<Context> jVar) {
        this.module = locationRegionsModule;
        this.appContextProvider = jVar;
    }

    public static LocationRegionsModule_ProvideGeocoderHelperFactory create(LocationRegionsModule locationRegionsModule, j<Context> jVar) {
        return new LocationRegionsModule_ProvideGeocoderHelperFactory(locationRegionsModule, jVar);
    }

    public static GeocoderHelper provideGeocoderHelper(LocationRegionsModule locationRegionsModule, Context context) {
        return (GeocoderHelper) i.e(locationRegionsModule.provideGeocoderHelper(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeocoderHelper m403get() {
        return provideGeocoderHelper(this.module, (Context) this.appContextProvider.get());
    }
}
