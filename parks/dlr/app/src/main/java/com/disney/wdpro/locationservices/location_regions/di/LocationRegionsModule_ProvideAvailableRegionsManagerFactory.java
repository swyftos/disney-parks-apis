package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsModule_ProvideAvailableRegionsManagerFactory implements e<AvailableRegionsManager> {
    private final j<AvailableRegionsManagerImpl> availableRegionsManagerImplProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideAvailableRegionsManagerFactory(LocationRegionsModule locationRegionsModule, j<AvailableRegionsManagerImpl> jVar) {
        this.module = locationRegionsModule;
        this.availableRegionsManagerImplProvider = jVar;
    }

    public static LocationRegionsModule_ProvideAvailableRegionsManagerFactory create(LocationRegionsModule locationRegionsModule, j<AvailableRegionsManagerImpl> jVar) {
        return new LocationRegionsModule_ProvideAvailableRegionsManagerFactory(locationRegionsModule, jVar);
    }

    public static AvailableRegionsManager provideAvailableRegionsManager(LocationRegionsModule locationRegionsModule, AvailableRegionsManagerImpl availableRegionsManagerImpl) {
        return (AvailableRegionsManager) i.e(locationRegionsModule.provideAvailableRegionsManager(availableRegionsManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvailableRegionsManager m133get() {
        return provideAvailableRegionsManager(this.module, (AvailableRegionsManagerImpl) this.availableRegionsManagerImplProvider.get());
    }
}
