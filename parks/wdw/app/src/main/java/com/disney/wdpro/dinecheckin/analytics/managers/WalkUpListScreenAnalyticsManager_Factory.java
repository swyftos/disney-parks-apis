package com.disney.wdpro.dinecheckin.analytics.managers;

import jm0.e;
import jm0.j;
import yp.b;

/* JADX INFO: loaded from: classes36.dex */
public final class WalkUpListScreenAnalyticsManager_Factory implements e<WalkUpListScreenAnalyticsManager> {
    private final j<b> walkUpListScreenAnalyticsProvider;

    private WalkUpListScreenAnalyticsManager_Factory(j<b> jVar) {
        this.walkUpListScreenAnalyticsProvider = jVar;
    }

    public static WalkUpListScreenAnalyticsManager_Factory create(j<b> jVar) {
        return new WalkUpListScreenAnalyticsManager_Factory(jVar);
    }

    public static WalkUpListScreenAnalyticsManager newInstance(b bVar) {
        return new WalkUpListScreenAnalyticsManager(bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WalkUpListScreenAnalyticsManager m6get() {
        return newInstance((b) this.walkUpListScreenAnalyticsProvider.get());
    }
}
