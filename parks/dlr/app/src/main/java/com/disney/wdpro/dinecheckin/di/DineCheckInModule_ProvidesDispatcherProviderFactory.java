package com.disney.wdpro.dinecheckin.di;

import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInModule_ProvidesDispatcherProviderFactory implements tk0.e<DispatcherProvider> {
    private final DineCheckInModule module;

    private DineCheckInModule_ProvidesDispatcherProviderFactory(DineCheckInModule dineCheckInModule) {
        this.module = dineCheckInModule;
    }

    public static DineCheckInModule_ProvidesDispatcherProviderFactory create(DineCheckInModule dineCheckInModule) {
        return new DineCheckInModule_ProvidesDispatcherProviderFactory(dineCheckInModule);
    }

    public static DispatcherProvider providesDispatcherProvider(DineCheckInModule dineCheckInModule) {
        return (DispatcherProvider) i.e(dineCheckInModule.providesDispatcherProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DispatcherProvider m117get() {
        return providesDispatcherProvider(this.module);
    }
}
