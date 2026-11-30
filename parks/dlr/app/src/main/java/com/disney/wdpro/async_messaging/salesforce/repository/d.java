package com.disney.wdpro.async_messaging.salesforce.repository;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.m> salesForceProvider;

    private d(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.async_messaging.salesforce.m> jVar3) {
        this.contextProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.salesForceProvider = jVar3;
    }

    public static d a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.async_messaging.salesforce.m> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(Context context, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.async_messaging.salesforce.m mVar) {
        return new c(context, fVar, mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.async_messaging.salesforce.m) this.salesForceProvider.get());
    }
}
