package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProviderImpl;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvideDineCheckInCopyProviderFactory implements tk0.e<DineCheckInCopyProvider> {
    private final j<DineCheckInCopyProviderImpl> implProvider;
    private final DineCheckInModule module;

    private DineCheckInModule_ProvideDineCheckInCopyProviderFactory(DineCheckInModule dineCheckInModule, j<DineCheckInCopyProviderImpl> jVar) {
        this.module = dineCheckInModule;
        this.implProvider = jVar;
    }

    public static DineCheckInModule_ProvideDineCheckInCopyProviderFactory create(DineCheckInModule dineCheckInModule, j<DineCheckInCopyProviderImpl> jVar) {
        return new DineCheckInModule_ProvideDineCheckInCopyProviderFactory(dineCheckInModule, jVar);
    }

    public static DineCheckInCopyProvider provideDineCheckInCopyProvider(DineCheckInModule dineCheckInModule, DineCheckInCopyProviderImpl dineCheckInCopyProviderImpl) {
        return (DineCheckInCopyProvider) i.e(dineCheckInModule.provideDineCheckInCopyProvider(dineCheckInCopyProviderImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCheckInCopyProvider m103get() {
        return provideDineCheckInCopyProvider(this.module, (DineCheckInCopyProviderImpl) this.implProvider.get());
    }
}
