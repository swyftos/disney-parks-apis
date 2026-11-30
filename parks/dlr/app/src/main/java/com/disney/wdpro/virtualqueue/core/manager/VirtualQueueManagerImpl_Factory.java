package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VirtualQueueManagerImpl_Factory implements tk0.e<VirtualQueueManagerImpl> {
    private final j<VirtualQueueServiceApi> apiProvider;
    private final j<VirtualQueueRegions> vqRegionsProvider;

    private VirtualQueueManagerImpl_Factory(j<VirtualQueueServiceApi> jVar, j<VirtualQueueRegions> jVar2) {
        this.apiProvider = jVar;
        this.vqRegionsProvider = jVar2;
    }

    public static VirtualQueueManagerImpl_Factory create(j<VirtualQueueServiceApi> jVar, j<VirtualQueueRegions> jVar2) {
        return new VirtualQueueManagerImpl_Factory(jVar, jVar2);
    }

    public static VirtualQueueManagerImpl newInstance(VirtualQueueServiceApi virtualQueueServiceApi, VirtualQueueRegions virtualQueueRegions) {
        return new VirtualQueueManagerImpl(virtualQueueServiceApi, virtualQueueRegions);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueManagerImpl m170get() {
        return newInstance((VirtualQueueServiceApi) this.apiProvider.get(), (VirtualQueueRegions) this.vqRegionsProvider.get());
    }
}
