package com.disney.wdpro.ma.orion.ui.common.analytics.helpers;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGlobalCtaAnalyticsHelper_Factory implements e<OrionGlobalCtaAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private OrionGlobalCtaAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static OrionGlobalCtaAnalyticsHelper_Factory create(j<k> jVar) {
        return new OrionGlobalCtaAnalyticsHelper_Factory(jVar);
    }

    public static OrionGlobalCtaAnalyticsHelper newInstance(k kVar) {
        return new OrionGlobalCtaAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGlobalCtaAnalyticsHelper m46get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
