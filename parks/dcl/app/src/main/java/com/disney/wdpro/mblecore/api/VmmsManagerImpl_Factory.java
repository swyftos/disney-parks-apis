package com.disney.wdpro.mblecore.api;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class VmmsManagerImpl_Factory implements Factory<VmmsManagerImpl> {
    private final Provider<VmmsApiClient> vmmsApiClientProvider;

    private VmmsManagerImpl_Factory(Provider<VmmsApiClient> vmmsApiClientProvider) {
        this.vmmsApiClientProvider = vmmsApiClientProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VmmsManagerImpl m9793get() {
        return newInstance((VmmsApiClient) this.vmmsApiClientProvider.get());
    }

    public static VmmsManagerImpl_Factory create(Provider<VmmsApiClient> vmmsApiClientProvider) {
        return new VmmsManagerImpl_Factory(vmmsApiClientProvider);
    }

    public static VmmsManagerImpl newInstance(VmmsApiClient vmmsApiClient) {
        return new VmmsManagerImpl(vmmsApiClient);
    }
}
