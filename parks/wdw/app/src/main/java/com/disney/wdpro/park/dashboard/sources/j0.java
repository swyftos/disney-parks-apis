package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProvider;

/* JADX INFO: loaded from: classes22.dex */
public final class j0 implements jm0.e<i0> {
    private final jm0.j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final jm0.j<RecommenderGenieOfferCardProvider> recommenderProvider;

    private j0(jm0.j<com.disney.wdpro.park.analytics.f> jVar, jm0.j<RecommenderGenieOfferCardProvider> jVar2) {
        this.analyticsUtilProvider = jVar;
        this.recommenderProvider = jVar2;
    }

    public static j0 a(jm0.j<com.disney.wdpro.park.analytics.f> jVar, jm0.j<RecommenderGenieOfferCardProvider> jVar2) {
        return new j0(jVar, jVar2);
    }

    public static i0 c(com.disney.wdpro.park.analytics.f fVar, RecommenderGenieOfferCardProvider recommenderGenieOfferCardProvider) {
        return new i0(fVar, recommenderGenieOfferCardProvider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i0 get() {
        return c((com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (RecommenderGenieOfferCardProvider) this.recommenderProvider.get());
    }
}
