package com.disney.wdpro.recommender.ui.itinerary.ll_bundle_banner.factory;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderLLBundleBannerUIItemFactoryProvider_Factory implements e<RecommenderLLBundleBannerUIItemFactoryProvider> {
    private final j<o> crashHelperProvider;

    private RecommenderLLBundleBannerUIItemFactoryProvider_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static RecommenderLLBundleBannerUIItemFactoryProvider_Factory create(j<o> jVar) {
        return new RecommenderLLBundleBannerUIItemFactoryProvider_Factory(jVar);
    }

    public static RecommenderLLBundleBannerUIItemFactoryProvider newInstance(o oVar) {
        return new RecommenderLLBundleBannerUIItemFactoryProvider(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderLLBundleBannerUIItemFactoryProvider m67get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
