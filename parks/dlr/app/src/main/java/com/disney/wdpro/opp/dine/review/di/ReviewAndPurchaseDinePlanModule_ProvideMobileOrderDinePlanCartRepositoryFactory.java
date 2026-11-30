package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseDinePlanModule_ProvideMobileOrderDinePlanCartRepositoryFactory implements e<MobileOrderDinePlanCartRepository> {
    private final j<MobileOrderDinePlanCartRepositoryImpl> implProvider;
    private final ReviewAndPurchaseDinePlanModule module;

    private ReviewAndPurchaseDinePlanModule_ProvideMobileOrderDinePlanCartRepositoryFactory(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<MobileOrderDinePlanCartRepositoryImpl> jVar) {
        this.module = reviewAndPurchaseDinePlanModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseDinePlanModule_ProvideMobileOrderDinePlanCartRepositoryFactory create(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<MobileOrderDinePlanCartRepositoryImpl> jVar) {
        return new ReviewAndPurchaseDinePlanModule_ProvideMobileOrderDinePlanCartRepositoryFactory(reviewAndPurchaseDinePlanModule, jVar);
    }

    public static MobileOrderDinePlanCartRepository provideMobileOrderDinePlanCartRepository(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, MobileOrderDinePlanCartRepositoryImpl mobileOrderDinePlanCartRepositoryImpl) {
        return (MobileOrderDinePlanCartRepository) i.e(reviewAndPurchaseDinePlanModule.provideMobileOrderDinePlanCartRepository(mobileOrderDinePlanCartRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDinePlanCartRepository m404get() {
        return provideMobileOrderDinePlanCartRepository(this.module, (MobileOrderDinePlanCartRepositoryImpl) this.implProvider.get());
    }
}
