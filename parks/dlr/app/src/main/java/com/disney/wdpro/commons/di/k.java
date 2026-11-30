package com.disney.wdpro.commons.di;

import android.content.Context;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.monitor.x;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<v> {
    private final tk0.j<Bus> busProvider;
    private final tk0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<x> reachabilityUrlProvider;

    private k(tk0.j<Context> jVar, tk0.j<Bus> jVar2, tk0.j<com.disney.wdpro.commons.j> jVar3, tk0.j<x> jVar4) {
        this.contextProvider = jVar;
        this.busProvider = jVar2;
        this.commonsEnvironmentProvider = jVar3;
        this.reachabilityUrlProvider = jVar4;
    }

    public static k a(tk0.j<Context> jVar, tk0.j<Bus> jVar2, tk0.j<com.disney.wdpro.commons.j> jVar3, tk0.j<x> jVar4) {
        return new k(jVar, jVar2, jVar3, jVar4);
    }

    public static v c(Context context, Bus bus, com.disney.wdpro.commons.j jVar, x xVar) {
        return (v) tk0.i.e(c.h(context, bus, jVar, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Context) this.contextProvider.get(), (Bus) this.busProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (x) this.reachabilityUrlProvider.get());
    }
}
