package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config;

import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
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
    public DefaultRemoteConfigHolderProviderImpl m116get() {
        return newInstance((DeviceInfo) this.deviceInfoProvider.get());
    }
}
