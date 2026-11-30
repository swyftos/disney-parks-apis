package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideInventoryCheckRepositoryFactory implements e<InventoryCheckRepository> {
    private final j<InventoryCheckRepositoryImpl> implProvider;
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideInventoryCheckRepositoryFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<InventoryCheckRepositoryImpl> jVar) {
        this.module = reviewAndPurchaseModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseModule_ProvideInventoryCheckRepositoryFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<InventoryCheckRepositoryImpl> jVar) {
        return new ReviewAndPurchaseModule_ProvideInventoryCheckRepositoryFactory(reviewAndPurchaseModule, jVar);
    }

    public static InventoryCheckRepository provideInventoryCheckRepository(ReviewAndPurchaseModule reviewAndPurchaseModule, InventoryCheckRepositoryImpl inventoryCheckRepositoryImpl) {
        return (InventoryCheckRepository) i.e(reviewAndPurchaseModule.provideInventoryCheckRepository(inventoryCheckRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckRepository m409get() {
        return provideInventoryCheckRepository(this.module, (InventoryCheckRepositoryImpl) this.implProvider.get());
    }
}
