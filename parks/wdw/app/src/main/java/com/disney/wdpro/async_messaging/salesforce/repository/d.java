package com.disney.wdpro.async_messaging.salesforce.repository;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes33.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.m> salesForceProvider;

    private d(jm0.j<Context> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.async_messaging.salesforce.m> jVar3) {
        this.contextProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.salesForceProvider = jVar3;
    }

    public static d a(jm0.j<Context> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.async_messaging.salesforce.m> jVar3) {
        return new d(jVar, jVar2, jVar3);
    }

    public static c c(Context context, AuthenticationManager authenticationManager, com.disney.wdpro.async_messaging.salesforce.m mVar) {
        return new c(context, authenticationManager, mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.async_messaging.salesforce.m) this.salesForceProvider.get());
    }
}
