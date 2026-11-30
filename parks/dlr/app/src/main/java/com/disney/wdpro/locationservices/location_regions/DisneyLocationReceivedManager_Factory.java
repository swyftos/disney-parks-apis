package com.disney.wdpro.locationservices.location_regions;

import com.disney.wdpro.locationservices.location_regions.data.repositories.input_resource.single_guest_gps_locations.mapper.LocationGPSPointDTOMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsLastSavedLocationPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.locationservices.location_regions.strategy.DisneyRegionStatusManager;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DisneyLocationReceivedManager_Factory implements e<DisneyLocationReceivedManager> {
    private final j<DisneyLocationEventLogger> disneyLocationEventLoggerProvider;
    private final j<DisneyMagicAccessAuth> disneyMagicAccessAuthProvider;
    private final j<DisneyRegionStatusManager> disneyUserRegionStatusManagerProvider;
    private final j<GPSPointsCacheManager> gpsPointsCacheManagerProvider;
    private final j<LocationGPSPointDTOMapper> locationGPSPointDTOMapperProvider;
    private final j<LocationRegionsLastSavedLocationPrefs> locationSharedPrefsProvider;
    private final j<RemoteConfigManager> remoteConfigManagerProvider;

    private DisneyLocationReceivedManager_Factory(j<LocationGPSPointDTOMapper> jVar, j<RemoteConfigManager> jVar2, j<GPSPointsCacheManager> jVar3, j<DisneyMagicAccessAuth> jVar4, j<LocationRegionsLastSavedLocationPrefs> jVar5, j<DisneyLocationEventLogger> jVar6, j<DisneyRegionStatusManager> jVar7) {
        this.locationGPSPointDTOMapperProvider = jVar;
        this.remoteConfigManagerProvider = jVar2;
        this.gpsPointsCacheManagerProvider = jVar3;
        this.disneyMagicAccessAuthProvider = jVar4;
        this.locationSharedPrefsProvider = jVar5;
        this.disneyLocationEventLoggerProvider = jVar6;
        this.disneyUserRegionStatusManagerProvider = jVar7;
    }

    public static DisneyLocationReceivedManager_Factory create(j<LocationGPSPointDTOMapper> jVar, j<RemoteConfigManager> jVar2, j<GPSPointsCacheManager> jVar3, j<DisneyMagicAccessAuth> jVar4, j<LocationRegionsLastSavedLocationPrefs> jVar5, j<DisneyLocationEventLogger> jVar6, j<DisneyRegionStatusManager> jVar7) {
        return new DisneyLocationReceivedManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static DisneyLocationReceivedManager newInstance(LocationGPSPointDTOMapper locationGPSPointDTOMapper, RemoteConfigManager remoteConfigManager, GPSPointsCacheManager gPSPointsCacheManager, DisneyMagicAccessAuth disneyMagicAccessAuth, LocationRegionsLastSavedLocationPrefs locationRegionsLastSavedLocationPrefs, DisneyLocationEventLogger disneyLocationEventLogger, DisneyRegionStatusManager disneyRegionStatusManager) {
        return new DisneyLocationReceivedManager(locationGPSPointDTOMapper, remoteConfigManager, gPSPointsCacheManager, disneyMagicAccessAuth, locationRegionsLastSavedLocationPrefs, disneyLocationEventLogger, disneyRegionStatusManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationReceivedManager m85get() {
        return newInstance((LocationGPSPointDTOMapper) this.locationGPSPointDTOMapperProvider.get(), (RemoteConfigManager) this.remoteConfigManagerProvider.get(), (GPSPointsCacheManager) this.gpsPointsCacheManagerProvider.get(), (DisneyMagicAccessAuth) this.disneyMagicAccessAuthProvider.get(), (LocationRegionsLastSavedLocationPrefs) this.locationSharedPrefsProvider.get(), (DisneyLocationEventLogger) this.disneyLocationEventLoggerProvider.get(), (DisneyRegionStatusManager) this.disneyUserRegionStatusManagerProvider.get());
    }
}
