package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes32.dex */
public final class o0 implements jm0.e<com.disney.wdpro.analytics.j> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<AuthenticationManager> managerProvider;
    private final m0 module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private o0(m0 m0Var, jm0.j<AuthenticationManager> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3) {
        this.module = m0Var;
        this.managerProvider = jVar;
        this.contextProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static o0 a(m0 m0Var, jm0.j<AuthenticationManager> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3) {
        return new o0(m0Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.analytics.j c(m0 m0Var, im0.a<AuthenticationManager> aVar, Context context, com.disney.wdpro.commons.n nVar) {
        return (com.disney.wdpro.analytics.j) jm0.i.e(m0Var.f(aVar, context, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.analytics.j get() {
        return c(this.module, jm0.d.c(this.managerProvider), (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
