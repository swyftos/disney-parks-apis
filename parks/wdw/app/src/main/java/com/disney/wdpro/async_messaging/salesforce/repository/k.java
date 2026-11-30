package com.disney.wdpro.async_messaging.salesforce.repository;

import android.content.Context;

/* JADX INFO: loaded from: classes33.dex */
public final class k implements jm0.e<i> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.m> salesForceProvider;

    private k(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.m> jVar2) {
        this.contextProvider = jVar;
        this.salesForceProvider = jVar2;
    }

    public static k a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.m> jVar2) {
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
