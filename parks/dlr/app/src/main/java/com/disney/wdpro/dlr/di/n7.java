package com.disney.wdpro.dlr.di;

import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n7 implements tk0.e<com.disney.wdpro.support.recyclerview.d> {
    private final m7 module;
    private final tk0.j<MyPlansAnalytics> myPlansAnalyticsProvider;

    private n7(m7 m7Var, tk0.j<MyPlansAnalytics> jVar) {
        this.module = m7Var;
        this.myPlansAnalyticsProvider = jVar;
    }

    public static n7 a(m7 m7Var, tk0.j<MyPlansAnalytics> jVar) {
        return new n7(m7Var, jVar);
    }

    public static com.disney.wdpro.support.recyclerview.d c(m7 m7Var, MyPlansAnalytics myPlansAnalytics) {
        return (com.disney.wdpro.support.recyclerview.d) tk0.i.e(m7Var.x(myPlansAnalytics));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.recyclerview.d get() {
        return c(this.module, (MyPlansAnalytics) this.myPlansAnalyticsProvider.get());
    }
}
