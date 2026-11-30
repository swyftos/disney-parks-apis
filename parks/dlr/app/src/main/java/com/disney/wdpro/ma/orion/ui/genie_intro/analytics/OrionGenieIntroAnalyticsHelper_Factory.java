package com.disney.wdpro.ma.orion.ui.genie_intro.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGenieIntroAnalyticsHelper_Factory implements e<OrionGenieIntroAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private OrionGenieIntroAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static OrionGenieIntroAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new OrionGenieIntroAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static OrionGenieIntroAnalyticsHelper newInstance(String str, k kVar) {
        return new OrionGenieIntroAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieIntroAnalyticsHelper m416get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
