package io.realm;

import android.content.Context;
import android.os.SystemClock;
import io.realm.exceptions.RealmError;
import io.realm.exceptions.RealmException;
import io.realm.exceptions.RealmMigrationNeededException;
import io.realm.exceptions.RealmPrimaryKeyConstraintException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectStore;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.OsSharedRealm;
import io.realm.internal.Table;
import io.realm.internal.Util;
import io.realm.log.RealmLog;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Realm.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class M extends AbstractC3452a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f34552m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static U f34553n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AbstractC3489g0 f34554l;

    /* JADX INFO: compiled from: Realm.java */
    public interface a {
        void a(M m10);
    }

    private M(S s10, OsSharedRealm.a aVar) {
        super(s10, d1(s10.i().n()), aVar);
        this.f34554l = new C3584t(this, new io.realm.internal.b(this.f34659c.n(), this.f34661e.getSchemaInfo()));
        if (this.f34659c.s()) {
            io.realm.internal.p pVarN = this.f34659c.n();
            Iterator<Class<? extends Z>> it = pVarN.k().iterator();
            while (it.hasNext()) {
                String strU = Table.u(pVarN.m(it.next()));
                if (!this.f34661e.hasTable(strU)) {
                    this.f34661e.close();
                    throw new RealmMigrationNeededException(this.f34659c.k(), String.format(Locale.US, "Cannot open the read only Realm. '%s' is missing.", Table.l(strU)));
                }
            }
        }
    }

    private void G0(Class<? extends Z> cls) {
        if (o1(cls)) {
            return;
        }
        throw new IllegalArgumentException("A RealmObject with no @PrimaryKey cannot be updated: " + cls.toString());
    }

    private void H0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException("maxDepth must be > 0. It was: " + i10);
    }

    private <E extends Z> void L0(E e10) {
        if (e10 == null) {
            throw new IllegalArgumentException("Null objects cannot be copied into Realm.");
        }
    }

    private <E extends Z> void M0(E e10) {
        if (e10 == null) {
            throw new IllegalArgumentException("Null objects cannot be copied from Realm.");
        }
        if (!AbstractC3465c0.Cn(e10) || !AbstractC3465c0.En(e10)) {
            throw new IllegalArgumentException("Only valid managed objects can be copied from Realm.");
        }
        if (e10 instanceof DynamicRealmObject) {
            throw new IllegalArgumentException("DynamicRealmObject cannot be copied from Realm.");
        }
    }

    private <E extends Z> E Y0(E e10, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        i();
        if (!m0()) {
            throw new IllegalStateException("`copyOrUpdate` can only be called inside a write transaction.");
        }
        if (this.f34659c.n().u(Util.c(e10.getClass()))) {
            throw new IllegalArgumentException("Embedded objects cannot be copied into Realm by themselves. They need to be attached to a parent object");
        }
        try {
            return (E) this.f34659c.n().c(this, e10, z10, map, set);
        } catch (RuntimeException e11) {
            if (e11.getMessage().startsWith("Attempting to create an object of type")) {
                throw new RealmPrimaryKeyConstraintException(e11.getMessage());
            }
            throw e11;
        }
    }

    private <E extends Z> E c1(E e10, int i10, Map<Z, io.realm.internal.o.a<Z>> map) {
        i();
        return (E) this.f34659c.n().e(e10, i10, map);
    }

    private static OsSchemaInfo d1(io.realm.internal.p pVar) {
        return new OsSchemaInfo(pVar.h().values());
    }

    static M e1(S s10, OsSharedRealm.a aVar) {
        return new M(s10, aVar);
    }

    static M f1(OsSharedRealm osSharedRealm) {
        return new M(osSharedRealm);
    }

    public static Object l1() {
        try {
            Constructor<?> constructor = DefaultRealmModule.class.getDeclaredConstructors()[0];
            constructor.setAccessible(true);
            return constructor.newInstance(new Object[0]);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e10) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e10);
        } catch (InstantiationException e11) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e11);
        } catch (InvocationTargetException e12) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e12);
        }
    }

    public static M m1(U u10) {
        if (u10 != null) {
            return (M) S.e(u10, M.class);
        }
        throw new IllegalArgumentException("A non-null RealmConfiguration must be provided");
    }

    public static synchronized void p1(Context context) {
        q1(context, "");
    }

    private static void q1(Context context, String str) {
        if (AbstractC3452a.f34653h == null) {
            if (context == null) {
                throw new IllegalArgumentException("Non-null context required.");
            }
            y0(context);
            if (v1(context)) {
                throw new RealmError("Could not initialize Realm: Instant apps are not currently supported.");
            }
            io.realm.internal.n.a(context);
            w1(new U.a(context).b());
            io.realm.internal.i.e().h(context, str, new io.realm.internal.i.a() { // from class: io.realm.K
            }, new io.realm.internal.i.b() { // from class: io.realm.L
            });
            if (context.getApplicationContext() != null) {
                AbstractC3452a.f34653h = context.getApplicationContext();
            } else {
                AbstractC3452a.f34653h = context;
            }
            OsSharedRealm.initialize(new File(context.getFilesDir(), ".realm.temp"));
        }
    }

    private static boolean v1(Context context) {
        return context.getPackageManager().isInstantApp();
    }

    public static void w1(U u10) {
        if (u10 == null) {
            throw new IllegalArgumentException("A non-null RealmConfiguration must be provided");
        }
        synchronized (f34552m) {
            f34553n = u10;
        }
    }

    private static void y0(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            if (filesDir.exists()) {
                return;
            } else {
                try {
                    filesDir.mkdirs();
                } catch (SecurityException unused) {
                }
            }
        }
        if (filesDir == null || !filesDir.exists()) {
            long[] jArr = {1, 2, 5, 10, 16};
            long j10 = 0;
            int i10 = -1;
            do {
                if (context.getFilesDir() != null && context.getFilesDir().exists()) {
                    break;
                }
                i10++;
                long j11 = jArr[Math.min(i10, 4)];
                SystemClock.sleep(j11);
                j10 += j11;
            } while (j10 <= 200);
        }
        if (context.getFilesDir() == null || !context.getFilesDir().exists()) {
            throw new IllegalStateException("Context.getFilesDir() returns " + context.getFilesDir() + " which is not an existing directory. See https://issuetracker.google.com/issues/36918154");
        }
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ void H() {
        super.H();
    }

    public <E extends Z> E N0(E e10) {
        return (E) V0(e10, Integer.MAX_VALUE);
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ U U() {
        return super.U();
    }

    public <E extends Z> E V0(E e10, int i10) {
        H0(i10);
        M0(e10);
        return (E) c1(e10, i10, new HashMap());
    }

    @Override // io.realm.AbstractC3452a
    public AbstractC3489g0 W() {
        return this.f34554l;
    }

    public <E extends Z> List<E> W0(Iterable<E> iterable) {
        return X0(iterable, Integer.MAX_VALUE);
    }

    public <E extends Z> List<E> X0(Iterable<E> iterable, int i10) {
        H0(i10);
        if (iterable == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = iterable instanceof Collection ? new ArrayList(((Collection) iterable).size()) : new ArrayList();
        HashMap map = new HashMap();
        for (E e10 : iterable) {
            M0(e10);
            arrayList.add(c1(e10, i10, map));
        }
        return arrayList;
    }

    public <E extends Z> E Z0(E e10, EnumC3590u... enumC3590uArr) {
        L0(e10);
        return (E) Y0(e10, false, new HashMap(), Util.h(enumC3590uArr));
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    public <E extends Z> List<E> a1(Iterable<E> iterable, EnumC3590u... enumC3590uArr) {
        if (iterable == null) {
            return new ArrayList();
        }
        ArrayList arrayList = iterable instanceof Collection ? new ArrayList(((Collection) iterable).size()) : new ArrayList();
        HashMap map = new HashMap();
        for (E e10 : iterable) {
            L0(e10);
            arrayList.add(Y0(e10, false, map, Util.h(enumC3590uArr)));
        }
        return arrayList;
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ boolean b0() {
        return super.b0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends Z> E b1(E e10, EnumC3590u... enumC3590uArr) {
        L0(e10);
        G0(e10.getClass());
        return (E) Y0(e10, true, new HashMap(), Util.h(enumC3590uArr));
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ void beginTransaction() {
        super.beginTransaction();
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ boolean c0() {
        return super.c0();
    }

    @Override // io.realm.AbstractC3452a, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    public <E extends Z> E g1(Class<E> cls) {
        i();
        io.realm.internal.p pVarN = this.f34659c.n();
        if (!pVarN.u(cls)) {
            return (E) j1(cls, true, Collections.EMPTY_LIST);
        }
        throw new IllegalArgumentException("This class is marked embedded. Use `createEmbeddedObject(class, parent, property)` instead:  " + pVarN.m(cls));
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ String getPath() {
        return super.getPath();
    }

    public <E extends Z> E h1(Class<E> cls, Object obj) {
        i();
        io.realm.internal.p pVarN = this.f34659c.n();
        if (!pVarN.u(cls)) {
            return (E) i1(cls, obj, true, Collections.EMPTY_LIST);
        }
        throw new IllegalArgumentException("This class is marked embedded. Use `createEmbeddedObject(class, parent, property)` instead:  " + pVarN.m(cls));
    }

    <E extends Z> E i1(Class<E> cls, Object obj, boolean z10, List<String> list) {
        return (E) this.f34659c.n().v(cls, this, OsObject.createWithPrimaryKey(this.f34554l.m(cls), obj), this.f34554l.h(cls), z10, list);
    }

    <E extends Z> E j1(Class<E> cls, boolean z10, List<String> list) {
        Table tableM = this.f34554l.m(cls);
        if (OsObjectStore.c(this.f34661e, this.f34659c.n().m(cls)) == null) {
            return (E) this.f34659c.n().v(cls, this, OsObject.create(tableM), this.f34554l.h(cls), z10, list);
        }
        throw new RealmException(String.format(Locale.US, "'%s' has a primary key, use 'createObject(Class<E>, Object)' instead.", tableM.k()));
    }

    public void k1(a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("Transaction should not be null");
        }
        i();
        h();
        beginTransaction();
        try {
            aVar.a(this);
            H();
        } catch (Throwable th) {
            if (m0()) {
                a();
            } else {
                RealmLog.g("Could not cancel transaction, not currently in a transaction.", new Object[0]);
            }
            throw th;
        }
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ boolean m0() {
        return super.m0();
    }

    Table n1(Class<? extends Z> cls) {
        return this.f34554l.m(cls);
    }

    boolean o1(Class<? extends Z> cls) {
        return this.f34659c.n().o(cls);
    }

    public void r1(Z z10) {
        k();
        if (z10 == null) {
            throw new IllegalArgumentException("Null object cannot be inserted into Realm.");
        }
        this.f34659c.n().q(this, z10, new HashMap());
    }

    public void s1(Collection<? extends Z> collection) {
        k();
        if (collection == null) {
            throw new IllegalArgumentException("Null objects cannot be inserted into Realm.");
        }
        if (collection.isEmpty()) {
            return;
        }
        this.f34659c.n().r(this, collection);
    }

    @Override // io.realm.AbstractC3452a
    public /* bridge */ /* synthetic */ void t0() {
        super.t0();
    }

    public void t1(Z z10) {
        k();
        if (z10 == null) {
            throw new IllegalArgumentException("Null object cannot be inserted into Realm.");
        }
        this.f34659c.n().s(this, z10, new HashMap());
    }

    public void u1(Collection<? extends Z> collection) {
        k();
        if (collection == null) {
            throw new IllegalArgumentException("Null objects cannot be inserted into Realm.");
        }
        if (collection.isEmpty()) {
            return;
        }
        this.f34659c.n().t(this, collection);
    }

    public <E extends Z> RealmQuery<E> x1(Class<E> cls) {
        i();
        return RealmQuery.i(this, cls);
    }

    private M(OsSharedRealm osSharedRealm) {
        super(osSharedRealm);
        this.f34554l = new C3584t(this, new io.realm.internal.b(this.f34659c.n(), osSharedRealm.getSchemaInfo()));
    }
}
