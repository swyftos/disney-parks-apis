package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.resources.SpecialRequestResourceWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public SpecialRequestResourceWrapper m325get() {
        return provideSpecialRequestResourceWrapper(this.module, (SpecialRequestResourceWrapperImpl) this.implProvider.get());
    }
}
