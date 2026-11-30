package com.disney.wdpro.locationservices.location_regions.upload;

import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;
import com.disney.wdpro.locationservices.location_regions.data.storage.AnonymousConfigurationSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.input_resource.UploadSingleGuestGPSLocationsUseCase;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DisneyUploadLocationJobScheduler_MembersInjector implements b<DisneyUploadLocationJobScheduler> {
    private final j<AnonymousConfigurationSavedPrefs> anonymousConfigurationSavedPrefsProvider;
    private final j<DisneyLocationEventLogger> disneyLocationEventLoggerProvider;
    private final j<DisneyLocationRegionFeatureFlags> disneyLocationRegionFeatureFlagsProvider;
    private final j<DisneyMagicAccessAuth> disneyMagicAccessAuthProvider;
    private final j<GPSPointsCacheManager> gpsPointsCacheManagerProvider;
    private final j<RemoteConfigManager> remoteConfigManagerProvider;
    private final j<UploadSingleGuestGPSLocationsUseCase> uploadGPSUseCaseProvider;

    private DisneyUploadLocationJobScheduler_MembersInjector(j<RemoteConfigManager> jVar, j<GPSPointsCacheManager> jVar2, j<UploadSingleGuestGPSLocationsUseCase> jVar3, j<DisneyLocationEventLogger> jVar4, j<DisneyLocationRegionFeatureFlags> jVar5, j<DisneyMagicAccessAuth> jVar6, j<AnonymousConfigurationSavedPrefs> jVar7) {
        this.remoteConfigManagerProvider = jVar;
        this.gpsPointsCacheManagerProvider = jVar2;
        this.uploadGPSUseCaseProvider = jVar3;
        this.disneyLocationEventLoggerProvider = jVar4;
        this.disneyLocationRegionFeatureFlagsProvider = jVar5;
        this.disneyMagicAccessAuthProvider = jVar6;
        this.anonymousConfigurationSavedPrefsProvider = jVar7;
    }

    public static b<DisneyUploadLocationJobScheduler> create(j<RemoteConfigManager> jVar, j<GPSPointsCacheManager> jVar2, j<UploadSingleGuestGPSLocationsUseCase> jVar3, j<DisneyLocationEventLogger> jVar4, j<DisneyLocationRegionFeatureFlags> jVar5, j<DisneyMagicAccessAuth> jVar6, j<AnonymousConfigurationSavedPrefs> jVar7) {
        return new DisneyUploadLocationJobScheduler_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectAnonymousConfigurationSavedPrefs(DisneyUploadLocationJobScheduler disneyUploadLocationJobScheduler, AnonymousConfigurationSavedPrefs anonymousConfigurationSavedPrefs) {
        disneyUploadLocationJobScheduler.anonymousConfigurationSavedPrefs = anonymousConfigurationSavedPrefs;
    }

    public static void injectDisneyLocationEventLogger(DisneyUploadLocationJobScheduler disneyUploadLocationJobScheduler, DisneyLocationEventLogger disneyLocationEventLogger) {
        disneyUploadLocationJobScheduler.disneyLocationEventLogger = disneyLocationEventLogger;
    }

    public static void injectDisneyLocationRegionFeatureFlags(DisneyUploadLocationJobScheduler disneyUploadLocationJobScheduler, DisneyLocationRegionFeatureFlags disneyLocationRegionFeatureFlags) {
        disneyUploadLocationJobScheduler.disneyLocationRegionFeatureFlags = disneyLocationRegionFeatureFlags;
    }

    public static void injectDisneyMagicAccessAuth(DisneyUploadLocationJobScheduler disneyUploadLocationJobScheduler, DisneyMagicAccessAuth disneyMagicAccessAuth) {
        disneyUploadLocationJobScheduler.disneyMagicAccessAuth = disneyMagicAccessAuth;
    }

    public static void injectGpsPointsCacheManager(DisneyUploadLocationJobScheduler disneyUploadLocationJobScheduler, GPSPointsCacheManager gPSPointsCacheManager) {
        disneyUploadLocationJobScheduler.gpsPointsCacheManager = gPSPointsCacheManager;
    }

    public static void injectRemoteConfigManager(DisneyUploadLocationJobScheduler disneyUploadLocationJobScheduler, RemoteConfigManager remoteConfigManager) {
        disneyUploadLocationJobScheduler.remoteConfigManager = remoteConfigManager;
    }

    public static void injectUploadGPSUseCase(DisneyUploadLocationJobScheduler disneyUploadLocationJobScheduler, UploadSingleGuestGPSLocationsUseCase uploadSingleGuestGPSLocationsUseCase) {
        disneyUploadLocationJobScheduler.uploadGPSUseCase = uploadSingleGuestGPSLocationsUseCase;
    }

    public void injectMembers(DisneyUploadLocationJobScheduler disneyUploadLocationJobScheduler) {
        injectRemoteConfigManager(disneyUploadLocationJobScheduler, (RemoteConfigManager) this.remoteConfigManagerProvider.get());
        injectGpsPointsCacheManager(disneyUploadLocationJobScheduler, (GPSPointsCacheManager) this.gpsPointsCacheManagerProvider.get());
        injectUploadGPSUseCase(disneyUploadLocationJobScheduler, (UploadSingleGuestGPSLocationsUseCase) this.uploadGPSUseCaseProvider.get());
        injectDisneyLocationEventLogger(disneyUploadLocationJobScheduler, (DisneyLocationEventLogger) this.disneyLocationEventLoggerProvider.get());
        injectDisneyLocationRegionFeatureFlags(disneyUploadLocationJobScheduler, (DisneyLocationRegionFeatureFlags) this.disneyLocationRegionFeatureFlagsProvider.get());
        injectDisneyMagicAccessAuth(disneyUploadLocationJobScheduler, (DisneyMagicAccessAuth) this.disneyMagicAccessAuthProvider.get());
        injectAnonymousConfigurationSavedPrefs(disneyUploadLocationJobScheduler, (AnonymousConfigurationSavedPrefs) this.anonymousConfigurationSavedPrefsProvider.get());
    }
}
