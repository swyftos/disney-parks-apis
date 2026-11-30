package com.disney.wdpro.park.checklist;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes22.dex */
public final class q implements jm0.e<p> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.dash.util.d> cbAuthStorageProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<l0> coroutineDispatcherProvider;
    private final jm0.j<com.disney.wdpro.dash.dash_secure.e> dashSecureConfigProvider;
    private final jm0.j<com.disney.wdpro.dash.dash_secure.k> dashSecureManagerProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final jm0.j<w> publicDBProvider;

    private q(jm0.j<l0> jVar, jm0.j<Context> jVar2, jm0.j<w> jVar3, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar4, jm0.j<com.disney.wdpro.dash.dash_secure.e> jVar5, jm0.j<AuthenticationManager> jVar6, jm0.j<com.disney.wdpro.dash.dash_secure.k> jVar7, jm0.j<com.disney.wdpro.analytics.k> jVar8, jm0.j<com.disney.wdpro.commons.utils.a> jVar9, jm0.j<com.disney.wdpro.dash.util.d> jVar10) {
        this.coroutineDispatcherProvider = jVar;
        this.contextProvider = jVar2;
        this.publicDBProvider = jVar3;
        this.dbManagerProvider = jVar4;
        this.dashSecureConfigProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.dashSecureManagerProvider = jVar7;
        this.analyticsHelperProvider = jVar8;
        this.appVersionUtilsProvider = jVar9;
        this.cbAuthStorageProvider = jVar10;
    }

    public static q a(jm0.j<l0> jVar, jm0.j<Context> jVar2, jm0.j<w> jVar3, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar4, jm0.j<com.disney.wdpro.dash.dash_secure.e> jVar5, jm0.j<AuthenticationManager> jVar6, jm0.j<com.disney.wdpro.dash.dash_secure.k> jVar7, jm0.j<com.disney.wdpro.analytics.k> jVar8, jm0.j<com.disney.wdpro.commons.utils.a> jVar9, jm0.j<com.disney.wdpro.dash.util.d> jVar10) {
        return new q(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static p c(l0 l0Var, Context context, w wVar, com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.dash.dash_secure.e eVar, AuthenticationManager authenticationManager, com.disney.wdpro.dash.dash_secure.k kVar, com.disney.wdpro.analytics.k kVar2, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.dash.util.d dVar) {
        return new p(l0Var, context, wVar, mVar, eVar, authenticationManager, kVar, kVar2, aVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((l0) this.coroutineDispatcherProvider.get(), (Context) this.contextProvider.get(), (w) this.publicDBProvider.get(), (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.e) this.dashSecureConfigProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.k) this.dashSecureManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.dash.util.d) this.cbAuthStorageProvider.get());
    }
}
