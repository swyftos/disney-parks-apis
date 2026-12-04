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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class M extends AbstractC1477a {
    private static final Object m = new Object();
    private static U n;
    private final AbstractC1514g0 l;

    /* JADX INFO: compiled from: Realm.java */
    public interface a {
        void a(M m);
    }

    private M(S s, OsSharedRealm.a aVar) {
        super(s, d1(s.i().n()), aVar);
        this.l = new C1605t(this, new io.realm.internal.b(this.c.n(), this.e.getSchemaInfo()));
        if (this.c.s()) {
            io.realm.internal.p pVarN = this.c.n();
            Iterator<Class<? extends Z>> it = pVarN.k().iterator();
            while (it.hasNext()) {
                String strU = Table.u(pVarN.m(it.next()));
                if (!this.e.hasTable(strU)) {
                    this.e.close();
                    throw new RealmMigrationNeededException(this.c.k(), String.format(Locale.US, "Cannot open the read only Realm. '%s' is missing.", Table.l(strU)));
                }
            }
        }
    }

    private static void E0(Context context) {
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
            long j = 0;
            int i = -1;
            do {
                if (context.getFilesDir() != null && context.getFilesDir().exists()) {
                    break;
                }
                i++;
                long j2 = jArr[Math.min(i, 4)];
                SystemClock.sleep(j2);
                j += j2;
            } while (j <= 200);
        }
        if (context.getFilesDir() == null || !context.getFilesDir().exists()) {
            throw new IllegalStateException("Context.getFilesDir() returns " + context.getFilesDir() + " which is not an existing directory. See https://issuetracker.google.com/issues/36918154");
        }
    }

    private void F0(Class<? extends Z> cls) {
        if (o1(cls)) {
            return;
        }
        throw new IllegalArgumentException("A RealmObject with no @PrimaryKey cannot be updated: " + cls.toString());
    }

    private void K0(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException("maxDepth must be > 0. It was: " + i);
    }

    private <E extends Z> void L0(E e) {
        if (e == null) {
            throw new IllegalArgumentException("Null objects cannot be copied into Realm.");
        }
    }

    private <E extends Z> void N0(E e) {
        if (e == null) {
            throw new IllegalArgumentException("Null objects cannot be copied from Realm.");
        }
        if (!AbstractC1490c0.Wm(e) || !AbstractC1490c0.Ym(e)) {
            throw new IllegalArgumentException("Only valid managed objects can be copied from Realm.");
        }
        if (e instanceof DynamicRealmObject) {
            throw new IllegalArgumentException("DynamicRealmObject cannot be copied from Realm.");
        }
    }

    private <E extends Z> E Y0(E e, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        i();
        if (!q0()) {
            throw new IllegalStateException("`copyOrUpdate` can only be called inside a write transaction.");
        }
        if (this.c.n().u(Util.c(e.getClass()))) {
            throw new IllegalArgumentException("Embedded objects cannot be copied into Realm by themselves. They need to be attached to a parent object");
        }
        try {
            return (E) this.c.n().c(this, e, z, map, set);
        } catch (RuntimeException e2) {
            if (e2.getMessage().startsWith("Attempting to create an object of type")) {
                throw new RealmPrimaryKeyConstraintException(e2.getMessage());
            }
            throw e2;
        }
    }

    private <E extends Z> E c1(E e, int i, Map<Z, io.realm.internal.o.a<Z>> map) {
        i();
        return (E) this.c.n().e(e, i, map);
    }

    private static OsSchemaInfo d1(io.realm.internal.p pVar) {
        return new OsSchemaInfo(pVar.h().values());
    }

    static M e1(S s, OsSharedRealm.a aVar) {
        return new M(s, aVar);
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
        } catch (IllegalAccessException e) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e);
        } catch (InstantiationException e2) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e2);
        } catch (InvocationTargetException e3) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e3);
        }
    }

    public static M m1(U u) {
        if (u != null) {
            return (M) S.e(u, M.class);
        }
        throw new IllegalArgumentException("A non-null RealmConfiguration must be provided");
    }

    public static synchronized void p1(Context context) {
        q1(context, "");
    }

    private static void q1(Context context, String str) {
        if (AbstractC1477a.h == null) {
            if (context == null) {
                throw new IllegalArgumentException("Non-null context required.");
            }
            E0(context);
            if (v1(context)) {
                throw new RealmError("Could not initialize Realm: Instant apps are not currently supported.");
            }
            io.realm.internal.n.a(context);
            w1(new U.a(context).b());
            io.realm.internal.i.e().h(context, str, new io.realm.internal.i.a() { // from class: io.realm.K
            }, new io.realm.internal.i.b() { // from class: io.realm.L
            });
            if (context.getApplicationContext() != null) {
                AbstractC1477a.h = context.getApplicationContext();
            } else {
                AbstractC1477a.h = context;
            }
            OsSharedRealm.initialize(new File(context.getFilesDir(), ".realm.temp"));
        }
    }

    private static boolean v1(Context context) {
        return context.getPackageManager().isInstantApp();
    }

    public static void w1(U u) {
        if (u == null) {
            throw new IllegalArgumentException("A non-null RealmConfiguration must be provided");
        }
        synchronized (m) {
            n = u;
        }
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ void G() {
        super.G();
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ U U() {
        return super.U();
    }

    public <E extends Z> E U0(E e) {
        return (E) V0(e, Integer.MAX_VALUE);
    }

    public <E extends Z> E V0(E e, int i) {
        K0(i);
        N0(e);
        return (E) c1(e, i, new HashMap());
    }

    public <E extends Z> List<E> W0(Iterable<E> iterable) {
        return X0(iterable, Integer.MAX_VALUE);
    }

    public <E extends Z> List<E> X0(Iterable<E> iterable, int i) {
        K0(i);
        if (iterable == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = iterable instanceof Collection ? new ArrayList(((Collection) iterable).size()) : new ArrayList();
        HashMap map = new HashMap();
        for (E e : iterable) {
            N0(e);
            arrayList.add(c1(e, i, map));
        }
        return arrayList;
    }

    @Override // io.realm.AbstractC1477a
    public AbstractC1514g0 Y() {
        return this.l;
    }

    public <E extends Z> E Z0(E e, EnumC1610u... enumC1610uArr) {
        L0(e);
        return (E) Y0(e, false, new HashMap(), Util.h(enumC1610uArr));
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    public <E extends Z> List<E> a1(Iterable<E> iterable, EnumC1610u... enumC1610uArr) {
        if (iterable == null) {
            return new ArrayList();
        }
        ArrayList arrayList = iterable instanceof Collection ? new ArrayList(((Collection) iterable).size()) : new ArrayList();
        HashMap map = new HashMap();
        for (E e : iterable) {
            L0(e);
            arrayList.add(Y0(e, false, map, Util.h(enumC1610uArr)));
        }
        return arrayList;
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ boolean b0() {
        return super.b0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E extends Z> E b1(E e, EnumC1610u... enumC1610uArr) {
        L0(e);
        F0(e.getClass());
        return (E) Y0(e, true, new HashMap(), Util.h(enumC1610uArr));
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ void beginTransaction() {
        super.beginTransaction();
    }

    @Override // io.realm.AbstractC1477a, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    public <E extends Z> E g1(Class<E> cls) {
        i();
        io.realm.internal.p pVarN = this.c.n();
        if (!pVarN.u(cls)) {
            return (E) j1(cls, true, Collections.EMPTY_LIST);
        }
        throw new IllegalArgumentException("This class is marked embedded. Use `createEmbeddedObject(class, parent, property)` instead:  " + pVarN.m(cls));
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ String getPath() {
        return super.getPath();
    }

    public <E extends Z> E h1(Class<E> cls, Object obj) {
        i();
        io.realm.internal.p pVarN = this.c.n();
        if (!pVarN.u(cls)) {
            return (E) i1(cls, obj, true, Collections.EMPTY_LIST);
        }
        throw new IllegalArgumentException("This class is marked embedded. Use `createEmbeddedObject(class, parent, property)` instead:  " + pVarN.m(cls));
    }

    <E extends Z> E i1(Class<E> cls, Object obj, boolean z, List<String> list) {
        return (E) this.c.n().v(cls, this, OsObject.createWithPrimaryKey(this.l.m(cls), obj), this.l.h(cls), z, list);
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ boolean j0() {
        return super.j0();
    }

    <E extends Z> E j1(Class<E> cls, boolean z, List<String> list) {
        Table tableM = this.l.m(cls);
        if (OsObjectStore.c(this.e, this.c.n().m(cls)) == null) {
            return (E) this.c.n().v(cls, this, OsObject.create(tableM), this.l.h(cls), z, list);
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
            G();
        } catch (Throwable th) {
            if (q0()) {
                a();
            } else {
                RealmLog.g("Could not cancel transaction, not currently in a transaction.", new Object[0]);
            }
            throw th;
        }
    }

    Table n1(Class<? extends Z> cls) {
        return this.l.m(cls);
    }

    boolean o1(Class<? extends Z> cls) {
        return this.c.n().o(cls);
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ boolean q0() {
        return super.q0();
    }

    public void r1(Z z) {
        k();
        if (z == null) {
            throw new IllegalArgumentException("Null object cannot be inserted into Realm.");
        }
        this.c.n().q(this, z, new HashMap());
    }

    public void s1(Collection<? extends Z> collection) {
        k();
        if (collection == null) {
            throw new IllegalArgumentException("Null objects cannot be inserted into Realm.");
        }
        if (collection.isEmpty()) {
            return;
        }
        this.c.n().r(this, collection);
    }

    public void t1(Z z) {
        k();
        if (z == null) {
            throw new IllegalArgumentException("Null object cannot be inserted into Realm.");
        }
        this.c.n().s(this, z, new HashMap());
    }

    public void u1(Collection<? extends Z> collection) {
        k();
        if (collection == null) {
            throw new IllegalArgumentException("Null objects cannot be inserted into Realm.");
        }
        if (collection.isEmpty()) {
            return;
        }
        this.c.n().t(this, collection);
    }

    @Override // io.realm.AbstractC1477a
    public /* bridge */ /* synthetic */ void w0() {
        super.w0();
    }

    public <E extends Z> RealmQuery<E> x1(Class<E> cls) {
        i();
        return RealmQuery.i(this, cls);
    }

    private M(OsSharedRealm osSharedRealm) {
        super(osSharedRealm);
        this.l = new C1605t(this, new io.realm.internal.b(this.c.n(), osSharedRealm.getSchemaInfo()));
    }
}
