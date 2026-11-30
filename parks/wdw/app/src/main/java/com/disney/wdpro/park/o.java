package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class o implements jm0.e<n> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> finderDBProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private o(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.park.finder.b> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<oo.j> jVar5, jm0.j<com.disney.wdpro.analytics.o> jVar6, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar7) {
        this.contextProvider = jVar;
        this.finderConfigurationProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.experienceRepositoryProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.finderDBProvider = jVar7;
    }

    public static o a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.park.finder.b> jVar2, jm0.j<com.disney.wdpro.commons.n> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<oo.j> jVar5, jm0.j<com.disney.wdpro.analytics.o> jVar6, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar7) {
        return new o(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static n c(Context context, com.disney.wdpro.park.finder.b bVar, com.disney.wdpro.commons.n nVar, AuthenticationManager authenticationManager, oo.j jVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.dash.couchbase.w wVar) {
        return new n(context, bVar, nVar, authenticationManager, jVar, oVar, wVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.park.finder.b) this.finderConfigurationProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (oo.j) this.experienceRepositoryProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.dash.couchbase.w) this.finderDBProvider.get());
    }
}
