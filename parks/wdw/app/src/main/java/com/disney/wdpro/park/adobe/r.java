package com.disney.wdpro.park.adobe;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class r implements jm0.e<q> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<j> firebaseTokenHelperProvider;
    private final jm0.j<s> mobileAdobeIdentityProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private r(jm0.j<s> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3, jm0.j<Context> jVar4, jm0.j<j> jVar5) {
        this.mobileAdobeIdentityProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.contextProvider = jVar4;
        this.firebaseTokenHelperProvider = jVar5;
    }

    public static r a(jm0.j<s> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3, jm0.j<Context> jVar4, jm0.j<j> jVar5) {
        return new r(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static q c(s sVar, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar, Context context, j jVar) {
        return new q(sVar, authenticationManager, nVar, context, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c((s) this.mobileAdobeIdentityProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get(), (j) this.firebaseTokenHelperProvider.get());
    }
}
