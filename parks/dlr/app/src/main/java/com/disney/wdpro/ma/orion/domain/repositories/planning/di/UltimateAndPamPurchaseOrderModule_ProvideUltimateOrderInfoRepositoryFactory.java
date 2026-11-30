package com.disney.wdpro.ma.orion.domain.repositories.planning.di;

import com.disney.wdpro.ma.orion.domain.repositories.planning.UltimateAndPamPurchaseOrdersCheckoutUseCase;
import com.disney.wdpro.ma.orion.domain.repositories.planning.UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class UltimateAndPamPurchaseOrderModule_ProvideUltimateOrderInfoRepositoryFactory implements e<UltimateAndPamPurchaseOrdersCheckoutUseCase> {
    private final UltimateAndPamPurchaseOrderModule module;
    private final j<UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl> orionOrderInformationRepositoryImplProvider;

    private UltimateAndPamPurchaseOrderModule_ProvideUltimateOrderInfoRepositoryFactory(UltimateAndPamPurchaseOrderModule ultimateAndPamPurchaseOrderModule, j<UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl> jVar) {
        this.module = ultimateAndPamPurchaseOrderModule;
        this.orionOrderInformationRepositoryImplProvider = jVar;
    }

    public static UltimateAndPamPurchaseOrderModule_ProvideUltimateOrderInfoRepositoryFactory create(UltimateAndPamPurchaseOrderModule ultimateAndPamPurchaseOrderModule, j<UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl> jVar) {
        return new UltimateAndPamPurchaseOrderModule_ProvideUltimateOrderInfoRepositoryFactory(ultimateAndPamPurchaseOrderModule, jVar);
    }

    public static UltimateAndPamPurchaseOrdersCheckoutUseCase provideUltimateOrderInfoRepository(UltimateAndPamPurchaseOrderModule ultimateAndPamPurchaseOrderModule, UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl) {
        return (UltimateAndPamPurchaseOrdersCheckoutUseCase) i.e(ultimateAndPamPurchaseOrderModule.provideUltimateOrderInfoRepository(ultimateAndPamPurchaseOrdersCheckoutUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UltimateAndPamPurchaseOrdersCheckoutUseCase m80get() {
        return provideUltimateOrderInfoRepository(this.module, (UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl) this.orionOrderInformationRepositoryImplProvider.get());
    }
}
