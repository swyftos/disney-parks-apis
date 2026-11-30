package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApi;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseDinePlanModule_ProvideApplicabilityApiFactory implements e<ApplicabilityApi> {
    private final j<ApplicabilityApiImpl> implProvider;
    private final ReviewAndPurchaseDinePlanModule module;

    private ReviewAndPurchaseDinePlanModule_ProvideApplicabilityApiFactory(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<ApplicabilityApiImpl> jVar) {
        this.module = reviewAndPurchaseDinePlanModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseDinePlanModule_ProvideApplicabilityApiFactory create(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<ApplicabilityApiImpl> jVar) {
        return new ReviewAndPurchaseDinePlanModule_ProvideApplicabilityApiFactory(reviewAndPurchaseDinePlanModule, jVar);
    }

    public static ApplicabilityApi provideApplicabilityApi(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, ApplicabilityApiImpl applicabilityApiImpl) {
        return (ApplicabilityApi) i.e(reviewAndPurchaseDinePlanModule.provideApplicabilityApi(applicabilityApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ApplicabilityApi m399get() {
        return provideApplicabilityApi(this.module, (ApplicabilityApiImpl) this.implProvider.get());
    }
}
