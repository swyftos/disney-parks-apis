package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.analytics.o;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class PerformanceTracking_Factory implements tk0.e<PerformanceTracking> {
    private final j<o> crashHelperProvider;

    private PerformanceTracking_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static PerformanceTracking_Factory create(j<o> jVar) {
        return new PerformanceTracking_Factory(jVar);
    }

    public static PerformanceTracking newInstance(o oVar) {
        return new PerformanceTracking(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PerformanceTracking m167get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
