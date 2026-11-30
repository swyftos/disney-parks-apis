package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 implements jm0.e<q1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;

    private r1(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static r1 a(jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new r1(jVar);
    }

    public static q1 c() {
        return new q1();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q1 get() {
        q1 q1VarC = c();
        s1.a(q1VarC, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        return q1VarC;
    }
}
