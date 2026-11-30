package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProvider;

/* JADX INFO: loaded from: classes22.dex */
public final class d0 implements jm0.e<c0> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<oo.g> dashboardRepositoryProvider;
    private final jm0.j<RecommenderPrePurchasePassBannerProvider> recommenderProvider;

    private d0(jm0.j<com.disney.wdpro.park.analytics.f> jVar, jm0.j<RecommenderPrePurchasePassBannerProvider> jVar2, jm0.j<oo.g> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.analyticsUtilProvider = jVar;
        this.recommenderProvider = jVar2;
        this.dashboardRepositoryProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static d0 a(jm0.j<com.disney.wdpro.park.analytics.f> jVar, jm0.j<RecommenderPrePurchasePassBannerProvider> jVar2, jm0.j<oo.g> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new d0(jVar, jVar2, jVar3, jVar4);
    }

    public static c0 c(com.disney.wdpro.park.analytics.f fVar, RecommenderPrePurchasePassBannerProvider recommenderPrePurchasePassBannerProvider, oo.g gVar, com.disney.wdpro.commons.utils.a aVar) {
        return new c0(fVar, recommenderPrePurchasePassBannerProvider, gVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c((com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (RecommenderPrePurchasePassBannerProvider) this.recommenderProvider.get(), (oo.g) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
