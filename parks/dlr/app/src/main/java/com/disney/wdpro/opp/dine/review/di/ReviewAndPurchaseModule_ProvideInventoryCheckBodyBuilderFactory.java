package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryBodyBuilder;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideInventoryCheckBodyBuilderFactory implements e<InventoryBodyBuilder> {
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideInventoryCheckBodyBuilderFactory(ReviewAndPurchaseModule reviewAndPurchaseModule) {
        this.module = reviewAndPurchaseModule;
    }

    public static ReviewAndPurchaseModule_ProvideInventoryCheckBodyBuilderFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule) {
        return new ReviewAndPurchaseModule_ProvideInventoryCheckBodyBuilderFactory(reviewAndPurchaseModule);
    }

    public static InventoryBodyBuilder provideInventoryCheckBodyBuilder(ReviewAndPurchaseModule reviewAndPurchaseModule) {
        return (InventoryBodyBuilder) i.e(reviewAndPurchaseModule.provideInventoryCheckBodyBuilder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryBodyBuilder m408get() {
        return provideInventoryCheckBodyBuilder(this.module);
    }
}
