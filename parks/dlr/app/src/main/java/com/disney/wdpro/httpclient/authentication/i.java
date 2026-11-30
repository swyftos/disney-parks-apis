package com.disney.wdpro.httpclient.authentication;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<h> {
    private final tk0.j<a> authConfigProvider;
    private final tk0.j<com.disney.wdpro.httpclient.a> authenticationAnalyticsHelperProvider;
    private final tk0.j<g> authenticatorListenerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<o> userDataStorageProvider;

    private i(tk0.j<Context> jVar, tk0.j<a> jVar2, tk0.j<g> jVar3, tk0.j<com.disney.wdpro.httpclient.a> jVar4, tk0.j<o> jVar5) {
        this.contextProvider = jVar;
        this.authConfigProvider = jVar2;
        this.authenticatorListenerProvider = jVar3;
        this.authenticationAnalyticsHelperProvider = jVar4;
        this.userDataStorageProvider = jVar5;
    }

    public static i a(tk0.j<Context> jVar, tk0.j<a> jVar2, tk0.j<g> jVar3, tk0.j<com.disney.wdpro.httpclient.a> jVar4, tk0.j<o> jVar5) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static h c(Context context, a aVar, g gVar, com.disney.wdpro.httpclient.a aVar2, o oVar) {
        return new h(context, aVar, gVar, aVar2, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((Context) this.contextProvider.get(), (a) this.authConfigProvider.get(), (g) this.authenticatorListenerProvider.get(), (com.disney.wdpro.httpclient.a) this.authenticationAnalyticsHelperProvider.get(), (o) this.userDataStorageProvider.get());
    }
}
