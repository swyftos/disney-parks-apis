package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionResourceWrapper;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCommonActivityModule_ProvideConflictResourceWrapperFactory implements e<ConflictResolutionResourceWrapper> {
    private final j<ConflictResolutionResourceWrapperImpl> implProvider;
    private final DineCommonActivityModule module;

    private DineCommonActivityModule_ProvideConflictResourceWrapperFactory(DineCommonActivityModule dineCommonActivityModule, j<ConflictResolutionResourceWrapperImpl> jVar) {
        this.module = dineCommonActivityModule;
        this.implProvider = jVar;
    }

    public static DineCommonActivityModule_ProvideConflictResourceWrapperFactory create(DineCommonActivityModule dineCommonActivityModule, j<ConflictResolutionResourceWrapperImpl> jVar) {
        return new DineCommonActivityModule_ProvideConflictResourceWrapperFactory(dineCommonActivityModule, jVar);
    }

    public static ConflictResolutionResourceWrapper provideConflictResourceWrapper(DineCommonActivityModule dineCommonActivityModule, ConflictResolutionResourceWrapperImpl conflictResolutionResourceWrapperImpl) {
        return (ConflictResolutionResourceWrapper) i.e(dineCommonActivityModule.provideConflictResourceWrapper(conflictResolutionResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictResolutionResourceWrapper m259get() {
        return provideConflictResourceWrapper(this.module, (ConflictResolutionResourceWrapperImpl) this.implProvider.get());
    }
}
