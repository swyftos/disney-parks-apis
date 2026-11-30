package com.disney.wdpro.async_messaging.salesforce.repository;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class k implements tk0.e<i> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.m> salesForceProvider;

    private k(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.m> jVar2) {
        this.contextProvider = jVar;
        this.salesForceProvider = jVar2;
    }

    public static k a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.m> jVar2) {
        return new k(jVar, jVar2);
    }

    public static i c(Context context, com.disney.wdpro.async_messaging.salesforce.m mVar) {
        return new i(context, mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.async_messaging.salesforce.m) this.salesForceProvider.get());
    }
}
