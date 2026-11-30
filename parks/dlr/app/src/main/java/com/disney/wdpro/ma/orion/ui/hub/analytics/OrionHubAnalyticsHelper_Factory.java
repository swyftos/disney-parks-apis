package com.disney.wdpro.ma.orion.ui.hub.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubAnalyticsHelper_Factory implements e<OrionHubAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private OrionHubAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static OrionHubAnalyticsHelper_Factory create(j<k> jVar) {
        return new OrionHubAnalyticsHelper_Factory(jVar);
    }

    public static OrionHubAnalyticsHelper newInstance(k kVar) {
        return new OrionHubAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubAnalyticsHelper m432get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
