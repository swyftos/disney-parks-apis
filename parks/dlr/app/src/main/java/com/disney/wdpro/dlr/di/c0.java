package com.disney.wdpro.dlr.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class c0 implements tk0.e<b0> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.dlr.l> dlrNavigationEntriesProvider;
    private final tk0.j<hn.a> myPlansNavigationEntryProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private c0(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dlr.l> jVar2, tk0.j<hn.a> jVar3, tk0.j<com.disney.wdpro.commons.n> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5) {
        this.contextProvider = jVar;
        this.dlrNavigationEntriesProvider = jVar2;
        this.myPlansNavigationEntryProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
    }

    public static c0 a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dlr.l> jVar2, tk0.j<hn.a> jVar3, tk0.j<com.disney.wdpro.commons.n> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5) {
        return new c0(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static b0 c(Context context, com.disney.wdpro.dlr.l lVar, hn.a aVar, com.disney.wdpro.commons.n nVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new b0(context, lVar, aVar, nVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.dlr.l) this.dlrNavigationEntriesProvider.get(), (hn.a) this.myPlansNavigationEntryProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
