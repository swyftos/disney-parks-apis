package com.disney.wdpro.sag.store_list_uplift.monitoring;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class StoreListUpliftAnalyticsHelper_Factory implements e<StoreListUpliftAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private StoreListUpliftAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static StoreListUpliftAnalyticsHelper_Factory create(j<k> jVar) {
        return new StoreListUpliftAnalyticsHelper_Factory(jVar);
    }

    public static StoreListUpliftAnalyticsHelper newInstance(k kVar) {
        return new StoreListUpliftAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StoreListUpliftAnalyticsHelper m310get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
