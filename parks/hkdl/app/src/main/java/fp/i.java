package fp;

import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln0.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001By\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u000e\b\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001d"}, d2 = {"Lfp/i;", "", "", "isSessionSyncEnabled", "Ljavax/inject/Provider;", "Lfp/n;", "syncManagerProvider", "Lep/w;", "finderDatabaseProvider", "semiPrivateDatabaseProvider", "Lcom/disney/wdpro/dash/dash_secure/c;", "dashSecureFactory", "Lfp/k;", "finderSyncFilterProvider", "semiPrivateSyncFilterProvider", "privateSyncFilterProvider", "<init>", "(ZLjavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Lcom/disney/wdpro/dash/dash_secure/c;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V", "e", "()Lfp/n;", "", "c", "()V", "d", "b", "a", "Z", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/dash/dash_secure/c;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {
    private final com.disney.wdpro.dash.dash_secure.c dashSecureFactory;
    private final Provider<w> finderDatabaseProvider;
    private final Provider<k> finderSyncFilterProvider;
    private final boolean isSessionSyncEnabled;
    private final Provider<k> privateSyncFilterProvider;
    private final Provider<w> semiPrivateDatabaseProvider;
    private final Provider<k> semiPrivateSyncFilterProvider;
    private final Provider<n> syncManagerProvider;

    @Inject
    public i(@Named("is_session_sync_enabled") boolean z, Provider<n> provider, @Named("finderDB") Provider<w> provider2, @Named("finderSemiPrivateDb") Provider<w> provider3, com.disney.wdpro.dash.dash_secure.c cVar, Provider<k> provider4, Provider<k> provider5, Provider<k> provider6) {
        Intrinsics.checkNotNullParameter(provider, "syncManagerProvider");
        Intrinsics.checkNotNullParameter(provider2, "finderDatabaseProvider");
        Intrinsics.checkNotNullParameter(provider3, "semiPrivateDatabaseProvider");
        Intrinsics.checkNotNullParameter(cVar, "dashSecureFactory");
        Intrinsics.checkNotNullParameter(provider4, "finderSyncFilterProvider");
        Intrinsics.checkNotNullParameter(provider5, "semiPrivateSyncFilterProvider");
        Intrinsics.checkNotNullParameter(provider6, "privateSyncFilterProvider");
        this.isSessionSyncEnabled = z;
        this.syncManagerProvider = provider;
        this.finderDatabaseProvider = provider2;
        this.semiPrivateDatabaseProvider = provider3;
        this.dashSecureFactory = cVar;
        this.finderSyncFilterProvider = provider4;
        this.semiPrivateSyncFilterProvider = provider5;
        this.privateSyncFilterProvider = provider6;
    }

    private final n e() {
        if (this.isSessionSyncEnabled) {
            return (n) this.syncManagerProvider.get();
        }
        return null;
    }

    public final void a() {
        n nVarE = e();
        if (nVarE != null) {
            nVarE.A();
        }
    }

    public final void b() {
        n nVarE = e();
        if (nVarE != null) {
            nVarE.C();
        }
    }

    public final void c() {
        if (this.isSessionSyncEnabled) {
            n nVar = (n) this.syncManagerProvider.get();
            ((w) this.finderDatabaseProvider.get()).g0(nVar, (k) this.finderSyncFilterProvider.get());
            ((w) this.semiPrivateDatabaseProvider.get()).g0(nVar, (k) this.semiPrivateSyncFilterProvider.get());
            w wVarF = this.dashSecureFactory.f();
            if (wVarF != null) {
                wVarF.g0(nVar, (k) this.privateSyncFilterProvider.get());
            }
            nVar.D();
        }
    }

    public final void d() {
        if (this.isSessionSyncEnabled) {
            ((w) this.finderDatabaseProvider.get()).m0();
            ((w) this.semiPrivateDatabaseProvider.get()).m0();
            w wVarF = this.dashSecureFactory.f();
            if (wVarF != null) {
                wVarF.m0();
            }
        }
        n nVarE = e();
        if (nVarE != null) {
            nVarE.E();
        }
    }
}
