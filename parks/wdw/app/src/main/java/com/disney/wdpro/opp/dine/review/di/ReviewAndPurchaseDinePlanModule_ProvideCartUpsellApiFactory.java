package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApiImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class ReviewAndPurchaseDinePlanModule_ProvideCartUpsellApiFactory implements e<CartUpsellApi> {
    private final j<CartUpsellApiImpl> implProvider;
    private final ReviewAndPurchaseDinePlanModule module;

    private ReviewAndPurchaseDinePlanModule_ProvideCartUpsellApiFactory(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<CartUpsellApiImpl> jVar) {
        this.module = reviewAndPurchaseDinePlanModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseDinePlanModule_ProvideCartUpsellApiFactory create(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<CartUpsellApiImpl> jVar) {
        return new ReviewAndPurchaseDinePlanModule_ProvideCartUpsellApiFactory(reviewAndPurchaseDinePlanModule, jVar);
    }

    public static CartUpsellApi provideCartUpsellApi(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, CartUpsellApiImpl cartUpsellApiImpl) {
        return (CartUpsellApi) i.e(reviewAndPurchaseDinePlanModule.provideCartUpsellApi(cartUpsellApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CartUpsellApi m402get() {
        return provideCartUpsellApi(this.module, (CartUpsellApiImpl) this.implProvider.get());
    }
}
