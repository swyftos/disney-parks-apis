package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DefaultRemoteConfigHolderProviderImpl_Factory implements e<DefaultRemoteConfigHolderProviderImpl> {
    private final j<DeviceInfo> deviceInfoProvider;

    private DefaultRemoteConfigHolderProviderImpl_Factory(j<DeviceInfo> jVar) {
        this.deviceInfoProvider = jVar;
    }

    public static DefaultRemoteConfigHolderProviderImpl_Factory create(j<DeviceInfo> jVar) {
        return new DefaultRemoteConfigHolderProviderImpl_Factory(jVar);
    }

    public static DefaultRemoteConfigHolderProviderImpl newInstance(DeviceInfo deviceInfo) {
        return new DefaultRemoteConfigHolderProviderImpl(deviceInfo);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultRemoteConfigHolderProviderImpl m378get() {
        return newInstance((DeviceInfo) this.deviceInfoProvider.get());
    }
}
