package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
    public AvailableRegionsManager m395get() {
        return provideAvailableRegionsManager(this.module, (AvailableRegionsManagerImpl) this.availableRegionsManagerImplProvider.get());
    }
}
