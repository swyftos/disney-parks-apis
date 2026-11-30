package com.disney.wdpro.park.monitor;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> appContextProvider;
    private final tk0.j<com.disney.wdpro.park.braze.c> brazeHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;

    private g(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.braze.c> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        this.appContextProvider = jVar;
        this.brazeHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.locationMonitorProvider = jVar5;
    }

    public static g a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.braze.c> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.commons.monitor.l> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(Context context, com.disney.wdpro.park.braze.c cVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.commons.monitor.l lVar) {
        return new f(context, cVar, kVar, oVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((Context) this.appContextProvider.get(), (com.disney.wdpro.park.braze.c) this.brazeHelperProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
    }
}
