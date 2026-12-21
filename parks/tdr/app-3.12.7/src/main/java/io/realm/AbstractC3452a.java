package io.realm;

import android.content.Context;
import io.realm.exceptions.RealmException;
import io.realm.internal.CheckedRow;
import io.realm.internal.OsRealmConfig;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.OsSharedRealm;
import io.realm.internal.Table;
import io.realm.internal.UncheckedRow;
import io.realm.log.RealmLog;
import java.io.Closeable;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.realm.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseRealm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class AbstractC3452a implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static volatile Context f34653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final p074f7.a f34654i = p074f7.a.h();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p074f7.a f34655j = p074f7.a.k();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f34656k = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f34657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f34658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final U f34659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private S f34660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OsSharedRealm f34661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OsSharedRealm.SchemaChangedCallback f34663g;

    /* JADX INFO: renamed from: io.realm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseRealm.java */
    class C0346a implements OsSharedRealm.SchemaChangedCallback {
        C0346a() {
        }

        @Override // io.realm.internal.OsSharedRealm.SchemaChangedCallback
        public void onSchemaChanged() {
            AbstractC3489g0 abstractC3489g0W = AbstractC3452a.this.W();
            if (abstractC3489g0W != null) {
                abstractC3489g0W.r();
            }
            if (AbstractC3452a.this instanceof M) {
                abstractC3489g0W.f();
            }
        }
    }

    /* JADX INFO: renamed from: io.realm.a$b */
    /* JADX INFO: compiled from: BaseRealm.java */
    class b implements OsSharedRealm.InitializationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ M.a f34665a;

        b(M.a aVar) {
            this.f34665a = aVar;
        }

        @Override // io.realm.internal.OsSharedRealm.InitializationCallback
        public void onInit(OsSharedRealm osSharedRealm) {
            this.f34665a.a(M.f1(osSharedRealm));
        }
    }

    /* JADX INFO: renamed from: io.realm.a$c */
    /* JADX INFO: compiled from: BaseRealm.java */
    class c implements OsSharedRealm.MigrationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Y f34667a;

        c(Y y10) {
            this.f34667a = y10;
        }

        @Override // io.realm.internal.OsSharedRealm.MigrationCallback
        public void onMigrationNeeded(OsSharedRealm osSharedRealm, long j10, long j11) {
            this.f34667a.a(C3549n.G0(osSharedRealm), j10, j11);
        }
    }

    /* JADX INFO: renamed from: io.realm.a$d */
    /* JADX INFO: compiled from: BaseRealm.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC3452a f34668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private io.realm.internal.q f34669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private io.realm.internal.c f34670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f34671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<String> f34672e;

        public void a() {
            this.f34668a = null;
            this.f34669b = null;
            this.f34670c = null;
            this.f34671d = false;
            this.f34672e = null;
        }

        public boolean b() {
            return this.f34671d;
        }

        public io.realm.internal.c c() {
            return this.f34670c;
        }

        public List<String> d() {
            return this.f34672e;
        }

        AbstractC3452a e() {
            return this.f34668a;
        }

        public io.realm.internal.q f() {
            return this.f34669b;
        }

        public void g(AbstractC3452a abstractC3452a, io.realm.internal.q qVar, io.realm.internal.c cVar, boolean z10, List<String> list) {
            this.f34668a = abstractC3452a;
            this.f34669b = qVar;
            this.f34670c = cVar;
            this.f34671d = z10;
            this.f34672e = list;
        }
    }

    /* JADX INFO: renamed from: io.realm.a$e */
    /* JADX INFO: compiled from: BaseRealm.java */
    static final class e extends ThreadLocal<d> {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d initialValue() {
            return new d();
        }
    }

    AbstractC3452a(S s10, OsSchemaInfo osSchemaInfo, OsSharedRealm.a aVar) {
        this(s10.i(), osSchemaInfo, aVar);
        this.f34660d = s10;
    }

    private static OsSharedRealm.MigrationCallback I(Y y10) {
        return new c(y10);
    }

    void D() {
        if (this.f34659c.u()) {
            throw new UnsupportedOperationException("You cannot perform destructive changes to a schema of a synced Realm");
        }
    }

    public void H() {
        i();
        this.f34661e.commitTransaction();
    }

    void K() {
        this.f34660d = null;
        OsSharedRealm osSharedRealm = this.f34661e;
        if (osSharedRealm == null || !this.f34662f) {
            return;
        }
        osSharedRealm.close();
        this.f34661e = null;
    }

    <E extends Z> E R(Class<E> cls, long j10, boolean z10, List<String> list) {
        return (E) this.f34659c.n().v(cls, this, W().m(cls).v(j10), W().h(cls), z10, list);
    }

    <E extends Z> E S(Class<E> cls, String str, long j10) {
        boolean z10 = str != null;
        Table tableN = z10 ? W().n(str) : W().m(cls);
        if (z10) {
            return new DynamicRealmObject(this, j10 != -1 ? tableN.j(j10) : io.realm.internal.f.INSTANCE);
        }
        return (E) this.f34659c.n().v(cls, this, j10 != -1 ? tableN.v(j10) : io.realm.internal.f.INSTANCE, W().h(cls), false, Collections.EMPTY_LIST);
    }

    <E extends Z> E T(Class<E> cls, String str, UncheckedRow uncheckedRow) {
        return str != null ? new DynamicRealmObject(this, CheckedRow.h(uncheckedRow)) : (E) this.f34659c.n().v(cls, this, uncheckedRow, W().h(cls), false, Collections.EMPTY_LIST);
    }

    public U U() {
        return this.f34659c;
    }

    public abstract AbstractC3489g0 W();

    OsSharedRealm X() {
        return this.f34661e;
    }

    public void a() {
        i();
        this.f34661e.cancelTransaction();
    }

    public boolean b0() {
        if (!this.f34657a && this.f34658b != Thread.currentThread().getId()) {
            throw new IllegalStateException("Realm access from incorrect thread. Realm objects can only be accessed on the thread they were created.");
        }
        OsSharedRealm osSharedRealm = this.f34661e;
        return osSharedRealm == null || osSharedRealm.isClosed();
    }

    public void beginTransaction() {
        i();
        this.f34661e.beginTransaction();
    }

    protected void c() {
        if (X().capabilities.a() && !U().q()) {
            throw new RealmException("Queries on the UI thread have been disabled. They can be enabled by setting 'RealmConfiguration.Builder.allowQueriesOnUiThread(true)'.");
        }
    }

    public boolean c0() {
        OsSharedRealm osSharedRealm = this.f34661e;
        if (osSharedRealm == null || osSharedRealm.isClosed()) {
            throw new IllegalStateException("This Realm instance has already been closed, making it unusable.");
        }
        return this.f34657a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f34657a && this.f34658b != Thread.currentThread().getId()) {
            throw new IllegalStateException("Realm access from incorrect thread. Realm instance can only be closed on the thread it was created.");
        }
        S s10 = this.f34660d;
        if (s10 != null) {
            s10.o(this);
        } else {
            K();
        }
    }

    protected void finalize() throws Throwable {
        OsSharedRealm osSharedRealm;
        if (this.f34662f && (osSharedRealm = this.f34661e) != null && !osSharedRealm.isClosed()) {
            RealmLog.g("Remember to call close() on all Realm instances. Realm %s is being finalized without being closed, this can lead to running out of native memory.", this.f34659c.k());
            S s10 = this.f34660d;
            if (s10 != null) {
                s10.n();
            }
        }
        super.finalize();
    }

    public String getPath() {
        return this.f34659c.k();
    }

    protected void h() {
        if (X().capabilities.a() && !U().r()) {
            throw new RealmException("Running transactions on the UI thread has been disabled. It can be enabled by setting 'RealmConfiguration.Builder.allowWritesOnUiThread(true)'.");
        }
    }

    protected void i() {
        OsSharedRealm osSharedRealm = this.f34661e;
        if (osSharedRealm == null || osSharedRealm.isClosed()) {
            throw new IllegalStateException("This Realm instance has already been closed, making it unusable.");
        }
        if (!this.f34657a && this.f34658b != Thread.currentThread().getId()) {
            throw new IllegalStateException("Realm access from incorrect thread. Realm objects can only be accessed on the thread they were created.");
        }
    }

    protected void k() {
        if (!m0()) {
            throw new IllegalStateException("Changing Realm data can only be done from inside a transaction.");
        }
    }

    public boolean m0() {
        i();
        return this.f34661e.isInTransaction();
    }

    public void t0() {
        i();
        c();
        if (m0()) {
            throw new IllegalStateException("Cannot refresh a Realm instance inside a transaction.");
        }
        this.f34661e.refresh();
    }

    AbstractC3452a(U u10, OsSchemaInfo osSchemaInfo, OsSharedRealm.a aVar) {
        this.f34663g = new C0346a();
        this.f34658b = Thread.currentThread().getId();
        this.f34659c = u10;
        this.f34660d = null;
        OsSharedRealm.MigrationCallback migrationCallbackI = (osSchemaInfo == null || u10.i() == null) ? null : I(u10.i());
        M.a aVarG = u10.g();
        OsSharedRealm osSharedRealm = OsSharedRealm.getInstance(new OsRealmConfig.b(u10).c(new File(f34653h.getFilesDir(), ".realm.temp")).a(true).e(migrationCallbackI).f(osSchemaInfo).d(aVarG != null ? new b(aVarG) : null), aVar);
        this.f34661e = osSharedRealm;
        this.f34657a = osSharedRealm.isFrozen();
        this.f34662f = true;
        this.f34661e.registerSchemaChangedCallback(this.f34663g);
    }

    AbstractC3452a(OsSharedRealm osSharedRealm) {
        this.f34663g = new C0346a();
        this.f34658b = Thread.currentThread().getId();
        this.f34659c = osSharedRealm.getConfiguration();
        this.f34660d = null;
        this.f34661e = osSharedRealm;
        this.f34657a = osSharedRealm.isFrozen();
        this.f34662f = false;
    }
}
