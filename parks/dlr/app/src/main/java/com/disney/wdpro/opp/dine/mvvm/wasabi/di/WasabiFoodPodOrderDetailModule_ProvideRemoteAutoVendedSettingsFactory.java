package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.RemoteAutoVendedSettings;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideRemoteAutoVendedSettingsFactory implements e<RemoteAutoVendedSettings> {
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final WasabiFoodPodOrderDetailModule module;

    private WasabiFoodPodOrderDetailModule_ProvideRemoteAutoVendedSettingsFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<MobileOrderLiveConfigurations> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.mobileOrderLiveConfigurationsProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideRemoteAutoVendedSettingsFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<MobileOrderLiveConfigurations> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideRemoteAutoVendedSettingsFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static RemoteAutoVendedSettings provideRemoteAutoVendedSettings(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return (RemoteAutoVendedSettings) i.e(wasabiFoodPodOrderDetailModule.provideRemoteAutoVendedSettings(mobileOrderLiveConfigurations));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteAutoVendedSettings m338get() {
        return provideRemoteAutoVendedSettings(this.module, (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get());
    }
}
