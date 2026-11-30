package com.disney.wdpro.dlr.di;

import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i6 implements tk0.e<AuthInterceptorProvider> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final h6 module;

    private i6(h6 h6Var, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        this.module = h6Var;
        this.authenticationManagerProvider = jVar;
    }

    public static i6 a(h6 h6Var, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        return new i6(h6Var, jVar);
    }

    public static AuthInterceptorProvider c(h6 h6Var, com.disney.wdpro.httpclient.authentication.f fVar) {
        return (AuthInterceptorProvider) tk0.i.e(h6Var.a(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthInterceptorProvider get() {
        return c(this.module, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
