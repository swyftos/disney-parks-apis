package com.disney.wdpro.park.helpers;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class o implements tk0.e<n> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.park.monitor.j> networkSpeedMonitorProvider;

    private o(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.park.monitor.j> jVar3, tk0.j<Context> jVar4) {
        this.analyticsHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.networkSpeedMonitorProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static o a(tk0.j<com.disney.wdpro.analytics.k> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<com.disney.wdpro.park.monitor.j> jVar3, tk0.j<Context> jVar4) {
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
