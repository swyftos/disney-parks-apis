package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApi;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideInventoryCheckApiFactory implements e<InventoryCheckApi> {
    private final j<InventoryCheckApiImpl> implProvider;
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideInventoryCheckApiFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<InventoryCheckApiImpl> jVar) {
        this.module = reviewAndPurchaseModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseModule_ProvideInventoryCheckApiFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<InventoryCheckApiImpl> jVar) {
        return new ReviewAndPurchaseModule_ProvideInventoryCheckApiFactory(reviewAndPurchaseModule, jVar);
    }

    public static InventoryCheckApi provideInventoryCheckApi(ReviewAndPurchaseModule reviewAndPurchaseModule, InventoryCheckApiImpl inventoryCheckApiImpl) {
        return (InventoryCheckApi) i.e(reviewAndPurchaseModule.provideInventoryCheckApi(inventoryCheckApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckApi m407get() {
        return provideInventoryCheckApi(this.module, (InventoryCheckApiImpl) this.implProvider.get());
    }
}
