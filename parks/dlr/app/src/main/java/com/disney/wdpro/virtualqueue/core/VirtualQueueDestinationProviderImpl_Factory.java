package com.disney.wdpro.virtualqueue.core;

import com.disney.wdpro.commons.n;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueDestinationProviderImpl_Factory implements e<VirtualQueueDestinationProviderImpl> {
    private final j<n> parkAppConfigurationProvider;

    private VirtualQueueDestinationProviderImpl_Factory(j<n> jVar) {
        this.parkAppConfigurationProvider = jVar;
    }

    public static VirtualQueueDestinationProviderImpl_Factory create(j<n> jVar) {
        return new VirtualQueueDestinationProviderImpl_Factory(jVar);
    }

    public static VirtualQueueDestinationProviderImpl newInstance(n nVar) {
        return new VirtualQueueDestinationProviderImpl(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueDestinationProviderImpl m97get() {
        return newInstance((n) this.parkAppConfigurationProvider.get());
    }
}
