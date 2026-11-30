package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseDinePlanModule_ProvideBaseCartRepositoryFactory implements e<MobileOrderBaseCartRepository> {
    private final j<MobileOrderDinePlanCartRepositoryImpl> implProvider;
    private final ReviewAndPurchaseDinePlanModule module;

    private ReviewAndPurchaseDinePlanModule_ProvideBaseCartRepositoryFactory(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<MobileOrderDinePlanCartRepositoryImpl> jVar) {
        this.module = reviewAndPurchaseDinePlanModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseDinePlanModule_ProvideBaseCartRepositoryFactory create(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<MobileOrderDinePlanCartRepositoryImpl> jVar) {
        return new ReviewAndPurchaseDinePlanModule_ProvideBaseCartRepositoryFactory(reviewAndPurchaseDinePlanModule, jVar);
    }

    public static MobileOrderBaseCartRepository provideBaseCartRepository(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, MobileOrderDinePlanCartRepositoryImpl mobileOrderDinePlanCartRepositoryImpl) {
        return (MobileOrderBaseCartRepository) i.e(reviewAndPurchaseDinePlanModule.provideBaseCartRepository(mobileOrderDinePlanCartRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderBaseCartRepository m400get() {
        return provideBaseCartRepository(this.module, (MobileOrderDinePlanCartRepositoryImpl) this.implProvider.get());
    }
}
