package com.disney.wdpro.dlr.di;

import android.content.Context;
import java.util.Optional;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class f3 implements tk0.e<com.disney.wdpro.dash.couchbase.m> {
    private final tk0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final tk0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> collectionChangeListenersProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.j> couchBaseEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final a1 module;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.session_sync.i> sessionSyncRegistrationProvider;

    private f3(a1 a1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dash.couchbase.j> jVar2, tk0.j<com.disney.wdpro.commons.i18n.a> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.park.analytics.i> jVar5, tk0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> jVar6, tk0.j<com.disney.wdpro.commons.settings.f> jVar7, tk0.j<com.disney.wdpro.dash.couchbase.session_sync.i> jVar8) {
        this.module = a1Var;
        this.contextProvider = jVar;
        this.couchBaseEnvironmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.appInstanceIdProvider = jVar5;
        this.collectionChangeListenersProvider = jVar6;
        this.secretConfigProvider = jVar7;
        this.sessionSyncRegistrationProvider = jVar8;
    }

    public static f3 a(a1 a1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dash.couchbase.j> jVar2, tk0.j<com.disney.wdpro.commons.i18n.a> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.park.analytics.i> jVar5, tk0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> jVar6, tk0.j<com.disney.wdpro.commons.settings.f> jVar7, tk0.j<com.disney.wdpro.dash.couchbase.session_sync.i> jVar8) {
        return new f3(a1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static com.disney.wdpro.dash.couchbase.m c(a1 a1Var, Context context, com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.commons.i18n.a aVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.analytics.i iVar, Optional<Set<com.disney.wdpro.dash.couchbase.n>> optional, com.disney.wdpro.commons.settings.f fVar, Provider<com.disney.wdpro.dash.couchbase.session_sync.i> provider) {
        return (com.disney.wdpro.dash.couchbase.m) tk0.i.e(a1Var.g0(context, jVar, aVar, oVar, iVar, optional, fVar, provider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.m get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.dash.couchbase.j) this.couchBaseEnvironmentProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (Optional) this.collectionChangeListenersProvider.get(), (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get(), this.sessionSyncRegistrationProvider);
    }
}
