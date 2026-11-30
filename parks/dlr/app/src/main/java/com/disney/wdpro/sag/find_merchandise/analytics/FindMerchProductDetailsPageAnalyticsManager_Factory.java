package com.disney.wdpro.sag.find_merchandise.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.f;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FindMerchProductDetailsPageAnalyticsManager_Factory implements e<FindMerchProductDetailsPageAnalyticsManager> {
    private final j<k> analyticsHelperProvider;
    private final j<f> authenticationManagerProvider;
    private final j<x> timeProvider;

    private FindMerchProductDetailsPageAnalyticsManager_Factory(j<k> jVar, j<f> jVar2, j<x> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static FindMerchProductDetailsPageAnalyticsManager_Factory create(j<k> jVar, j<f> jVar2, j<x> jVar3) {
        return new FindMerchProductDetailsPageAnalyticsManager_Factory(jVar, jVar2, jVar3);
    }

    public static FindMerchProductDetailsPageAnalyticsManager newInstance(k kVar, f fVar, x xVar) {
        return new FindMerchProductDetailsPageAnalyticsManager(kVar, fVar, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FindMerchProductDetailsPageAnalyticsManager m240get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (f) this.authenticationManagerProvider.get(), (x) this.timeProvider.get());
    }
}
