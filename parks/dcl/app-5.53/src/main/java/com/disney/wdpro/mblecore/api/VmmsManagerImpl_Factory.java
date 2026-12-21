package com.disney.wdpro.mblecore.api;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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
