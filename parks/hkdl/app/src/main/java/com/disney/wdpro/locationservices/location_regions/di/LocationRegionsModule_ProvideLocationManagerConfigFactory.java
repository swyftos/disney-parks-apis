package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_core.LocationManagerConfig;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideLocationManagerConfigFactory implements e<LocationManagerConfig> {
    private final j<Context> contextProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideLocationManagerConfigFactory(LocationRegionsModule locationRegionsModule, j<Context> jVar) {
        this.module = locationRegionsModule;
        this.contextProvider = jVar;
    }

    public static LocationRegionsModule_ProvideLocationManagerConfigFactory create(LocationRegionsModule locationRegionsModule, j<Context> jVar) {
        return new LocationRegionsModule_ProvideLocationManagerConfigFactory(locationRegionsModule, jVar);
    }

    public static LocationManagerConfig provideLocationManagerConfig(LocationRegionsModule locationRegionsModule, Context context) {
        return (LocationManagerConfig) i.e(locationRegionsModule.provideLocationManagerConfig(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationManagerConfig m407get() {
        return provideLocationManagerConfig(this.module, (Context) this.contextProvider.get());
    }
}
