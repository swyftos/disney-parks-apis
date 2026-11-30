package com.disney.wdpro.park.checklist;

import android.content.Context;
import com.disney.wdpro.dash.couchbase.w;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class q implements tk0.e<p> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.dash.util.d> cbAuthStorageProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<l0> coroutineDispatcherProvider;
    private final tk0.j<com.disney.wdpro.dash.dash_secure.e> dashSecureConfigProvider;
    private final tk0.j<com.disney.wdpro.dash.dash_secure.k> dashSecureManagerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final tk0.j<w> publicDBProvider;

    private q(tk0.j<l0> jVar, tk0.j<Context> jVar2, tk0.j<w> jVar3, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar4, tk0.j<com.disney.wdpro.dash.dash_secure.e> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar6, tk0.j<com.disney.wdpro.dash.dash_secure.k> jVar7, tk0.j<com.disney.wdpro.analytics.k> jVar8, tk0.j<com.disney.wdpro.commons.utils.a> jVar9, tk0.j<com.disney.wdpro.dash.util.d> jVar10) {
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

    public static q a(tk0.j<l0> jVar, tk0.j<Context> jVar2, tk0.j<w> jVar3, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar4, tk0.j<com.disney.wdpro.dash.dash_secure.e> jVar5, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar6, tk0.j<com.disney.wdpro.dash.dash_secure.k> jVar7, tk0.j<com.disney.wdpro.analytics.k> jVar8, tk0.j<com.disney.wdpro.commons.utils.a> jVar9, tk0.j<com.disney.wdpro.dash.util.d> jVar10) {
        return new q(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static p c(l0 l0Var, Context context, w wVar, com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.dash.dash_secure.e eVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.dash.dash_secure.k kVar, com.disney.wdpro.analytics.k kVar2, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.dash.util.d dVar) {
        return new p(l0Var, context, wVar, mVar, eVar, fVar, kVar, kVar2, aVar, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((l0) this.coroutineDispatcherProvider.get(), (Context) this.contextProvider.get(), (w) this.publicDBProvider.get(), (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.e) this.dashSecureConfigProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.dash.dash_secure.k) this.dashSecureManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.dash.util.d) this.cbAuthStorageProvider.get());
    }
}
