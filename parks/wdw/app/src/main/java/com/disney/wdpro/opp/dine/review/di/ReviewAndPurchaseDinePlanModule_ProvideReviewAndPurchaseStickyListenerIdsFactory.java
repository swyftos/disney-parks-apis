package com.disney.wdpro.opp.dine.review.di;

import java.util.Set;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes15.dex */
public final class ReviewAndPurchaseDinePlanModule_ProvideReviewAndPurchaseStickyListenerIdsFactory implements e<Set<String>> {
    private final ReviewAndPurchaseDinePlanModule module;

    private ReviewAndPurchaseDinePlanModule_ProvideReviewAndPurchaseStickyListenerIdsFactory(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule) {
        this.module = reviewAndPurchaseDinePlanModule;
    }

    public static ReviewAndPurchaseDinePlanModule_ProvideReviewAndPurchaseStickyListenerIdsFactory create(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule) {
        return new ReviewAndPurchaseDinePlanModule_ProvideReviewAndPurchaseStickyListenerIdsFactory(reviewAndPurchaseDinePlanModule);
    }

    public static Set<String> provideReviewAndPurchaseStickyListenerIds(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule) {
        return (Set) i.e(reviewAndPurchaseDinePlanModule.provideReviewAndPurchaseStickyListenerIds());
    }

    public Set<String> get() {
        return provideReviewAndPurchaseStickyListenerIds(this.module);
    }
}
