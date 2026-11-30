package com.disney.wdpro.dine.mvvm.common.di;

import com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapper;
import com.disney.wdpro.dine.mvvm.assistance.resources.CallForAssistanceResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCommonActivityModule_ProvideCallForAssistanceResourceWrapperFactory implements e<CallForAssistanceResourceWrapper> {
    private final j<CallForAssistanceResourceWrapperImpl> implProvider;
    private final DineCommonActivityModule module;

    private DineCommonActivityModule_ProvideCallForAssistanceResourceWrapperFactory(DineCommonActivityModule dineCommonActivityModule, j<CallForAssistanceResourceWrapperImpl> jVar) {
        this.module = dineCommonActivityModule;
        this.implProvider = jVar;
    }

    public static DineCommonActivityModule_ProvideCallForAssistanceResourceWrapperFactory create(DineCommonActivityModule dineCommonActivityModule, j<CallForAssistanceResourceWrapperImpl> jVar) {
        return new DineCommonActivityModule_ProvideCallForAssistanceResourceWrapperFactory(dineCommonActivityModule, jVar);
    }

    public static CallForAssistanceResourceWrapper provideCallForAssistanceResourceWrapper(DineCommonActivityModule dineCommonActivityModule, CallForAssistanceResourceWrapperImpl callForAssistanceResourceWrapperImpl) {
        return (CallForAssistanceResourceWrapper) i.e(dineCommonActivityModule.provideCallForAssistanceResourceWrapper(callForAssistanceResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CallForAssistanceResourceWrapper m257get() {
        return provideCallForAssistanceResourceWrapper(this.module, (CallForAssistanceResourceWrapperImpl) this.implProvider.get());
    }
}
