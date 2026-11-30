package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClient;
import com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClientImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideWalkUpApiClientFactory implements tk0.e<WalkUpApiClient> {
    private final j<WalkUpApiClientImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideWalkUpApiClientFactory(DineCheckInModule dineCheckInModule, j<WalkUpApiClientImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvideWalkUpApiClientFactory create(DineCheckInModule dineCheckInModule, j<WalkUpApiClientImpl> jVar) {
        return new DineCheckInModule_ProvideWalkUpApiClientFactory(dineCheckInModule, jVar);
    }

    public static WalkUpApiClient provideWalkUpApiClient(DineCheckInModule dineCheckInModule, WalkUpApiClientImpl walkUpApiClientImpl) {
        return (WalkUpApiClient) i.e(dineCheckInModule.provideWalkUpApiClient(walkUpApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpApiClient m111get() {
        return provideWalkUpApiClient(this.module, (WalkUpApiClientImpl) this.implProvider.get());
    }
}
