package com.disney.wdpro.sag.analytics.payments;

import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class DPayAnalyticsServiceImpl_MembersInjector implements b<DPayAnalyticsServiceImpl> {
    private final j<DPayAnalyticsHelperManager> dPayAnalyticsHelperManagerProvider;

    private DPayAnalyticsServiceImpl_MembersInjector(j<DPayAnalyticsHelperManager> jVar) {
        this.dPayAnalyticsHelperManagerProvider = jVar;
    }

    public static b<DPayAnalyticsServiceImpl> create(j<DPayAnalyticsHelperManager> jVar) {
        return new DPayAnalyticsServiceImpl_MembersInjector(jVar);
    }

    public static void injectDPayAnalyticsHelperManager(DPayAnalyticsServiceImpl dPayAnalyticsServiceImpl, DPayAnalyticsHelperManager dPayAnalyticsHelperManager) {
        dPayAnalyticsServiceImpl.dPayAnalyticsHelperManager = dPayAnalyticsHelperManager;
    }

    public void injectMembers(DPayAnalyticsServiceImpl dPayAnalyticsServiceImpl) {
        injectDPayAnalyticsHelperManager(dPayAnalyticsServiceImpl, (DPayAnalyticsHelperManager) this.dPayAnalyticsHelperManagerProvider.get());
    }
}
