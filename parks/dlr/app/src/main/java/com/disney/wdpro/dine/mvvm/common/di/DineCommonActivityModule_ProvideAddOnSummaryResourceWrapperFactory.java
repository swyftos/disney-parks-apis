package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSummaryResourceWrapperImpl;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryResourceWrapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCommonActivityModule_ProvideAddOnSummaryResourceWrapperFactory implements e<AddOnSummaryResourceWrapper> {
    private final j<AddOnSummaryResourceWrapperImpl> implProvider;
    private final DineCommonActivityModule module;

    private DineCommonActivityModule_ProvideAddOnSummaryResourceWrapperFactory(DineCommonActivityModule dineCommonActivityModule, j<AddOnSummaryResourceWrapperImpl> jVar) {
        this.module = dineCommonActivityModule;
        this.implProvider = jVar;
    }

    public static DineCommonActivityModule_ProvideAddOnSummaryResourceWrapperFactory create(DineCommonActivityModule dineCommonActivityModule, j<AddOnSummaryResourceWrapperImpl> jVar) {
        return new DineCommonActivityModule_ProvideAddOnSummaryResourceWrapperFactory(dineCommonActivityModule, jVar);
    }

    public static AddOnSummaryResourceWrapper provideAddOnSummaryResourceWrapper(DineCommonActivityModule dineCommonActivityModule, AddOnSummaryResourceWrapperImpl addOnSummaryResourceWrapperImpl) {
        return (AddOnSummaryResourceWrapper) i.e(dineCommonActivityModule.provideAddOnSummaryResourceWrapper(addOnSummaryResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryResourceWrapper m256get() {
        return provideAddOnSummaryResourceWrapper(this.module, (AddOnSummaryResourceWrapperImpl) this.implProvider.get());
    }
}
