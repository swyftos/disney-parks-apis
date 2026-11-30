package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.strategy.DisneyRegionStatusManager;
import com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideDisneyRegionStatusManager$location_regions_releaseFactory implements e<DisneyRegionStatusManager> {
    private final j<DisneyUberRegionStatusManager> disneyClassicRegionStatusManagerProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideDisneyRegionStatusManager$location_regions_releaseFactory(LocationRegionsModule locationRegionsModule, j<DisneyUberRegionStatusManager> jVar) {
        this.module = locationRegionsModule;
        this.disneyClassicRegionStatusManagerProvider = jVar;
    }

    public static LocationRegionsModule_ProvideDisneyRegionStatusManager$location_regions_releaseFactory create(LocationRegionsModule locationRegionsModule, j<DisneyUberRegionStatusManager> jVar) {
        return new LocationRegionsModule_ProvideDisneyRegionStatusManager$location_regions_releaseFactory(locationRegionsModule, jVar);
    }

    public static DisneyRegionStatusManager provideDisneyRegionStatusManager$location_regions_release(LocationRegionsModule locationRegionsModule, DisneyUberRegionStatusManager disneyUberRegionStatusManager) {
        return (DisneyRegionStatusManager) i.e(locationRegionsModule.provideDisneyRegionStatusManager$location_regions_release(disneyUberRegionStatusManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyRegionStatusManager m400get() {
        return provideDisneyRegionStatusManager$location_regions_release(this.module, (DisneyUberRegionStatusManager) this.disneyClassicRegionStatusManagerProvider.get());
    }
}
