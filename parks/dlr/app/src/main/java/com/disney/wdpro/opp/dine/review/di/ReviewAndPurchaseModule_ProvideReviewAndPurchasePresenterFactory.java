package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenter;
import com.disney.wdpro.opp.dine.review.ReviewAndPurchasePresenterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideReviewAndPurchasePresenterFactory implements e<ReviewAndPurchasePresenter> {
    private final j<ReviewAndPurchasePresenterImpl> implProvider;
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideReviewAndPurchasePresenterFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<ReviewAndPurchasePresenterImpl> jVar) {
        this.module = reviewAndPurchaseModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseModule_ProvideReviewAndPurchasePresenterFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<ReviewAndPurchasePresenterImpl> jVar) {
        return new ReviewAndPurchaseModule_ProvideReviewAndPurchasePresenterFactory(reviewAndPurchaseModule, jVar);
    }

    public static ReviewAndPurchasePresenter provideReviewAndPurchasePresenter(ReviewAndPurchaseModule reviewAndPurchaseModule, ReviewAndPurchasePresenterImpl reviewAndPurchasePresenterImpl) {
        return (ReviewAndPurchasePresenter) i.e(reviewAndPurchaseModule.provideReviewAndPurchasePresenter(reviewAndPurchasePresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAndPurchasePresenter m416get() {
        return provideReviewAndPurchasePresenter(this.module, (ReviewAndPurchasePresenterImpl) this.implProvider.get());
    }
}
