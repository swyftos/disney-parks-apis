package com.disney.wdpro.park.adobe;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r implements tk0.e<q> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<j> firebaseTokenHelperProvider;
    private final tk0.j<s> mobileAdobeIdentityProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private r(tk0.j<s> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.commons.n> jVar3, tk0.j<Context> jVar4, tk0.j<j> jVar5) {
        this.mobileAdobeIdentityProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.contextProvider = jVar4;
        this.firebaseTokenHelperProvider = jVar5;
    }

    public static r a(tk0.j<s> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.commons.n> jVar3, tk0.j<Context> jVar4, tk0.j<j> jVar5) {
        return new r(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static q c(s sVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.commons.n nVar, Context context, j jVar) {
        return new q(sVar, fVar, nVar, context, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c((s) this.mobileAdobeIdentityProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get(), (j) this.firebaseTokenHelperProvider.get());
    }
}
