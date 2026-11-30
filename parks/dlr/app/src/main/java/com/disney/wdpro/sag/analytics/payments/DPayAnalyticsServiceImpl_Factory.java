package com.disney.wdpro.sag.analytics.payments;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class DPayAnalyticsServiceImpl_Factory implements e<DPayAnalyticsServiceImpl> {
    private final j<DPayAnalyticsHelperManager> dPayAnalyticsHelperManagerProvider;

    private DPayAnalyticsServiceImpl_Factory(j<DPayAnalyticsHelperManager> jVar) {
        this.dPayAnalyticsHelperManagerProvider = jVar;
    }

    public static DPayAnalyticsServiceImpl_Factory create(j<DPayAnalyticsHelperManager> jVar) {
        return new DPayAnalyticsServiceImpl_Factory(jVar);
    }

    public static DPayAnalyticsServiceImpl newInstance() {
        return new DPayAnalyticsServiceImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DPayAnalyticsServiceImpl m105get() {
        DPayAnalyticsServiceImpl dPayAnalyticsServiceImplNewInstance = newInstance();
        DPayAnalyticsServiceImpl_MembersInjector.injectDPayAnalyticsHelperManager(dPayAnalyticsServiceImplNewInstance, (DPayAnalyticsHelperManager) this.dPayAnalyticsHelperManagerProvider.get());
        return dPayAnalyticsServiceImplNewInstance;
    }
}
