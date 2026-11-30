package com.disney.wdpro.locationservices.location_regions;

import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandlerImpl;
import com.disney.wdpro.locationservices.location_regions.data.storage.AnonymousConfigurationSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsGeneralPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.LocationRegionsLastSavedLocationPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_country_code.GetCountryCodeUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_current_place.GetCurrentPlaceUseCase;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.GetEnteredRegionsUseCase;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.strategy.DisneyRegionStatusManager;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DisneyLocationRegionsMonitorImpl_Factory implements e<DisneyLocationRegionsMonitorImpl> {
    private final j<AnonymousConfigurationSavedPrefs> anonymousConfigurationSavedPrefsProvider;
    private final j<AvailableRegionsManager> availableRegionsManagerProvider;
    private final j<DisneyLocationEventLogger> disneyLocationEventLoggerProvider;
    private final j<DisneyLocationRegionFeatureFlags> disneyLocationFeatureFlagsProvider;
    private final j<DisneyLocationManager> disneyLocationManagerProvider;
    private final j<DisneyLocationReceivedManager> disneyLocationReceivedManagerProvider;
    private final j<DisneyMagicAccessAuth> disneyMagicAccessAuthProvider;
    private final j<DisneyRegionStatusManager> disneyUserRegionStatusManagerProvider;
    private final j<UsersEnteredRegionsSavedPrefs> enteredRegionsSavedPrefsProvider;
    private final j<LocationRegionsGeneralPrefs> generalPreferencesProvider;
    private final j<GetCountryCodeUseCase> getCountryCodeUseCaseProvider;
    private final j<GetCurrentPlaceUseCase> getCurrentPlaceUseCaseProvider;
    private final j<GetEnteredRegionsUseCase> getEnteredRegionsUseCaseProvider;
    private final j<GPSPointsCacheManager> gpsPointsCacheManagerProvider;
    private final j<KeyStoreManager> keyStoreManagerProvider;
    private final j<LocationServicesEventHandlerImpl> locationServicesEventHandlerProvider;
    private final j<LocationRegionsLastSavedLocationPrefs> locationSharedPrefsProvider;
    private final j<RemoteConfigManager> remoteConfigManagerProvider;

    private DisneyLocationRegionsMonitorImpl_Factory(j<KeyStoreManager> jVar, j<DisneyLocationRegionFeatureFlags> jVar2, j<DisneyLocationManager> jVar3, j<DisneyLocationReceivedManager> jVar4, j<RemoteConfigManager> jVar5, j<DisneyMagicAccessAuth> jVar6, j<DisneyRegionStatusManager> jVar7, j<LocationRegionsLastSavedLocationPrefs> jVar8, j<GPSPointsCacheManager> jVar9, j<AvailableRegionsManager> jVar10, j<LocationRegionsGeneralPrefs> jVar11, j<DisneyLocationEventLogger> jVar12, j<GetEnteredRegionsUseCase> jVar13, j<UsersEnteredRegionsSavedPrefs> jVar14, j<GetCountryCodeUseCase> jVar15, j<GetCurrentPlaceUseCase> jVar16, j<AnonymousConfigurationSavedPrefs> jVar17, j<LocationServicesEventHandlerImpl> jVar18) {
        this.keyStoreManagerProvider = jVar;
        this.disneyLocationFeatureFlagsProvider = jVar2;
        this.disneyLocationManagerProvider = jVar3;
        this.disneyLocationReceivedManagerProvider = jVar4;
        this.remoteConfigManagerProvider = jVar5;
        this.disneyMagicAccessAuthProvider = jVar6;
        this.disneyUserRegionStatusManagerProvider = jVar7;
        this.locationSharedPrefsProvider = jVar8;
        this.gpsPointsCacheManagerProvider = jVar9;
        this.availableRegionsManagerProvider = jVar10;
        this.generalPreferencesProvider = jVar11;
        this.disneyLocationEventLoggerProvider = jVar12;
        this.getEnteredRegionsUseCaseProvider = jVar13;
        this.enteredRegionsSavedPrefsProvider = jVar14;
        this.getCountryCodeUseCaseProvider = jVar15;
        this.getCurrentPlaceUseCaseProvider = jVar16;
        this.anonymousConfigurationSavedPrefsProvider = jVar17;
        this.locationServicesEventHandlerProvider = jVar18;
    }

    public static DisneyLocationRegionsMonitorImpl_Factory create(j<KeyStoreManager> jVar, j<DisneyLocationRegionFeatureFlags> jVar2, j<DisneyLocationManager> jVar3, j<DisneyLocationReceivedManager> jVar4, j<RemoteConfigManager> jVar5, j<DisneyMagicAccessAuth> jVar6, j<DisneyRegionStatusManager> jVar7, j<LocationRegionsLastSavedLocationPrefs> jVar8, j<GPSPointsCacheManager> jVar9, j<AvailableRegionsManager> jVar10, j<LocationRegionsGeneralPrefs> jVar11, j<DisneyLocationEventLogger> jVar12, j<GetEnteredRegionsUseCase> jVar13, j<UsersEnteredRegionsSavedPrefs> jVar14, j<GetCountryCodeUseCase> jVar15, j<GetCurrentPlaceUseCase> jVar16, j<AnonymousConfigurationSavedPrefs> jVar17, j<LocationServicesEventHandlerImpl> jVar18) {
        return new DisneyLocationRegionsMonitorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18);
    }

    public static DisneyLocationRegionsMonitorImpl newInstance(KeyStoreManager keyStoreManager, DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags, DisneyLocationManager disneyLocationManager, DisneyLocationReceivedManager disneyLocationReceivedManager, RemoteConfigManager remoteConfigManager, DisneyMagicAccessAuth disneyMagicAccessAuth, DisneyRegionStatusManager disneyRegionStatusManager, LocationRegionsLastSavedLocationPrefs locationRegionsLastSavedLocationPrefs, GPSPointsCacheManager gPSPointsCacheManager, AvailableRegionsManager availableRegionsManager, LocationRegionsGeneralPrefs locationRegionsGeneralPrefs, DisneyLocationEventLogger disneyLocationEventLogger, GetEnteredRegionsUseCase getEnteredRegionsUseCase, UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs, GetCountryCodeUseCase getCountryCodeUseCase, GetCurrentPlaceUseCase getCurrentPlaceUseCase, AnonymousConfigurationSavedPrefs anonymousConfigurationSavedPrefs, LocationServicesEventHandlerImpl locationServicesEventHandlerImpl) {
        return new DisneyLocationRegionsMonitorImpl(keyStoreManager, disneyLocationRegionFeatureFlags, disneyLocationManager, disneyLocationReceivedManager, remoteConfigManager, disneyMagicAccessAuth, disneyRegionStatusManager, locationRegionsLastSavedLocationPrefs, gPSPointsCacheManager, availableRegionsManager, locationRegionsGeneralPrefs, disneyLocationEventLogger, getEnteredRegionsUseCase, usersEnteredRegionsSavedPrefs, getCountryCodeUseCase, getCurrentPlaceUseCase, anonymousConfigurationSavedPrefs, locationServicesEventHandlerImpl);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyLocationRegionsMonitorImpl m86get() {
        return newInstance((KeyStoreManager) this.keyStoreManagerProvider.get(), (DisneyLocationRegionFeatureFlags) this.disneyLocationFeatureFlagsProvider.get(), (DisneyLocationManager) this.disneyLocationManagerProvider.get(), (DisneyLocationReceivedManager) this.disneyLocationReceivedManagerProvider.get(), (RemoteConfigManager) this.remoteConfigManagerProvider.get(), (DisneyMagicAccessAuth) this.disneyMagicAccessAuthProvider.get(), (DisneyRegionStatusManager) this.disneyUserRegionStatusManagerProvider.get(), (LocationRegionsLastSavedLocationPrefs) this.locationSharedPrefsProvider.get(), (GPSPointsCacheManager) this.gpsPointsCacheManagerProvider.get(), (AvailableRegionsManager) this.availableRegionsManagerProvider.get(), (LocationRegionsGeneralPrefs) this.generalPreferencesProvider.get(), (DisneyLocationEventLogger) this.disneyLocationEventLoggerProvider.get(), (GetEnteredRegionsUseCase) this.getEnteredRegionsUseCaseProvider.get(), (UsersEnteredRegionsSavedPrefs) this.enteredRegionsSavedPrefsProvider.get(), (GetCountryCodeUseCase) this.getCountryCodeUseCaseProvider.get(), (GetCurrentPlaceUseCase) this.getCurrentPlaceUseCaseProvider.get(), (AnonymousConfigurationSavedPrefs) this.anonymousConfigurationSavedPrefsProvider.get(), (LocationServicesEventHandlerImpl) this.locationServicesEventHandlerProvider.get());
    }
}
