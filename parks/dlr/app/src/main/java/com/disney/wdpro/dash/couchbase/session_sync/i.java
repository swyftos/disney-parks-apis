package com.disney.wdpro.dash.couchbase.session_sync;

import com.disney.wdpro.dash.couchbase.w;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001By\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u000e\b\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/i;", "", "", "isSessionSyncEnabled", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/dash/couchbase/session_sync/n;", "syncManagerProvider", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDatabaseProvider", "semiPrivateDatabaseProvider", "Lcom/disney/wdpro/dash/dash_secure/f;", "dashSecureFactory", "Lcom/disney/wdpro/dash/couchbase/session_sync/k;", "finderSyncFilterProvider", "semiPrivateSyncFilterProvider", "privateSyncFilterProvider", "<init>", "(ZLjavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Lcom/disney/wdpro/dash/dash_secure/f;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V", "e", "()Lcom/disney/wdpro/dash/couchbase/session_sync/n;", "", "c", "()V", "d", "b", "a", "Z", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/dash/dash_secure/f;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {

    @NotNull
    private final com.disney.wdpro.dash.dash_secure.f dashSecureFactory;

    @NotNull
    private final Provider<w> finderDatabaseProvider;

    @NotNull
    private final Provider<k> finderSyncFilterProvider;
    private final boolean isSessionSyncEnabled;

    @NotNull
    private final Provider<k> privateSyncFilterProvider;

    @NotNull
    private final Provider<w> semiPrivateDatabaseProvider;

    @NotNull
    private final Provider<k> semiPrivateSyncFilterProvider;

    @NotNull
    private final Provider<n> syncManagerProvider;

    @Inject
    public i(@Named("is_session_sync_enabled") boolean z, @NotNull Provider<n> provider, @Named("finderDB") @NotNull Provider<w> provider2, @Named("finderSemiPrivateDb") @NotNull Provider<w> provider3, @NotNull com.disney.wdpro.dash.dash_secure.f fVar, @NotNull Provider<k> provider4, @NotNull Provider<k> provider5, @NotNull Provider<k> provider6) {
        Intrinsics.checkNotNullParameter(provider, "syncManagerProvider");
        Intrinsics.checkNotNullParameter(provider2, "finderDatabaseProvider");
        Intrinsics.checkNotNullParameter(provider3, "semiPrivateDatabaseProvider");
        Intrinsics.checkNotNullParameter(fVar, "dashSecureFactory");
        Intrinsics.checkNotNullParameter(provider4, "finderSyncFilterProvider");
        Intrinsics.checkNotNullParameter(provider5, "semiPrivateSyncFilterProvider");
        Intrinsics.checkNotNullParameter(provider6, "privateSyncFilterProvider");
        this.isSessionSyncEnabled = z;
        this.syncManagerProvider = provider;
        this.finderDatabaseProvider = provider2;
        this.semiPrivateDatabaseProvider = provider3;
        this.dashSecureFactory = fVar;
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

    public final void c() throws InterruptedException {
        if (this.isSessionSyncEnabled) {
            n nVar = (n) this.syncManagerProvider.get();
            ((w) this.finderDatabaseProvider.get()).h0(nVar, (k) this.finderSyncFilterProvider.get());
            ((w) this.semiPrivateDatabaseProvider.get()).h0(nVar, (k) this.semiPrivateSyncFilterProvider.get());
            w wVarG = this.dashSecureFactory.g();
            if (wVarG != null) {
                wVarG.h0(nVar, (k) this.privateSyncFilterProvider.get());
            }
            nVar.D();
        }
    }

    public final void d() throws InterruptedException {
        if (this.isSessionSyncEnabled) {
            ((w) this.finderDatabaseProvider.get()).n0();
            ((w) this.semiPrivateDatabaseProvider.get()).n0();
            w wVarG = this.dashSecureFactory.g();
            if (wVarG != null) {
                wVarG.n0();
            }
        }
        n nVarE = e();
        if (nVarE != null) {
            nVarE.E();
        }
    }
}
