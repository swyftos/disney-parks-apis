package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.ActiveConfigThresholdManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.RemoteConfigManager;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.remote_config.GetRemoteConfigUseCase;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsStorageModule_ProvideRemoteConfigManagerFactory implements e<RemoteConfigManager> {
    private final j<ActiveConfigThresholdManager> activeConfigThresholdManagerProvider;
    private final j<DeviceInfo> deviceInfoProvider;
    private final j<DisneyLocationEventLogger> disneyLocationEventLoggerProvider;
    private final j<GetRemoteConfigUseCase> getRemoteConfigUseCaseProvider;
    private final LocationRegionsStorageModule module;

    private LocationRegionsStorageModule_ProvideRemoteConfigManagerFactory(LocationRegionsStorageModule locationRegionsStorageModule, j<GetRemoteConfigUseCase> jVar, j<DisneyLocationEventLogger> jVar2, j<DeviceInfo> jVar3, j<ActiveConfigThresholdManager> jVar4) {
        this.module = locationRegionsStorageModule;
        this.getRemoteConfigUseCaseProvider = jVar;
        this.disneyLocationEventLoggerProvider = jVar2;
        this.deviceInfoProvider = jVar3;
        this.activeConfigThresholdManagerProvider = jVar4;
    }

    public static LocationRegionsStorageModule_ProvideRemoteConfigManagerFactory create(LocationRegionsStorageModule locationRegionsStorageModule, j<GetRemoteConfigUseCase> jVar, j<DisneyLocationEventLogger> jVar2, j<DeviceInfo> jVar3, j<ActiveConfigThresholdManager> jVar4) {
        return new LocationRegionsStorageModule_ProvideRemoteConfigManagerFactory(locationRegionsStorageModule, jVar, jVar2, jVar3, jVar4);
    }

    public static RemoteConfigManager provideRemoteConfigManager(LocationRegionsStorageModule locationRegionsStorageModule, GetRemoteConfigUseCase getRemoteConfigUseCase, DisneyLocationEventLogger disneyLocationEventLogger, DeviceInfo deviceInfo, ActiveConfigThresholdManager activeConfigThresholdManager) {
        return (RemoteConfigManager) i.e(locationRegionsStorageModule.provideRemoteConfigManager(getRemoteConfigUseCase, disneyLocationEventLogger, deviceInfo, activeConfigThresholdManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager m173get() {
        return provideRemoteConfigManager(this.module, (GetRemoteConfigUseCase) this.getRemoteConfigUseCaseProvider.get(), (DisneyLocationEventLogger) this.disneyLocationEventLoggerProvider.get(), (DeviceInfo) this.deviceInfoProvider.get(), (ActiveConfigThresholdManager) this.activeConfigThresholdManagerProvider.get());
    }
}
