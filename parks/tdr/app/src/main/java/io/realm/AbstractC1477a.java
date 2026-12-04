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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class AbstractC1477a implements Closeable {
    static volatile Context h;
    static final p027j7.a i = p027j7.a.h();
    public static final p027j7.a j = p027j7.a.k();
    public static final e k = new e();
    final boolean a;
    final long b;
    protected final U c;
    private S d;
    public OsSharedRealm e;
    private boolean f;
    private OsSharedRealm.SchemaChangedCallback g;

    /* JADX INFO: renamed from: io.realm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseRealm.java */
    class C0087a implements OsSharedRealm.SchemaChangedCallback {
        C0087a() {
        }

        @Override // io.realm.internal.OsSharedRealm.SchemaChangedCallback
        public void onSchemaChanged() {
            AbstractC1514g0 abstractC1514g0Y = AbstractC1477a.this.Y();
            if (abstractC1514g0Y != null) {
                abstractC1514g0Y.r();
            }
            if (AbstractC1477a.this instanceof M) {
                abstractC1514g0Y.f();
            }
        }
    }

    /* JADX INFO: renamed from: io.realm.a$b */
    /* JADX INFO: compiled from: BaseRealm.java */
    class b implements OsSharedRealm.InitializationCallback {
        final /* synthetic */ M.a a;

        b(M.a aVar) {
            this.a = aVar;
        }

        @Override // io.realm.internal.OsSharedRealm.InitializationCallback
        public void onInit(OsSharedRealm osSharedRealm) {
            this.a.a(M.f1(osSharedRealm));
        }
    }

    /* JADX INFO: renamed from: io.realm.a$c */
    /* JADX INFO: compiled from: BaseRealm.java */
    class c implements OsSharedRealm.MigrationCallback {
        final /* synthetic */ Y a;

        c(Y y) {
            this.a = y;
        }

        @Override // io.realm.internal.OsSharedRealm.MigrationCallback
        public void onMigrationNeeded(OsSharedRealm osSharedRealm, long j, long j2) {
            this.a.a(C1574n.F0(osSharedRealm), j, j2);
        }
    }

    /* JADX INFO: renamed from: io.realm.a$d */
    /* JADX INFO: compiled from: BaseRealm.java */
    public static final class d {
        private AbstractC1477a a;
        private io.realm.internal.q b;
        private io.realm.internal.c c;
        private boolean d;
        private List<String> e;

        public void a() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = false;
            this.e = null;
        }

        public boolean b() {
            return this.d;
        }

        public io.realm.internal.c c() {
            return this.c;
        }

        public List<String> d() {
            return this.e;
        }

        AbstractC1477a e() {
            return this.a;
        }

        public io.realm.internal.q f() {
            return this.b;
        }

        public void g(AbstractC1477a abstractC1477a, io.realm.internal.q qVar, io.realm.internal.c cVar, boolean z, List<String> list) {
            this.a = abstractC1477a;
            this.b = qVar;
            this.c = cVar;
            this.d = z;
            this.e = list;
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

    AbstractC1477a(S s, OsSchemaInfo osSchemaInfo, OsSharedRealm.a aVar) {
        this(s.i(), osSchemaInfo, aVar);
        this.d = s;
    }

    private static OsSharedRealm.MigrationCallback O(Y y) {
        return new c(y);
    }

    void E() {
        if (this.c.u()) {
            throw new UnsupportedOperationException("You cannot perform destructive changes to a schema of a synced Realm");
        }
    }

    public void G() {
        i();
        this.e.commitTransaction();
    }

    void P() {
        this.d = null;
        OsSharedRealm osSharedRealm = this.e;
        if (osSharedRealm == null || !this.f) {
            return;
        }
        osSharedRealm.close();
        this.e = null;
    }

    <E extends Z> E Q(Class<E> cls, long j2, boolean z, List<String> list) {
        return (E) this.c.n().v(cls, this, Y().m(cls).v(j2), Y().h(cls), z, list);
    }

    <E extends Z> E R(Class<E> cls, String str, long j2) {
        boolean z = str != null;
        Table tableN = z ? Y().n(str) : Y().m(cls);
        if (z) {
            return new DynamicRealmObject(this, j2 != -1 ? tableN.j(j2) : io.realm.internal.f.INSTANCE);
        }
        return (E) this.c.n().v(cls, this, j2 != -1 ? tableN.v(j2) : io.realm.internal.f.INSTANCE, Y().h(cls), false, Collections.EMPTY_LIST);
    }

    <E extends Z> E T(Class<E> cls, String str, UncheckedRow uncheckedRow) {
        return str != null ? new DynamicRealmObject(this, CheckedRow.h(uncheckedRow)) : (E) this.c.n().v(cls, this, uncheckedRow, Y().h(cls), false, Collections.EMPTY_LIST);
    }

    public U U() {
        return this.c;
    }

    public abstract AbstractC1514g0 Y();

    OsSharedRealm Z() {
        return this.e;
    }

    public void a() {
        i();
        this.e.cancelTransaction();
    }

    public boolean b0() {
        if (!this.a && this.b != Thread.currentThread().getId()) {
            throw new IllegalStateException("Realm access from incorrect thread. Realm objects can only be accessed on the thread they were created.");
        }
        OsSharedRealm osSharedRealm = this.e;
        return osSharedRealm == null || osSharedRealm.isClosed();
    }

    public void beginTransaction() {
        i();
        this.e.beginTransaction();
    }

    protected void c() {
        if (Z().capabilities.a() && !U().q()) {
            throw new RealmException("Queries on the UI thread have been disabled. They can be enabled by setting 'RealmConfiguration.Builder.allowQueriesOnUiThread(true)'.");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.a && this.b != Thread.currentThread().getId()) {
            throw new IllegalStateException("Realm access from incorrect thread. Realm instance can only be closed on the thread it was created.");
        }
        S s = this.d;
        if (s != null) {
            s.o(this);
        } else {
            P();
        }
    }

    protected void finalize() throws Throwable {
        OsSharedRealm osSharedRealm;
        if (this.f && (osSharedRealm = this.e) != null && !osSharedRealm.isClosed()) {
            RealmLog.g("Remember to call close() on all Realm instances. Realm %s is being finalized without being closed, this can lead to running out of native memory.", this.c.k());
            S s = this.d;
            if (s != null) {
                s.n();
            }
        }
        super.finalize();
    }

    public String getPath() {
        return this.c.k();
    }

    protected void h() {
        if (Z().capabilities.a() && !U().r()) {
            throw new RealmException("Running transactions on the UI thread has been disabled. It can be enabled by setting 'RealmConfiguration.Builder.allowWritesOnUiThread(true)'.");
        }
    }

    protected void i() {
        OsSharedRealm osSharedRealm = this.e;
        if (osSharedRealm == null || osSharedRealm.isClosed()) {
            throw new IllegalStateException("This Realm instance has already been closed, making it unusable.");
        }
        if (!this.a && this.b != Thread.currentThread().getId()) {
            throw new IllegalStateException("Realm access from incorrect thread. Realm objects can only be accessed on the thread they were created.");
        }
    }

    public boolean j0() {
        OsSharedRealm osSharedRealm = this.e;
        if (osSharedRealm == null || osSharedRealm.isClosed()) {
            throw new IllegalStateException("This Realm instance has already been closed, making it unusable.");
        }
        return this.a;
    }

    protected void k() {
        if (!q0()) {
            throw new IllegalStateException("Changing Realm data can only be done from inside a transaction.");
        }
    }

    public boolean q0() {
        i();
        return this.e.isInTransaction();
    }

    public void w0() {
        i();
        c();
        if (q0()) {
            throw new IllegalStateException("Cannot refresh a Realm instance inside a transaction.");
        }
        this.e.refresh();
    }

    AbstractC1477a(U u, OsSchemaInfo osSchemaInfo, OsSharedRealm.a aVar) {
        this.g = new C0087a();
        this.b = Thread.currentThread().getId();
        this.c = u;
        this.d = null;
        OsSharedRealm.MigrationCallback migrationCallbackO = (osSchemaInfo == null || u.i() == null) ? null : O(u.i());
        M.a aVarG = u.g();
        OsSharedRealm osSharedRealm = OsSharedRealm.getInstance(new OsRealmConfig.b(u).c(new File(h.getFilesDir(), ".realm.temp")).a(true).e(migrationCallbackO).f(osSchemaInfo).d(aVarG != null ? new b(aVarG) : null), aVar);
        this.e = osSharedRealm;
        this.a = osSharedRealm.isFrozen();
        this.f = true;
        this.e.registerSchemaChangedCallback(this.g);
    }

    AbstractC1477a(OsSharedRealm osSharedRealm) {
        this.g = new C0087a();
        this.b = Thread.currentThread().getId();
        this.c = osSharedRealm.getConfiguration();
        this.d = null;
        this.e = osSharedRealm;
        this.a = osSharedRealm.isFrozen();
        this.f = false;
    }
}
