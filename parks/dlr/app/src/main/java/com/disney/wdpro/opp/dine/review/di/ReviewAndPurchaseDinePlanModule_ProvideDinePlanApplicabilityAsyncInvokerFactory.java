package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvoker;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.DinePlanApplicabilityAsyncInvokerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseDinePlanModule_ProvideDinePlanApplicabilityAsyncInvokerFactory implements e<DinePlanApplicabilityAsyncInvoker> {
    private final j<DinePlanApplicabilityAsyncInvokerImpl> implProvider;
    private final ReviewAndPurchaseDinePlanModule module;

    private ReviewAndPurchaseDinePlanModule_ProvideDinePlanApplicabilityAsyncInvokerFactory(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<DinePlanApplicabilityAsyncInvokerImpl> jVar) {
        this.module = reviewAndPurchaseDinePlanModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseDinePlanModule_ProvideDinePlanApplicabilityAsyncInvokerFactory create(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<DinePlanApplicabilityAsyncInvokerImpl> jVar) {
        return new ReviewAndPurchaseDinePlanModule_ProvideDinePlanApplicabilityAsyncInvokerFactory(reviewAndPurchaseDinePlanModule, jVar);
    }

    public static DinePlanApplicabilityAsyncInvoker provideDinePlanApplicabilityAsyncInvoker(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, DinePlanApplicabilityAsyncInvokerImpl dinePlanApplicabilityAsyncInvokerImpl) {
        return (DinePlanApplicabilityAsyncInvoker) i.e(reviewAndPurchaseDinePlanModule.provideDinePlanApplicabilityAsyncInvoker(dinePlanApplicabilityAsyncInvokerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlanApplicabilityAsyncInvoker m403get() {
        return provideDinePlanApplicabilityAsyncInvoker(this.module, (DinePlanApplicabilityAsyncInvokerImpl) this.implProvider.get());
    }
}
