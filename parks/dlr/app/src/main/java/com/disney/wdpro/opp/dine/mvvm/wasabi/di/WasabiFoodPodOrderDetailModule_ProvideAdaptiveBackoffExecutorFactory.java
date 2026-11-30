package com.disney.wdpro.opp.dine.mvvm.wasabi.di;

import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.backoff.AdaptiveBackoffExecutor;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.RemoteAutoVendedSettings;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodOrderDetailModule_ProvideAdaptiveBackoffExecutorFactory implements e<AdaptiveBackoffExecutor> {
    private final WasabiFoodPodOrderDetailModule module;
    private final j<RemoteAutoVendedSettings> settingsProvider;

    private WasabiFoodPodOrderDetailModule_ProvideAdaptiveBackoffExecutorFactory(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<RemoteAutoVendedSettings> jVar) {
        this.module = wasabiFoodPodOrderDetailModule;
        this.settingsProvider = jVar;
    }

    public static WasabiFoodPodOrderDetailModule_ProvideAdaptiveBackoffExecutorFactory create(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, j<RemoteAutoVendedSettings> jVar) {
        return new WasabiFoodPodOrderDetailModule_ProvideAdaptiveBackoffExecutorFactory(wasabiFoodPodOrderDetailModule, jVar);
    }

    public static AdaptiveBackoffExecutor provideAdaptiveBackoffExecutor(WasabiFoodPodOrderDetailModule wasabiFoodPodOrderDetailModule, RemoteAutoVendedSettings remoteAutoVendedSettings) {
        return (AdaptiveBackoffExecutor) i.e(wasabiFoodPodOrderDetailModule.provideAdaptiveBackoffExecutor(remoteAutoVendedSettings));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdaptiveBackoffExecutor m330get() {
        return provideAdaptiveBackoffExecutor(this.module, (RemoteAutoVendedSettings) this.settingsProvider.get());
    }
}
