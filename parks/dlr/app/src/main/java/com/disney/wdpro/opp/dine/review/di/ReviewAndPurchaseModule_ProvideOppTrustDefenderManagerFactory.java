package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ReviewAndPurchaseModule_ProvideOppTrustDefenderManagerFactory implements e<OppTrustDefenderManager> {
    private final j<OppTrustDefenderManagerImpl> implProvider;
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideOppTrustDefenderManagerFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<OppTrustDefenderManagerImpl> jVar) {
        this.module = reviewAndPurchaseModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseModule_ProvideOppTrustDefenderManagerFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<OppTrustDefenderManagerImpl> jVar) {
        return new ReviewAndPurchaseModule_ProvideOppTrustDefenderManagerFactory(reviewAndPurchaseModule, jVar);
    }

    public static OppTrustDefenderManager provideOppTrustDefenderManager(ReviewAndPurchaseModule reviewAndPurchaseModule, OppTrustDefenderManagerImpl oppTrustDefenderManagerImpl) {
        return (OppTrustDefenderManager) i.e(reviewAndPurchaseModule.provideOppTrustDefenderManager(oppTrustDefenderManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppTrustDefenderManager m414get() {
        return provideOppTrustDefenderManager(this.module, (OppTrustDefenderManagerImpl) this.implProvider.get());
    }
}
