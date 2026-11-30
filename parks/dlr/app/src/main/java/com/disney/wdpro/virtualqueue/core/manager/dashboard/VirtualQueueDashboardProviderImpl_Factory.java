package com.disney.wdpro.virtualqueue.core.manager.dashboard;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueDashboardProviderImpl_Factory implements e<VirtualQueueDashboardProviderImpl> {
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueDashboardProviderImpl_Factory(j<RemoteConfiguration> jVar, j<VirtualQueueThemer> jVar2) {
        this.remoteConfigurationProvider = jVar;
        this.vqThemerProvider = jVar2;
    }

    public static VirtualQueueDashboardProviderImpl_Factory create(j<RemoteConfiguration> jVar, j<VirtualQueueThemer> jVar2) {
        return new VirtualQueueDashboardProviderImpl_Factory(jVar, jVar2);
    }

    public static VirtualQueueDashboardProviderImpl newInstance(RemoteConfiguration remoteConfiguration, VirtualQueueThemer virtualQueueThemer) {
        return new VirtualQueueDashboardProviderImpl(remoteConfiguration, virtualQueueThemer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueDashboardProviderImpl m172get() {
        return newInstance((RemoteConfiguration) this.remoteConfigurationProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get());
    }
}
