package com.disney.wdpro.opp.dine.mvvm.product.di;

import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailUseCases;
import com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderProductModule_ProvideProductDetailUseCasesFactory implements e<MobileOrderProductDetailUseCases> {
    private final MobileOrderProductModule module;
    private final j<MobileOrderProductDetailsRecyclerViewHandlerUseCase> recyclerViewHandlerUseCaseProvider;

    private MobileOrderProductModule_ProvideProductDetailUseCasesFactory(MobileOrderProductModule mobileOrderProductModule, j<MobileOrderProductDetailsRecyclerViewHandlerUseCase> jVar) {
        this.module = mobileOrderProductModule;
        this.recyclerViewHandlerUseCaseProvider = jVar;
    }

    public static MobileOrderProductModule_ProvideProductDetailUseCasesFactory create(MobileOrderProductModule mobileOrderProductModule, j<MobileOrderProductDetailsRecyclerViewHandlerUseCase> jVar) {
        return new MobileOrderProductModule_ProvideProductDetailUseCasesFactory(mobileOrderProductModule, jVar);
    }

    public static MobileOrderProductDetailUseCases provideProductDetailUseCases(MobileOrderProductModule mobileOrderProductModule, MobileOrderProductDetailsRecyclerViewHandlerUseCase mobileOrderProductDetailsRecyclerViewHandlerUseCase) {
        return (MobileOrderProductDetailUseCases) i.e(mobileOrderProductModule.provideProductDetailUseCases(mobileOrderProductDetailsRecyclerViewHandlerUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderProductDetailUseCases m275get() {
        return provideProductDetailUseCases(this.module, (MobileOrderProductDetailsRecyclerViewHandlerUseCase) this.recyclerViewHandlerUseCaseProvider.get());
    }
}
