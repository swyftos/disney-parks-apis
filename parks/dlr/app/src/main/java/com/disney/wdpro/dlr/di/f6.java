package com.disney.wdpro.dlr.di;

import com.disney.wdpro.friendsservices.XIdProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f6 implements tk0.e<XIdProvider> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final y5 module;

    private f6(y5 y5Var, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        this.module = y5Var;
        this.authenticationManagerProvider = jVar;
    }

    public static f6 a(y5 y5Var, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        return new f6(y5Var, jVar);
    }

    public static XIdProvider c(y5 y5Var, com.disney.wdpro.httpclient.authentication.f fVar) {
        return (XIdProvider) tk0.i.e(y5Var.g(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public XIdProvider get() {
        return c(this.module, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
