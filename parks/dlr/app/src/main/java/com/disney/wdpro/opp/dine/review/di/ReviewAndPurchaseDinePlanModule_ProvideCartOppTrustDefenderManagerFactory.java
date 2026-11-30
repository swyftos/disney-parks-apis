package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseDinePlanModule_ProvideCartOppTrustDefenderManagerFactory implements e<OppTrustDefenderManager> {
    private final ReviewAndPurchaseDinePlanModule module;
    private final j<OppTrustDefenderManager> oppTrustDefenderManagerProvider;

    private ReviewAndPurchaseDinePlanModule_ProvideCartOppTrustDefenderManagerFactory(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<OppTrustDefenderManager> jVar) {
        this.module = reviewAndPurchaseDinePlanModule;
        this.oppTrustDefenderManagerProvider = jVar;
    }

    public static ReviewAndPurchaseDinePlanModule_ProvideCartOppTrustDefenderManagerFactory create(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, j<OppTrustDefenderManager> jVar) {
        return new ReviewAndPurchaseDinePlanModule_ProvideCartOppTrustDefenderManagerFactory(reviewAndPurchaseDinePlanModule, jVar);
    }

    public static OppTrustDefenderManager provideCartOppTrustDefenderManager(ReviewAndPurchaseDinePlanModule reviewAndPurchaseDinePlanModule, OppTrustDefenderManager oppTrustDefenderManager) {
        return (OppTrustDefenderManager) i.e(reviewAndPurchaseDinePlanModule.provideCartOppTrustDefenderManager(oppTrustDefenderManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppTrustDefenderManager m401get() {
        return provideCartOppTrustDefenderManager(this.module, (OppTrustDefenderManager) this.oppTrustDefenderManagerProvider.get());
    }
}
