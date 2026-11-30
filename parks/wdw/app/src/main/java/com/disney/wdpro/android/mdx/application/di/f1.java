package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class f1 implements jm0.e<p50.f> {
    private final jm0.j<AuthenticationDataProvider> authProvider;
    private final m0 module;

    private f1(m0 m0Var, jm0.j<AuthenticationDataProvider> jVar) {
        this.module = m0Var;
        this.authProvider = jVar;
    }

    public static f1 a(m0 m0Var, jm0.j<AuthenticationDataProvider> jVar) {
        return new f1(m0Var, jVar);
    }

    public static p50.f c(m0 m0Var, AuthenticationDataProvider authenticationDataProvider) {
        return (p50.f) jm0.i.e(m0Var.w(authenticationDataProvider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p50.f get() {
        return c(this.module, (AuthenticationDataProvider) this.authProvider.get());
    }
}
