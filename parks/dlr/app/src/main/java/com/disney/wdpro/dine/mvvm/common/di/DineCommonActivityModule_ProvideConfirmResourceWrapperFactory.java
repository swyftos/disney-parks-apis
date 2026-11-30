package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.ConfirmResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCommonActivityModule_ProvideConfirmResourceWrapperFactory implements e<ConfirmResourceWrapper> {
    private final j<ConfirmResourceWrapperImpl> implProvider;
    private final DineCommonActivityModule module;

    private DineCommonActivityModule_ProvideConfirmResourceWrapperFactory(DineCommonActivityModule dineCommonActivityModule, j<ConfirmResourceWrapperImpl> jVar) {
        this.module = dineCommonActivityModule;
        this.implProvider = jVar;
    }

    public static DineCommonActivityModule_ProvideConfirmResourceWrapperFactory create(DineCommonActivityModule dineCommonActivityModule, j<ConfirmResourceWrapperImpl> jVar) {
        return new DineCommonActivityModule_ProvideConfirmResourceWrapperFactory(dineCommonActivityModule, jVar);
    }

    public static ConfirmResourceWrapper provideConfirmResourceWrapper(DineCommonActivityModule dineCommonActivityModule, ConfirmResourceWrapperImpl confirmResourceWrapperImpl) {
        return (ConfirmResourceWrapper) i.e(dineCommonActivityModule.provideConfirmResourceWrapper(confirmResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfirmResourceWrapper m258get() {
        return provideConfirmResourceWrapper(this.module, (ConfirmResourceWrapperImpl) this.implProvider.get());
    }
}
