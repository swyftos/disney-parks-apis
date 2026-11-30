package com.disney.wdpro.opp.dine.mvvm.promo.di;

import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.FetchPromotionsUseCase;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.MobileOrderPromotionsUseCases;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderPromotionsModule_ProvideMobileOrderPromotionsUseCasesFactory implements e<MobileOrderPromotionsUseCases> {
    private final j<FetchPromotionsUseCase> fetchPromotionsUseCaseProvider;
    private final MobileOrderPromotionsModule module;

    private MobileOrderPromotionsModule_ProvideMobileOrderPromotionsUseCasesFactory(MobileOrderPromotionsModule mobileOrderPromotionsModule, j<FetchPromotionsUseCase> jVar) {
        this.module = mobileOrderPromotionsModule;
        this.fetchPromotionsUseCaseProvider = jVar;
    }

    public static MobileOrderPromotionsModule_ProvideMobileOrderPromotionsUseCasesFactory create(MobileOrderPromotionsModule mobileOrderPromotionsModule, j<FetchPromotionsUseCase> jVar) {
        return new MobileOrderPromotionsModule_ProvideMobileOrderPromotionsUseCasesFactory(mobileOrderPromotionsModule, jVar);
    }

    public static MobileOrderPromotionsUseCases provideMobileOrderPromotionsUseCases(MobileOrderPromotionsModule mobileOrderPromotionsModule, FetchPromotionsUseCase fetchPromotionsUseCase) {
        return (MobileOrderPromotionsUseCases) i.e(mobileOrderPromotionsModule.provideMobileOrderPromotionsUseCases(fetchPromotionsUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderPromotionsUseCases m285get() {
        return provideMobileOrderPromotionsUseCases(this.module, (FetchPromotionsUseCase) this.fetchPromotionsUseCaseProvider.get());
    }
}
