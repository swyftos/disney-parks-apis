package com.disney.wdpro.opp.dine.mvvm.wasabi.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiAnalyticsHelper_Factory implements e<WasabiAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> appVersionNameProvider;

    private WasabiAnalyticsHelper_Factory(j<k> jVar, j<String> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.appVersionNameProvider = jVar2;
    }

    public static WasabiAnalyticsHelper_Factory create(j<k> jVar, j<String> jVar2) {
        return new WasabiAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static WasabiAnalyticsHelper newInstance(k kVar, String str) {
        return new WasabiAnalyticsHelper(kVar, str);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiAnalyticsHelper m327get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (String) this.appVersionNameProvider.get());
    }
}
