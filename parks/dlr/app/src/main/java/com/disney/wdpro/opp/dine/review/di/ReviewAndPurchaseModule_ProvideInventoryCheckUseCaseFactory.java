package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCase;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.InventoryCheckUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideInventoryCheckUseCaseFactory implements e<InventoryCheckUseCase> {
    private final j<InventoryCheckUseCaseImpl> inventoryCheckUseCaseProvider;
    private final ReviewAndPurchaseModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private ReviewAndPurchaseModule_ProvideInventoryCheckUseCaseFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<ProxyFactory> jVar, j<InventoryCheckUseCaseImpl> jVar2) {
        this.module = reviewAndPurchaseModule;
        this.proxyFactoryProvider = jVar;
        this.inventoryCheckUseCaseProvider = jVar2;
    }

    public static ReviewAndPurchaseModule_ProvideInventoryCheckUseCaseFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<ProxyFactory> jVar, j<InventoryCheckUseCaseImpl> jVar2) {
        return new ReviewAndPurchaseModule_ProvideInventoryCheckUseCaseFactory(reviewAndPurchaseModule, jVar, jVar2);
    }

    public static InventoryCheckUseCase provideInventoryCheckUseCase(ReviewAndPurchaseModule reviewAndPurchaseModule, ProxyFactory proxyFactory, InventoryCheckUseCaseImpl inventoryCheckUseCaseImpl) {
        return (InventoryCheckUseCase) i.e(reviewAndPurchaseModule.provideInventoryCheckUseCase(proxyFactory, inventoryCheckUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckUseCase m410get() {
        return provideInventoryCheckUseCase(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (InventoryCheckUseCaseImpl) this.inventoryCheckUseCaseProvider.get());
    }
}
