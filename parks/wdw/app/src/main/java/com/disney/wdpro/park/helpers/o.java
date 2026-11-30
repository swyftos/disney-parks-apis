package com.disney.wdpro.park.helpers;

import android.content.Context;

/* JADX INFO: loaded from: classes22.dex */
public final class o implements jm0.e<n> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.park.monitor.j> networkSpeedMonitorProvider;

    private o(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.park.monitor.j> jVar3, jm0.j<Context> jVar4) {
        this.analyticsHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.networkSpeedMonitorProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static o a(jm0.j<com.disney.wdpro.analytics.k> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<com.disney.wdpro.park.monitor.j> jVar3, jm0.j<Context> jVar4) {
        return new o(jVar, jVar2, jVar3, jVar4);
    }

    public static n c(com.disney.wdpro.analytics.k kVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.monitor.j jVar, Context context) {
        return new n(kVar, oVar, jVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.park.monitor.j) this.networkSpeedMonitorProvider.get(), (Context) this.contextProvider.get());
    }
}
