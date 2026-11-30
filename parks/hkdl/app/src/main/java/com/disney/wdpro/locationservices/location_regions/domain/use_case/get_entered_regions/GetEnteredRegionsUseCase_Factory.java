package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions;

import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_regions.commons.models.RegionMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class GetEnteredRegionsUseCase_Factory implements e<GetEnteredRegionsUseCase> {
    private final j<AvailableRegionsManager> availableRegionsManagerProvider;
    private final j<DisneyLocationManager> disneyLocationManagerProvider;
    private final j<UsersEnteredRegionsSavedPrefs> enteredRegionsSavedPrefsProvider;
    private final j<DisneyLocationEventLogger> eventLoggerProvider;
    private final j<RegionMapper> regionMapperProvider;

    private GetEnteredRegionsUseCase_Factory(j<UsersEnteredRegionsSavedPrefs> jVar, j<DisneyLocationManager> jVar2, j<AvailableRegionsManager> jVar3, j<DisneyLocationEventLogger> jVar4, j<RegionMapper> jVar5) {
        this.enteredRegionsSavedPrefsProvider = jVar;
        this.disneyLocationManagerProvider = jVar2;
        this.availableRegionsManagerProvider = jVar3;
        this.eventLoggerProvider = jVar4;
        this.regionMapperProvider = jVar5;
    }

    public static GetEnteredRegionsUseCase_Factory create(j<UsersEnteredRegionsSavedPrefs> jVar, j<DisneyLocationManager> jVar2, j<AvailableRegionsManager> jVar3, j<DisneyLocationEventLogger> jVar4, j<RegionMapper> jVar5) {
        return new GetEnteredRegionsUseCase_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static GetEnteredRegionsUseCase newInstance(UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs, DisneyLocationManager disneyLocationManager, AvailableRegionsManager availableRegionsManager, DisneyLocationEventLogger disneyLocationEventLogger, RegionMapper regionMapper) {
        return new GetEnteredRegionsUseCase(usersEnteredRegionsSavedPrefs, disneyLocationManager, availableRegionsManager, disneyLocationEventLogger, regionMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetEnteredRegionsUseCase m439get() {
        return newInstance((UsersEnteredRegionsSavedPrefs) this.enteredRegionsSavedPrefsProvider.get(), (DisneyLocationManager) this.disneyLocationManagerProvider.get(), (AvailableRegionsManager) this.availableRegionsManagerProvider.get(), (DisneyLocationEventLogger) this.eventLoggerProvider.get(), (RegionMapper) this.regionMapperProvider.get());
    }
}
