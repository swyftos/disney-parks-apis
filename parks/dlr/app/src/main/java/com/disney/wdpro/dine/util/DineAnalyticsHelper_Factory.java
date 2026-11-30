package com.disney.wdpro.dine.util;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineAnalyticsHelper_Factory implements tk0.e<DineAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<x> timeProvider;

    private DineAnalyticsHelper_Factory(j<Context> jVar, j<k> jVar2, j<x> jVar3, j<o> jVar4) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static DineAnalyticsHelper_Factory create(j<Context> jVar, j<k> jVar2, j<x> jVar3, j<o> jVar4) {
        return new DineAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DineAnalyticsHelper newInstance(Context context, k kVar, x xVar, o oVar) {
        return new DineAnalyticsHelper(context, kVar, xVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineAnalyticsHelper m591get() {
        return newInstance((Context) this.contextProvider.get(), (k) this.analyticsHelperProvider.get(), (x) this.timeProvider.get(), (o) this.crashHelperProvider.get());
    }
}
