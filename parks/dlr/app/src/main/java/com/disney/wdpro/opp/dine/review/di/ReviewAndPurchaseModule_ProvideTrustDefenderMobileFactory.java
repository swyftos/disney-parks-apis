package com.disney.wdpro.opp.dine.review.di;

import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideTrustDefenderMobileFactory implements e<TrustDefenderMobile> {
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideTrustDefenderMobileFactory(ReviewAndPurchaseModule reviewAndPurchaseModule) {
        this.module = reviewAndPurchaseModule;
    }

    public static ReviewAndPurchaseModule_ProvideTrustDefenderMobileFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule) {
        return new ReviewAndPurchaseModule_ProvideTrustDefenderMobileFactory(reviewAndPurchaseModule);
    }

    public static TrustDefenderMobile provideTrustDefenderMobile(ReviewAndPurchaseModule reviewAndPurchaseModule) {
        return (TrustDefenderMobile) i.e(reviewAndPurchaseModule.provideTrustDefenderMobile());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TrustDefenderMobile m417get() {
        return provideTrustDefenderMobile(this.module);
    }
}
