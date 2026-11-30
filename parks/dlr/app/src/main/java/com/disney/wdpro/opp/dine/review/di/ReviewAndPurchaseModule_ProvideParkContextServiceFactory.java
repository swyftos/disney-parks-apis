package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.analytics.ParkContextServiceImpl;
import jp.c;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideParkContextServiceFactory implements e<c> {
    private final j<ParkContextServiceImpl> implProvider;
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideParkContextServiceFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<ParkContextServiceImpl> jVar) {
        this.module = reviewAndPurchaseModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseModule_ProvideParkContextServiceFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<ParkContextServiceImpl> jVar) {
        return new ReviewAndPurchaseModule_ProvideParkContextServiceFactory(reviewAndPurchaseModule, jVar);
    }

    public static c provideParkContextService(ReviewAndPurchaseModule reviewAndPurchaseModule, ParkContextServiceImpl parkContextServiceImpl) {
        return (c) i.e(reviewAndPurchaseModule.provideParkContextService(parkContextServiceImpl));
    }

    public c get() {
        return provideParkContextService(this.module, (ParkContextServiceImpl) this.implProvider.get());
    }
}
