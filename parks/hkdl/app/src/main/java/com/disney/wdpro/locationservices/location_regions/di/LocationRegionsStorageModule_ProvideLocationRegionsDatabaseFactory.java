package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsDatabase;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsStorageModule_ProvideLocationRegionsDatabaseFactory implements e<LocationRegionsDatabase> {
    private final j<Context> contextProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideLocationRegionsDatabaseFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<Context> jVar) {
        this.module = locationRegionsStorageModule;
        this.contextProvider = jVar;
    }

    public static LocationRegionsStorageModule_ProvideLocationRegionsDatabaseFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<Context> jVar) {
        return new LocationRegionsStorageModule_ProvideLocationRegionsDatabaseFactory(locationRegionsStorageModule, jVar);
    }

    public static LocationRegionsDatabase provideLocationRegionsDatabase(LocationRegionsStorageModule locationRegionsStorageModule, Context context) {
        return (LocationRegionsDatabase) i.e(locationRegionsStorageModule.provideLocationRegionsDatabase(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationRegionsDatabase m431get() {
        return provideLocationRegionsDatabase(this.module, (Context) this.contextProvider.get());
    }
}
