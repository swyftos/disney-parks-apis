package com.disney.wdpro.ma.support.analytics;

import com.disney.wdpro.commons.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes11.dex */
public final class MAAnalyticsSearchDataFactory_Factory implements e<MAAnalyticsSearchDataFactory> {
    private final j<x> timeProvider;

    private MAAnalyticsSearchDataFactory_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static MAAnalyticsSearchDataFactory_Factory create(j<x> jVar) {
        return new MAAnalyticsSearchDataFactory_Factory(jVar);
    }

    public static MAAnalyticsSearchDataFactory newInstance(x xVar) {
        return new MAAnalyticsSearchDataFactory(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAnalyticsSearchDataFactory m55get() {
        return newInstance((x) this.timeProvider.get());
    }
}
