package com.disney.wdpro.sag.analytics.payments;

import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class DPayAnalyticsHelperManager_Factory implements e<DPayAnalyticsHelperManager> {
    private final j<ScanAndGoAnalyticsHelper> scanAndGoAnalyticsHelperProvider;
    private final j<ScanAndGoSession> scanAndGoSessionProvider;

    private DPayAnalyticsHelperManager_Factory(j<ScanAndGoAnalyticsHelper> jVar, j<ScanAndGoSession> jVar2) {
        this.scanAndGoAnalyticsHelperProvider = jVar;
        this.scanAndGoSessionProvider = jVar2;
    }

    public static DPayAnalyticsHelperManager_Factory create(j<ScanAndGoAnalyticsHelper> jVar, j<ScanAndGoSession> jVar2) {
        return new DPayAnalyticsHelperManager_Factory(jVar, jVar2);
    }

    public static DPayAnalyticsHelperManager newInstance(ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, ScanAndGoSession scanAndGoSession) {
        return new DPayAnalyticsHelperManager(scanAndGoAnalyticsHelper, scanAndGoSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DPayAnalyticsHelperManager m104get() {
        return newInstance((ScanAndGoAnalyticsHelper) this.scanAndGoAnalyticsHelperProvider.get(), (ScanAndGoSession) this.scanAndGoSessionProvider.get());
    }
}
