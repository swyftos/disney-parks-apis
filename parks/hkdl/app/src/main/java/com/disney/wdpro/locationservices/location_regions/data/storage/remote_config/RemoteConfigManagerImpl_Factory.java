package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.remote_config.GetRemoteConfigUseCase;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteConfigManagerImpl_Factory implements e<RemoteConfigManagerImpl> {
    private final j<ActiveConfigThresholdManager> activeConfigThresholdManagerProvider;
    private final j<DeviceInfo> deviceInfoProvider;
    private final j<DisneyLocationEventLogger> disneyLocationEventLoggerProvider;
    private final j<GetRemoteConfigUseCase> getRemoteConfigUseCaseProvider;

    private RemoteConfigManagerImpl_Factory(j<GetRemoteConfigUseCase> jVar, j<DisneyLocationEventLogger> jVar2, j<DeviceInfo> jVar3, j<ActiveConfigThresholdManager> jVar4) {
        this.getRemoteConfigUseCaseProvider = jVar;
        this.disneyLocationEventLoggerProvider = jVar2;
        this.deviceInfoProvider = jVar3;
        this.activeConfigThresholdManagerProvider = jVar4;
    }

    public static RemoteConfigManagerImpl_Factory create(j<GetRemoteConfigUseCase> jVar, j<DisneyLocationEventLogger> jVar2, j<DeviceInfo> jVar3, j<ActiveConfigThresholdManager> jVar4) {
        return new RemoteConfigManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static RemoteConfigManagerImpl newInstance(GetRemoteConfigUseCase getRemoteConfigUseCase, DisneyLocationEventLogger disneyLocationEventLogger, DeviceInfo deviceInfo, ActiveConfigThresholdManager activeConfigThresholdManager) {
        return new RemoteConfigManagerImpl(getRemoteConfigUseCase, disneyLocationEventLogger, deviceInfo, activeConfigThresholdManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManagerImpl m376get() {
        return newInstance((GetRemoteConfigUseCase) this.getRemoteConfigUseCaseProvider.get(), (DisneyLocationEventLogger) this.disneyLocationEventLoggerProvider.get(), (DeviceInfo) this.deviceInfoProvider.get(), (ActiveConfigThresholdManager) this.activeConfigThresholdManagerProvider.get());
    }
}
