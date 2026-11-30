package com.disney.wdpro.park.analytics;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private k(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static k a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3) {
        return new k(jVar, jVar2, jVar3);
    }

    public static j c(Context context, com.disney.wdpro.commons.n nVar, com.disney.wdpro.analytics.o oVar) {
        return new j(context, nVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
    }
}
