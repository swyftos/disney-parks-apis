package com.disney.wdpro.mblecore.api;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class VmmsManagerImpl_Factory implements e<VmmsManagerImpl> {
    private final j<VmmsApiClient> vmmsApiClientProvider;

    private VmmsManagerImpl_Factory(j<VmmsApiClient> jVar) {
        this.vmmsApiClientProvider = jVar;
    }

    public static VmmsManagerImpl_Factory create(j<VmmsApiClient> jVar) {
        return new VmmsManagerImpl_Factory(jVar);
    }

    public static VmmsManagerImpl newInstance(VmmsApiClient vmmsApiClient) {
        return new VmmsManagerImpl(vmmsApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VmmsManagerImpl m41get() {
        return newInstance((VmmsApiClient) this.vmmsApiClientProvider.get());
    }
}
