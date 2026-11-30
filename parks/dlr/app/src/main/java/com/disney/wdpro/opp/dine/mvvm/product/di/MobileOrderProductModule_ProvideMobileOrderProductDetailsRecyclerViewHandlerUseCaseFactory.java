package com.disney.wdpro.opp.dine.mvvm.product.di;

import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderProductModule_ProvideMobileOrderProductDetailsRecyclerViewHandlerUseCaseFactory implements e<MobileOrderProductDetailsRecyclerViewHandlerUseCase> {
    private final j<MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl> implProvider;
    private final MobileOrderProductModule module;

    private MobileOrderProductModule_ProvideMobileOrderProductDetailsRecyclerViewHandlerUseCaseFactory(MobileOrderProductModule mobileOrderProductModule, j<MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl> jVar) {
        this.module = mobileOrderProductModule;
        this.implProvider = jVar;
    }

    public static MobileOrderProductModule_ProvideMobileOrderProductDetailsRecyclerViewHandlerUseCaseFactory create(MobileOrderProductModule mobileOrderProductModule, j<MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl> jVar) {
        return new MobileOrderProductModule_ProvideMobileOrderProductDetailsRecyclerViewHandlerUseCaseFactory(mobileOrderProductModule, jVar);
    }

    public static MobileOrderProductDetailsRecyclerViewHandlerUseCase provideMobileOrderProductDetailsRecyclerViewHandlerUseCase(MobileOrderProductModule mobileOrderProductModule, MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl) {
        return (MobileOrderProductDetailsRecyclerViewHandlerUseCase) i.e(mobileOrderProductModule.provideMobileOrderProductDetailsRecyclerViewHandlerUseCase(mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderProductDetailsRecyclerViewHandlerUseCase m273get() {
        return provideMobileOrderProductDetailsRecyclerViewHandlerUseCase(this.module, (MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl) this.implProvider.get());
    }
}
