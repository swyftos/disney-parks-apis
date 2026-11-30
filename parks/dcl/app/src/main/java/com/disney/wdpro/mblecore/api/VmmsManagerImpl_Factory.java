package com.disney.wdpro.mblecore.api;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class VmmsManagerImpl_Factory implements Factory<VmmsManagerImpl> {
    private final Provider<VmmsApiClient> vmmsApiClientProvider;

    private VmmsManagerImpl_Factory(Provider<VmmsApiClient> vmmsApiClientProvider) {
        this.vmmsApiClientProvider = vmmsApiClientProvider;
    }

    @Override // javax.inject.Provider
    public VmmsManagerImpl get() {
        return newInstance(this.vmmsApiClientProvider.get());
    }

    public static VmmsManagerImpl_Factory create(Provider<VmmsApiClient> vmmsApiClientProvider) {
        return new VmmsManagerImpl_Factory(vmmsApiClientProvider);
    }

    public static VmmsManagerImpl newInstance(VmmsApiClient vmmsApiClient) {
        return new VmmsManagerImpl(vmmsApiClient);
    }
}
