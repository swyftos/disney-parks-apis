package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.api.VmmsApiClient;
import com.disney.wdpro.mblecore.api.VmmsApiClientImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MbleCoreModule_ProvideVmmsApiClientFactory implements Factory<VmmsApiClient> {
    private final Provider<VmmsApiClientImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideVmmsApiClientFactory(MbleCoreModule module, Provider<VmmsApiClientImpl> implProvider) {
        this.module = module;
        this.implProvider = implProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VmmsApiClient m9805get() {
        return provideVmmsApiClient(this.module, (VmmsApiClientImpl) this.implProvider.get());
    }

    public static MbleCoreModule_ProvideVmmsApiClientFactory create(MbleCoreModule module, Provider<VmmsApiClientImpl> implProvider) {
        return new MbleCoreModule_ProvideVmmsApiClientFactory(module, implProvider);
    }

    public static VmmsApiClient provideVmmsApiClient(MbleCoreModule instance, VmmsApiClientImpl impl) {
        return (VmmsApiClient) Preconditions.checkNotNullFromProvides(instance.provideVmmsApiClient(impl));
    }
}
