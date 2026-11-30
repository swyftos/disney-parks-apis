package com.disney.wdpro.dash.couchbase.session_sync;

import com.disney.wdpro.dash.couchbase.w;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes35.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<com.disney.wdpro.dash.dash_secure.f> dashSecureFactoryProvider;
    private final jm0.j<w> finderDatabaseProvider;
    private final jm0.j<k> finderSyncFilterProvider;
    private final jm0.j<Boolean> isSessionSyncEnabledProvider;
    private final jm0.j<k> privateSyncFilterProvider;
    private final jm0.j<w> semiPrivateDatabaseProvider;
    private final jm0.j<k> semiPrivateSyncFilterProvider;
    private final jm0.j<n> syncManagerProvider;

    private j(jm0.j<Boolean> jVar, jm0.j<n> jVar2, jm0.j<w> jVar3, jm0.j<w> jVar4, jm0.j<com.disney.wdpro.dash.dash_secure.f> jVar5, jm0.j<k> jVar6, jm0.j<k> jVar7, jm0.j<k> jVar8) {
        this.isSessionSyncEnabledProvider = jVar;
        this.syncManagerProvider = jVar2;
        this.finderDatabaseProvider = jVar3;
        this.semiPrivateDatabaseProvider = jVar4;
        this.dashSecureFactoryProvider = jVar5;
        this.finderSyncFilterProvider = jVar6;
        this.semiPrivateSyncFilterProvider = jVar7;
        this.privateSyncFilterProvider = jVar8;
    }

    public static j a(jm0.j<Boolean> jVar, jm0.j<n> jVar2, jm0.j<w> jVar3, jm0.j<w> jVar4, jm0.j<com.disney.wdpro.dash.dash_secure.f> jVar5, jm0.j<k> jVar6, jm0.j<k> jVar7, jm0.j<k> jVar8) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static i c(boolean z, Provider<n> provider, Provider<w> provider2, Provider<w> provider3, com.disney.wdpro.dash.dash_secure.f fVar, Provider<k> provider4, Provider<k> provider5, Provider<k> provider6) {
        return new i(z, provider, provider2, provider3, fVar, provider4, provider5, provider6);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(((Boolean) this.isSessionSyncEnabledProvider.get()).booleanValue(), this.syncManagerProvider, this.finderDatabaseProvider, this.semiPrivateDatabaseProvider, (com.disney.wdpro.dash.dash_secure.f) this.dashSecureFactoryProvider.get(), this.finderSyncFilterProvider, this.semiPrivateSyncFilterProvider, this.privateSyncFilterProvider);
    }
}
