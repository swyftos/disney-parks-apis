package com.disney.wdpro.ma.orion.ui.intro.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIntroAnalyticsHelper_Factory implements e<OrionIntroAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private OrionIntroAnalyticsHelper_Factory(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static OrionIntroAnalyticsHelper_Factory create(j<String> jVar, j<k> jVar2) {
        return new OrionIntroAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static OrionIntroAnalyticsHelper newInstance(String str, k kVar) {
        return new OrionIntroAnalyticsHelper(str, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIntroAnalyticsHelper m446get() {
        return newInstance((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
