package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;

/* JADX INFO: loaded from: classes32.dex */
public final class i9 implements jm0.e<oy.a> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<KLinkManager> linkManagerProvider;
    private final d9 module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private i9(d9 d9Var, jm0.j<KLinkManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3, jm0.j<Context> jVar4) {
        this.module = d9Var;
        this.linkManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static i9 a(d9 d9Var, jm0.j<KLinkManager> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3, jm0.j<Context> jVar4) {
        return new i9(d9Var, jVar, jVar2, jVar3, jVar4);
    }

    public static oy.a c(d9 d9Var, KLinkManager kLinkManager, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar, Context context) {
        return (oy.a) jm0.i.e(d9Var.e(kLinkManager, authenticationManager, nVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oy.a get() {
        return c(this.module, (KLinkManager) this.linkManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get());
    }
}
