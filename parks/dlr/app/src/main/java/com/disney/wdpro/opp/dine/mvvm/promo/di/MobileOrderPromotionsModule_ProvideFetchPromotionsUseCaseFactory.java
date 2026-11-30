package com.disney.wdpro.opp.dine.mvvm.promo.di;

import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.FetchPromotionsUseCase;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.FetchPromotionsUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderPromotionsModule_ProvideFetchPromotionsUseCaseFactory implements e<FetchPromotionsUseCase> {
    private final j<FetchPromotionsUseCaseImpl> implProvider;
    private final MobileOrderPromotionsModule module;

    private MobileOrderPromotionsModule_ProvideFetchPromotionsUseCaseFactory(MobileOrderPromotionsModule mobileOrderPromotionsModule, j<FetchPromotionsUseCaseImpl> jVar) {
        this.module = mobileOrderPromotionsModule;
        this.implProvider = jVar;
    }

    public static MobileOrderPromotionsModule_ProvideFetchPromotionsUseCaseFactory create(MobileOrderPromotionsModule mobileOrderPromotionsModule, j<FetchPromotionsUseCaseImpl> jVar) {
        return new MobileOrderPromotionsModule_ProvideFetchPromotionsUseCaseFactory(mobileOrderPromotionsModule, jVar);
    }

    public static FetchPromotionsUseCase provideFetchPromotionsUseCase(MobileOrderPromotionsModule mobileOrderPromotionsModule, FetchPromotionsUseCaseImpl fetchPromotionsUseCaseImpl) {
        return (FetchPromotionsUseCase) i.e(mobileOrderPromotionsModule.provideFetchPromotionsUseCase(fetchPromotionsUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FetchPromotionsUseCase m284get() {
        return provideFetchPromotionsUseCase(this.module, (FetchPromotionsUseCaseImpl) this.implProvider.get());
    }
}
