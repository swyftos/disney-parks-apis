package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class a7 implements jm0.e<AuthInterceptorProvider> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final z6 module;

    private a7(z6 z6Var, jm0.j<AuthenticationManager> jVar) {
        this.module = z6Var;
        this.authenticationManagerProvider = jVar;
    }

    public static a7 a(z6 z6Var, jm0.j<AuthenticationManager> jVar) {
        return new a7(z6Var, jVar);
    }

    public static AuthInterceptorProvider c(z6 z6Var, AuthenticationManager authenticationManager) {
        return (AuthInterceptorProvider) jm0.i.e(z6Var.a(authenticationManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthInterceptorProvider get() {
        return c(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
