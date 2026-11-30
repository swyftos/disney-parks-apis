package com.disney.wdpro.sag.find_merchandise.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class FindMerchProductDetailsPageAnalyticsManager_Factory implements e<FindMerchProductDetailsPageAnalyticsManager> {
    private final j<k> analyticsHelperProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<x> timeProvider;

    private FindMerchProductDetailsPageAnalyticsManager_Factory(j<k> jVar, j<AuthenticationManager> jVar2, j<x> jVar3) {
        this.analyticsHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static FindMerchProductDetailsPageAnalyticsManager_Factory create(j<k> jVar, j<AuthenticationManager> jVar2, j<x> jVar3) {
        return new FindMerchProductDetailsPageAnalyticsManager_Factory(jVar, jVar2, jVar3);
    }

    public static FindMerchProductDetailsPageAnalyticsManager newInstance(k kVar, AuthenticationManager authenticationManager, x xVar) {
        return new FindMerchProductDetailsPageAnalyticsManager(kVar, authenticationManager, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FindMerchProductDetailsPageAnalyticsManager m141get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (x) this.timeProvider.get());
    }
}
