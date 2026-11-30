package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCommonActivityModule_ProvideSpecialRequestResourceWrapperFactory implements e<SpecialRequestResourceWrapper> {
    private final j<SpecialRequestResourceWrapperImpl> implProvider;
    private final DineCommonActivityModule module;

    private DineCommonActivityModule_ProvideSpecialRequestResourceWrapperFactory(DineCommonActivityModule dineCommonActivityModule, j<SpecialRequestResourceWrapperImpl> jVar) {
        this.module = dineCommonActivityModule;
        this.implProvider = jVar;
    }

    public static DineCommonActivityModule_ProvideSpecialRequestResourceWrapperFactory create(DineCommonActivityModule dineCommonActivityModule, j<SpecialRequestResourceWrapperImpl> jVar) {
        return new DineCommonActivityModule_ProvideSpecialRequestResourceWrapperFactory(dineCommonActivityModule, jVar);
    }

    public static SpecialRequestResourceWrapper provideSpecialRequestResourceWrapper(DineCommonActivityModule dineCommonActivityModule, SpecialRequestResourceWrapperImpl specialRequestResourceWrapperImpl) {
        return (SpecialRequestResourceWrapper) i.e(dineCommonActivityModule.provideSpecialRequestResourceWrapper(specialRequestResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestResourceWrapper m262get() {
        return provideSpecialRequestResourceWrapper(this.module, (SpecialRequestResourceWrapperImpl) this.implProvider.get());
    }
}
