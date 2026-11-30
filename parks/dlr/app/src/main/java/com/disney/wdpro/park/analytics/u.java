package com.disney.wdpro.park.analytics;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class u implements tk0.e<t> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;

    private u(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static u a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new u(jVar, jVar2, jVar3);
    }

    public static t c(Context context, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.analytics.o oVar) {
        return new t(context, kVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
