package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes32.dex */
public final class i2 implements jm0.e<oo.g> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.dash.dash_secure.f> dashSecureFactoryProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final g2 module;

    private i2(g2 g2Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2, jm0.j<com.disney.wdpro.dash.dash_secure.f> jVar3, jm0.j<AuthenticationManager> jVar4) {
        this.module = g2Var;
        this.dbManagerProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.dashSecureFactoryProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static i2 a(g2 g2Var, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar, jm0.j<com.disney.wdpro.commons.utils.a> jVar2, jm0.j<com.disney.wdpro.dash.dash_secure.f> jVar3, jm0.j<AuthenticationManager> jVar4) {
        return new i2(g2Var, jVar, jVar2, jVar3, jVar4);
    }

    public static oo.g c(g2 g2Var, com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.dash.dash_secure.f fVar, AuthenticationManager authenticationManager) {
        return (oo.g) jm0.i.e(g2Var.b(mVar, aVar, fVar, authenticationManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public oo.g get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.dash.dash_secure.f) this.dashSecureFactoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
