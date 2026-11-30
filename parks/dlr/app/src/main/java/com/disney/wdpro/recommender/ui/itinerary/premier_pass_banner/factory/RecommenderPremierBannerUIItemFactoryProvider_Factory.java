package com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.factory;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderPremierBannerUIItemFactoryProvider_Factory implements e<RecommenderPremierBannerUIItemFactoryProvider> {
    private final j<o> crashHelperProvider;

    private RecommenderPremierBannerUIItemFactoryProvider_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static RecommenderPremierBannerUIItemFactoryProvider_Factory create(j<o> jVar) {
        return new RecommenderPremierBannerUIItemFactoryProvider_Factory(jVar);
    }

    public static RecommenderPremierBannerUIItemFactoryProvider newInstance(o oVar) {
        return new RecommenderPremierBannerUIItemFactoryProvider(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderPremierBannerUIItemFactoryProvider m71get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
