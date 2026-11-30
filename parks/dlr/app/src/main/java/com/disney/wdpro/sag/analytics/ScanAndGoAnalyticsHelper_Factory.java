package com.disney.wdpro.sag.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.sag.analytics.mapper.ProductAnalyticMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoAnalyticsHelper_Factory implements e<ScanAndGoAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<ScanAndGoAppAnalytics> appAnalyticsHelperProvider;
    private final j<ProductAnalyticMapper> productMapperProvider;

    private ScanAndGoAnalyticsHelper_Factory(j<k> jVar, j<ProductAnalyticMapper> jVar2, j<ScanAndGoAppAnalytics> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.productMapperProvider = jVar2;
        this.appAnalyticsHelperProvider = jVar3;
    }

    public static ScanAndGoAnalyticsHelper_Factory create(j<k> jVar, j<ProductAnalyticMapper> jVar2, j<ScanAndGoAppAnalytics> jVar3) {
        return new ScanAndGoAnalyticsHelper_Factory(jVar, jVar2, jVar3);
    }

    public static ScanAndGoAnalyticsHelper newInstance(k kVar, ProductAnalyticMapper productAnalyticMapper, ScanAndGoAppAnalytics scanAndGoAppAnalytics) {
        return new ScanAndGoAnalyticsHelper(kVar, productAnalyticMapper, scanAndGoAppAnalytics);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoAnalyticsHelper m100get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (ProductAnalyticMapper) this.productMapperProvider.get(), (ScanAndGoAppAnalytics) this.appAnalyticsHelperProvider.get());
    }
}
