package com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderLLPremierBannerUIItemFactoryImpl_Factory implements e<RecommenderLLPremierBannerUIItemFactoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<RecommenderPremierPassBannerContent> premierBannerContentProvider;
    private final j<RecommenderTrackingContent.PremierBannerTrackingContent> trackingContentProvider;

    private RecommenderLLPremierBannerUIItemFactoryImpl_Factory(j<RecommenderPremierPassBannerContent> jVar, j<o> jVar2, j<RecommenderTrackingContent.PremierBannerTrackingContent> jVar3) {
        this.premierBannerContentProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.trackingContentProvider = jVar3;
    }

    public static RecommenderLLPremierBannerUIItemFactoryImpl_Factory create(j<RecommenderPremierPassBannerContent> jVar, j<o> jVar2, j<RecommenderTrackingContent.PremierBannerTrackingContent> jVar3) {
        return new RecommenderLLPremierBannerUIItemFactoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static RecommenderLLPremierBannerUIItemFactoryImpl newInstance(RecommenderPremierPassBannerContent recommenderPremierPassBannerContent, o oVar, RecommenderTrackingContent.PremierBannerTrackingContent premierBannerTrackingContent) {
        return new RecommenderLLPremierBannerUIItemFactoryImpl(recommenderPremierPassBannerContent, oVar, premierBannerTrackingContent);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderLLPremierBannerUIItemFactoryImpl m70get() {
        return newInstance((RecommenderPremierPassBannerContent) this.premierBannerContentProvider.get(), (o) this.crashHelperProvider.get(), (RecommenderTrackingContent.PremierBannerTrackingContent) this.trackingContentProvider.get());
    }
}
