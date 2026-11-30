package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: classes10.dex */
public final class MyPlansAnalytics_Factory implements jm0.e<MyPlansAnalytics> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<x> timeProvider;

    private MyPlansAnalytics_Factory(jm0.j<x> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3) {
        this.timeProvider = jVar;
        this.contextProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static MyPlansAnalytics_Factory create(jm0.j<x> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3) {
        return new MyPlansAnalytics_Factory(jVar, jVar2, jVar3);
    }

    public static MyPlansAnalytics newInstance(x xVar, Context context, com.disney.wdpro.analytics.k kVar) {
        return new MyPlansAnalytics(xVar, context, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyPlansAnalytics m283get() {
        return newInstance((x) this.timeProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
