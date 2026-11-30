package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class e1 implements jm0.e<p50.a> {
    private final jm0.j<AuthenticationDataProvider> authProvider;
    private final m0 module;

    private e1(m0 m0Var, jm0.j<AuthenticationDataProvider> jVar) {
        this.module = m0Var;
        this.authProvider = jVar;
    }

    public static e1 a(m0 m0Var, jm0.j<AuthenticationDataProvider> jVar) {
        return new e1(m0Var, jVar);
    }

    public static p50.a c(m0 m0Var, AuthenticationDataProvider authenticationDataProvider) {
        return (p50.a) jm0.i.e(m0Var.v(authenticationDataProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p50.a get() {
        return c(this.module, (AuthenticationDataProvider) this.authProvider.get());
    }
}
