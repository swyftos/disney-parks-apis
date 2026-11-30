package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import java.util.Optional;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes32.dex */
public final class l4 implements jm0.e<com.disney.wdpro.dash.couchbase.m> {
    private final jm0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final jm0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> collectionChangeListenersProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.j> couchBaseEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashhelperProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final k3 module;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.session_sync.i> sessionSyncRegistrationProvider;

    private l4(k3 k3Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.dash.couchbase.j> jVar2, jm0.j<com.disney.wdpro.commons.i18n.a> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.park.analytics.i> jVar5, jm0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> jVar6, jm0.j<com.disney.wdpro.commons.settings.f> jVar7, jm0.j<com.disney.wdpro.dash.couchbase.session_sync.i> jVar8) {
        this.module = k3Var;
        this.contextProvider = jVar;
        this.couchBaseEnvironmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.crashhelperProvider = jVar4;
        this.appInstanceIdProvider = jVar5;
        this.collectionChangeListenersProvider = jVar6;
        this.secretConfigProvider = jVar7;
        this.sessionSyncRegistrationProvider = jVar8;
    }

    public static l4 a(k3 k3Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.dash.couchbase.j> jVar2, jm0.j<com.disney.wdpro.commons.i18n.a> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.park.analytics.i> jVar5, jm0.j<Optional<Set<com.disney.wdpro.dash.couchbase.n>>> jVar6, jm0.j<com.disney.wdpro.commons.settings.f> jVar7, jm0.j<com.disney.wdpro.dash.couchbase.session_sync.i> jVar8) {
        return new l4(k3Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static com.disney.wdpro.dash.couchbase.m c(k3 k3Var, Context context, com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.commons.i18n.a aVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.analytics.i iVar, Optional<Set<com.disney.wdpro.dash.couchbase.n>> optional, com.disney.wdpro.commons.settings.f fVar, Provider<com.disney.wdpro.dash.couchbase.session_sync.i> provider) {
        return (com.disney.wdpro.dash.couchbase.m) jm0.i.e(k3Var.E(context, jVar, aVar, oVar, iVar, optional, fVar, provider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.couchbase.m get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.dash.couchbase.j) this.couchBaseEnvironmentProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (com.disney.wdpro.analytics.o) this.crashhelperProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (Optional) this.collectionChangeListenersProvider.get(), (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get(), this.sessionSyncRegistrationProvider);
    }
}
