package com.disney.wdpro.sag.price_checker.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PriceCheckerAnalyticsHelper_Factory implements e<PriceCheckerAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<ProductAnalyticMapper> productMapperProvider;

    private PriceCheckerAnalyticsHelper_Factory(j<k> jVar, j<ProductAnalyticMapper> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.productMapperProvider = jVar2;
    }

    public static PriceCheckerAnalyticsHelper_Factory create(j<k> jVar, j<ProductAnalyticMapper> jVar2) {
        return new PriceCheckerAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static PriceCheckerAnalyticsHelper newInstance(k kVar, ProductAnalyticMapper productAnalyticMapper) {
        return new PriceCheckerAnalyticsHelper(kVar, productAnalyticMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PriceCheckerAnalyticsHelper m267get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (ProductAnalyticMapper) this.productMapperProvider.get());
    }
}
