package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProvider;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final tk0.j<RecommenderPostPurchaseCardsModuleProvider> postPurchaseProvider;

    private d(tk0.j<com.disney.wdpro.park.analytics.f> jVar, tk0.j<RecommenderPostPurchaseCardsModuleProvider> jVar2) {
        this.analyticsUtilProvider = jVar;
        this.postPurchaseProvider = jVar2;
    }

    public static d a(tk0.j<com.disney.wdpro.park.analytics.f> jVar, tk0.j<RecommenderPostPurchaseCardsModuleProvider> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(com.disney.wdpro.park.analytics.f fVar, RecommenderPostPurchaseCardsModuleProvider recommenderPostPurchaseCardsModuleProvider) {
        return new c(fVar, recommenderPostPurchaseCardsModuleProvider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (RecommenderPostPurchaseCardsModuleProvider) this.postPurchaseProvider.get());
    }
}
