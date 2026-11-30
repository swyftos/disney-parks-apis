package com.disney.wdpro.locationservices.location_regions.strategy;

import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.data.storage.LastSavedGeofencePrefs;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.input_resource.UploadGeofenceEventUseCase;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DisneyUberRegionStatusManager_Factory implements e<DisneyUberRegionStatusManager> {
    private final j<DisneyLocationEventLogger> disneyLocationEventLoggerProvider;
    private final j<DisneyLocationRegionFeatureFlags> disneyLocationFeatureFlagsProvider;
    private final j<DisneyLocationManager> disneyLocationManagerProvider;
    private final j<UsersEnteredRegionsSavedPrefs> enteredRegionsSavedPrefsProvider;
    private final j<LastSavedGeofencePrefs> lastSavedGeofenceEventPrefsProvider;
    private final j<DisneyMagicAccessAuthProvider> magicAccessAuthProvider;
    private final j<AvailableRegionsManager> regionsManagerProvider;
    private final j<RemoteConfigManager> remoteConfigManagerProvider;
    private final j<UploadGeofenceEventUseCase> uploadGeofenceEventUseCaseProvider;

    private DisneyUberRegionStatusManager_Factory(j<DisneyLocationManager> jVar, j<AvailableRegionsManager> jVar2, j<RemoteConfigManager> jVar3, j<DisneyMagicAccessAuthProvider> jVar4, j<UploadGeofenceEventUseCase> jVar5, j<DisneyLocationRegionFeatureFlags> jVar6, j<DisneyLocationEventLogger> jVar7, j<UsersEnteredRegionsSavedPrefs> jVar8, j<LastSavedGeofencePrefs> jVar9) {
        this.disneyLocationManagerProvider = jVar;
        this.regionsManagerProvider = jVar2;
        this.remoteConfigManagerProvider = jVar3;
        this.magicAccessAuthProvider = jVar4;
        this.uploadGeofenceEventUseCaseProvider = jVar5;
        this.disneyLocationFeatureFlagsProvider = jVar6;
        this.disneyLocationEventLoggerProvider = jVar7;
        this.enteredRegionsSavedPrefsProvider = jVar8;
        this.lastSavedGeofenceEventPrefsProvider = jVar9;
    }

    public static DisneyUberRegionStatusManager_Factory create(j<DisneyLocationManager> jVar, j<AvailableRegionsManager> jVar2, j<RemoteConfigManager> jVar3, j<DisneyMagicAccessAuthProvider> jVar4, j<UploadGeofenceEventUseCase> jVar5, j<DisneyLocationRegionFeatureFlags> jVar6, j<DisneyLocationEventLogger> jVar7, j<UsersEnteredRegionsSavedPrefs> jVar8, j<LastSavedGeofencePrefs> jVar9) {
        return new DisneyUberRegionStatusManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static DisneyUberRegionStatusManager newInstance(DisneyLocationManager disneyLocationManager, AvailableRegionsManager availableRegionsManager, RemoteConfigManager remoteConfigManager, DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, UploadGeofenceEventUseCase uploadGeofenceEventUseCase, DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags, DisneyLocationEventLogger disneyLocationEventLogger, UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs, LastSavedGeofencePrefs lastSavedGeofencePrefs) {
        return new DisneyUberRegionStatusManager(disneyLocationManager, availableRegionsManager, remoteConfigManager, disneyMagicAccessAuthProvider, uploadGeofenceEventUseCase, disneyLocationRegionFeatureFlags, disneyLocationEventLogger, usersEnteredRegionsSavedPrefs, lastSavedGeofencePrefs);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyUberRegionStatusManager m190get() {
        return newInstance((DisneyLocationManager) this.disneyLocationManagerProvider.get(), (AvailableRegionsManager) this.regionsManagerProvider.get(), (RemoteConfigManager) this.remoteConfigManagerProvider.get(), (DisneyMagicAccessAuthProvider) this.magicAccessAuthProvider.get(), (UploadGeofenceEventUseCase) this.uploadGeofenceEventUseCaseProvider.get(), (DisneyLocationRegionFeatureFlags) this.disneyLocationFeatureFlagsProvider.get(), (DisneyLocationEventLogger) this.disneyLocationEventLoggerProvider.get(), (UsersEnteredRegionsSavedPrefs) this.enteredRegionsSavedPrefsProvider.get(), (LastSavedGeofencePrefs) this.lastSavedGeofenceEventPrefsProvider.get());
    }
}
