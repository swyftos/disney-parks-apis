package com.disney.wdpro.commons.monitor;

import android.content.Context;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements tk0.e<a> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Bus> busProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<l> locationMonitorProvider;
    private final tk0.j<v> reachabilityMonitorProvider;

    private c(tk0.j<Context> jVar, tk0.j<Bus> jVar2, tk0.j<v> jVar3, tk0.j<l> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5) {
        this.contextProvider = jVar;
        this.busProvider = jVar2;
        this.reachabilityMonitorProvider = jVar3;
        this.locationMonitorProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static c a(tk0.j<Context> jVar, tk0.j<Bus> jVar2, tk0.j<v> jVar3, tk0.j<l> jVar4, tk0.j<com.disney.wdpro.analytics.k> jVar5) {
        return new c(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a c(Context context, Bus bus, v vVar, l lVar, com.disney.wdpro.analytics.k kVar) {
        return new a(context, bus, vVar, lVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (Bus) this.busProvider.get(), (v) this.reachabilityMonitorProvider.get(), (l) this.locationMonitorProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
