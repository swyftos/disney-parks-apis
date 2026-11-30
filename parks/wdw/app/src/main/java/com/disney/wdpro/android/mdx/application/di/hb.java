package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;

/* JADX INFO: loaded from: classes32.dex */
public final class hb implements jm0.e<com.disney.wdpro.support.recyclerview.d> {
    private final gb module;
    private final jm0.j<MyPlansAnalytics> myPlansAnalyticsProvider;

    private hb(gb gbVar, jm0.j<MyPlansAnalytics> jVar) {
        this.module = gbVar;
        this.myPlansAnalyticsProvider = jVar;
    }

    public static hb a(gb gbVar, jm0.j<MyPlansAnalytics> jVar) {
        return new hb(gbVar, jVar);
    }

    public static com.disney.wdpro.support.recyclerview.d c(gb gbVar, MyPlansAnalytics myPlansAnalytics) {
        return (com.disney.wdpro.support.recyclerview.d) jm0.i.e(gbVar.w(myPlansAnalytics));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.recyclerview.d get() {
        return c(this.module, (MyPlansAnalytics) this.myPlansAnalyticsProvider.get());
    }
}
