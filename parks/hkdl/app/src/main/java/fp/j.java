package fp;

import javax.inject.Provider;
import ln0.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<com.disney.wdpro.dash.dash_secure.c> dashSecureFactoryProvider;
    private final dl0.j<w> finderDatabaseProvider;
    private final dl0.j<k> finderSyncFilterProvider;
    private final dl0.j<Boolean> isSessionSyncEnabledProvider;
    private final dl0.j<k> privateSyncFilterProvider;
    private final dl0.j<w> semiPrivateDatabaseProvider;
    private final dl0.j<k> semiPrivateSyncFilterProvider;
    private final dl0.j<n> syncManagerProvider;

    private j(dl0.j<Boolean> jVar, dl0.j<n> jVar2, dl0.j<w> jVar3, dl0.j<w> jVar4, dl0.j<com.disney.wdpro.dash.dash_secure.c> jVar5, dl0.j<k> jVar6, dl0.j<k> jVar7, dl0.j<k> jVar8) {
        this.isSessionSyncEnabledProvider = jVar;
        this.syncManagerProvider = jVar2;
        this.finderDatabaseProvider = jVar3;
        this.semiPrivateDatabaseProvider = jVar4;
        this.dashSecureFactoryProvider = jVar5;
        this.finderSyncFilterProvider = jVar6;
        this.semiPrivateSyncFilterProvider = jVar7;
        this.privateSyncFilterProvider = jVar8;
    }

    public static j a(dl0.j<Boolean> jVar, dl0.j<n> jVar2, dl0.j<w> jVar3, dl0.j<w> jVar4, dl0.j<com.disney.wdpro.dash.dash_secure.c> jVar5, dl0.j<k> jVar6, dl0.j<k> jVar7, dl0.j<k> jVar8) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static i c(boolean z, Provider<n> provider, Provider<w> provider2, Provider<w> provider3, com.disney.wdpro.dash.dash_secure.c cVar, Provider<k> provider4, Provider<k> provider5, Provider<k> provider6) {
        return new i(z, provider, provider2, provider3, cVar, provider4, provider5, provider6);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(((Boolean) this.isSessionSyncEnabledProvider.get()).booleanValue(), this.syncManagerProvider, this.finderDatabaseProvider, this.semiPrivateDatabaseProvider, (com.disney.wdpro.dash.dash_secure.c) this.dashSecureFactoryProvider.get(), this.finderSyncFilterProvider, this.semiPrivateSyncFilterProvider, this.privateSyncFilterProvider);
    }
}
