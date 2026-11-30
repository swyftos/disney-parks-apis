package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.api.VmmsApiClient;
import com.disney.wdpro.mblecore.api.VmmsApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvideVmmsApiClientFactory implements e<VmmsApiClient> {
    private final j<VmmsApiClientImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideVmmsApiClientFactory(MbleCoreModule mbleCoreModule, j<VmmsApiClientImpl> jVar) {
        this.module = mbleCoreModule;
        this.implProvider = jVar;
    }

    public static MbleCoreModule_ProvideVmmsApiClientFactory create(MbleCoreModule mbleCoreModule, j<VmmsApiClientImpl> jVar) {
        return new MbleCoreModule_ProvideVmmsApiClientFactory(mbleCoreModule, jVar);
    }

    public static VmmsApiClient provideVmmsApiClient(MbleCoreModule mbleCoreModule, VmmsApiClientImpl vmmsApiClientImpl) {
        return (VmmsApiClient) i.e(mbleCoreModule.provideVmmsApiClient(vmmsApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VmmsApiClient m54get() {
        return provideVmmsApiClient(this.module, (VmmsApiClientImpl) this.implProvider.get());
    }
}
