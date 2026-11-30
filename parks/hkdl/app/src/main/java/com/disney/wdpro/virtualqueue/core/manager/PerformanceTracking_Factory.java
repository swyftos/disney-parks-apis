package com.disney.wdpro.virtualqueue.core.manager;

import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class PerformanceTracking_Factory implements dl0.e<PerformanceTracking> {
    private final j<n> crashHelperProvider;

    private PerformanceTracking_Factory(j<n> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static PerformanceTracking_Factory create(j<n> jVar) {
        return new PerformanceTracking_Factory(jVar);
    }

    public static PerformanceTracking newInstance(n nVar) {
        return new PerformanceTracking(nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PerformanceTracking m184get() {
        return newInstance((n) this.crashHelperProvider.get());
    }
}
