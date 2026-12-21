package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: RoomDatabase.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    protected volatile S1.b f21957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f21958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f21959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private S1.c f21960d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f21963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    protected List<b> f21964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ReentrantReadWriteLock f21965i = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ThreadLocal<Integer> f21966j = new ThreadLocal<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<String, Object> f21967k = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.room.d f21961e = e();

    /* JADX INFO: compiled from: RoomDatabase.java */
    public static class a<T extends f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f21968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f21969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f21970c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<b> f21971d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Executor f21972e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f21973f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private S1.c.InterfaceC0117c f21974g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f21975h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f21977j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f21979l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Set<Integer> f21981n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Set<Integer> f21982o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f21983p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private File f21984q;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c f21976i = c.AUTOMATIC;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f21978k = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final d f21980m = new d();

        a(Context context, Class<T> cls, String str) {
            this.f21970c = context;
            this.f21968a = cls;
            this.f21969b = str;
        }

        public a<T> a(b bVar) {
            if (this.f21971d == null) {
                this.f21971d = new ArrayList<>();
            }
            this.f21971d.add(bVar);
            return this;
        }

        public a<T> b(P1.a... aVarArr) {
            if (this.f21982o == null) {
                this.f21982o = new HashSet();
            }
            for (P1.a aVar : aVarArr) {
                this.f21982o.add(Integer.valueOf(aVar.f9705a));
                this.f21982o.add(Integer.valueOf(aVar.f9706b));
            }
            this.f21980m.b(aVarArr);
            return this;
        }

        public a<T> c() {
            this.f21975h = true;
            return this;
        }

        @SuppressLint({"RestrictedApi"})
        public T d() {
            Executor executor;
            if (this.f21970c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            if (this.f21968a == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            Executor executor2 = this.f21972e;
            if (executor2 == null && this.f21973f == null) {
                Executor executorG = p105i.c.g();
                this.f21973f = executorG;
                this.f21972e = executorG;
            } else if (executor2 != null && this.f21973f == null) {
                this.f21973f = executor2;
            } else if (executor2 == null && (executor = this.f21973f) != null) {
                this.f21972e = executor;
            }
            Set<Integer> set = this.f21982o;
            if (set != null && this.f21981n != null) {
                for (Integer num : set) {
                    if (this.f21981n.contains(num)) {
                        throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                    }
                }
            }
            if (this.f21974g == null) {
                this.f21974g = new T1.c();
            }
            String str = this.f21983p;
            if (str != null || this.f21984q != null) {
                if (this.f21969b == null) {
                    throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                }
                if (str != null && this.f21984q != null) {
                    throw new IllegalArgumentException("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                }
                this.f21974g = new l(str, this.f21984q, this.f21974g);
            }
            Context context = this.f21970c;
            androidx.room.a aVar = new androidx.room.a(context, this.f21969b, this.f21974g, this.f21980m, this.f21971d, this.f21975h, this.f21976i.b(context), this.f21972e, this.f21973f, this.f21977j, this.f21978k, this.f21979l, this.f21981n, this.f21983p, this.f21984q);
            T t10 = (T) e.b(this.f21968a, "_Impl");
            t10.n(aVar);
            return t10;
        }

        public a<T> e() {
            this.f21978k = false;
            this.f21979l = true;
            return this;
        }

        public a<T> f(S1.c.InterfaceC0117c interfaceC0117c) {
            this.f21974g = interfaceC0117c;
            return this;
        }

        public a<T> g(Executor executor) {
            this.f21972e = executor;
            return this;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.java */
    public enum c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static boolean a(ActivityManager activityManager) {
            return activityManager.isLowRamDevice();
        }

        @SuppressLint({"NewApi"})
        c b(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (activityManager == null || a(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: compiled from: RoomDatabase.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap<Integer, TreeMap<Integer, P1.a>> f21989a = new HashMap<>();

        private void a(P1.a aVar) {
            int i10 = aVar.f9705a;
            int i11 = aVar.f9706b;
            TreeMap<Integer, P1.a> treeMap = this.f21989a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                this.f21989a.put(Integer.valueOf(i10), treeMap);
            }
            P1.a aVar2 = treeMap.get(Integer.valueOf(i11));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i11), aVar);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0019  */
        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:15:0x002c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0050 A[LOOP:0: B:2:0x0000->B:26:0x0050, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:30:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:31:0x004f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:32:0x003d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:34:0x004a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:36:0x0038 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:9:0x0017 A[DONT_INVERT] */
        private List<P1.a> d(List<P1.a> list, boolean z10, int i10, int i11) {
            TreeMap<Integer, P1.a> treeMap;
            Set<Integer> setKeySet;
            Iterator<Integer> it;
            int iIntValue;
            boolean z11;
            while (true) {
                if (z10) {
                    if (i10 >= i11) {
                        break;
                    }
                    treeMap = this.f21989a.get(Integer.valueOf(i10));
                    if (treeMap == null) {
                        return null;
                    }
                    if (z10) {
                        setKeySet = treeMap.descendingKeySet();
                    } else {
                        setKeySet = treeMap.keySet();
                    }
                    it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            iIntValue = i10;
                            z11 = false;
                            break;
                        }
                        Integer next = it.next();
                        iIntValue = next.intValue();
                        if (!z10) {
                            if (iIntValue >= i11 && iIntValue < i10) {
                                list.add(treeMap.get(next));
                                z11 = true;
                                break;
                            }
                        } else if (iIntValue <= i11 && iIntValue > i10) {
                            list.add(treeMap.get(next));
                            z11 = true;
                            break;
                        }
                    }
                    if (!z11) {
                        return null;
                    }
                    i10 = iIntValue;
                } else {
                    if (i10 <= i11) {
                        break;
                    }
                    treeMap = this.f21989a.get(Integer.valueOf(i10));
                    if (treeMap == null) {
                        return null;
                    }
                    if (z10) {
                        setKeySet = treeMap.descendingKeySet();
                    } else {
                        setKeySet = treeMap.keySet();
                    }
                    it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            iIntValue = i10;
                            z11 = false;
                            break;
                        }
                        Integer next2 = it.next();
                        iIntValue = next2.intValue();
                        if (!z10) {
                            if (iIntValue <= i11) {
                                continue;
                            }
                        } else if (iIntValue >= i11) {
                            continue;
                        }
                    }
                    if (!z11) {
                        return null;
                    }
                    i10 = iIntValue;
                }
            }
            return list;
        }

        public void b(P1.a... aVarArr) {
            for (P1.a aVar : aVarArr) {
                a(aVar);
            }
        }

        public List<P1.a> c(int i10, int i11) {
            if (i10 == i11) {
                return Collections.EMPTY_LIST;
            }
            return d(new ArrayList(), i11 > i10, i10, i11);
        }
    }

    private static boolean p() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void a() {
        if (!this.f21962f && p()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!m() && this.f21966j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public void c() {
        a();
        S1.b bVarB0 = this.f21960d.B0();
        this.f21961e.o(bVarB0);
        bVarB0.beginTransaction();
    }

    public S1.f d(String str) {
        a();
        b();
        return this.f21960d.B0().q0(str);
    }

    protected abstract androidx.room.d e();

    protected abstract S1.c f(androidx.room.a aVar);

    @Deprecated
    public void g() {
        this.f21960d.B0().N();
        if (m()) {
            return;
        }
        this.f21961e.h();
    }

    Lock h() {
        return this.f21965i.readLock();
    }

    public androidx.room.d i() {
        return this.f21961e;
    }

    public S1.c j() {
        return this.f21960d;
    }

    public Executor k() {
        return this.f21958b;
    }

    public Executor l() {
        return this.f21959c;
    }

    public boolean m() {
        return this.f21960d.B0().P0();
    }

    public void n(androidx.room.a aVar) {
        S1.c cVarF = f(aVar);
        this.f21960d = cVarF;
        if (cVarF instanceof k) {
            ((k) cVarF).c(aVar);
        }
        boolean z10 = aVar.f21920g == c.WRITE_AHEAD_LOGGING;
        this.f21960d.setWriteAheadLoggingEnabled(z10);
        this.f21964h = aVar.f21918e;
        this.f21958b = aVar.f21921h;
        this.f21959c = new n(aVar.f21922i);
        this.f21962f = aVar.f21919f;
        this.f21963g = z10;
        if (aVar.f21923j) {
            this.f21961e.k(aVar.f21915b, aVar.f21916c);
        }
    }

    protected void o(S1.b bVar) {
        this.f21961e.f(bVar);
    }

    public boolean q() {
        S1.b bVar = this.f21957a;
        return bVar != null && bVar.isOpen();
    }

    public Cursor r(S1.e eVar) {
        return s(eVar, null);
    }

    public Cursor s(S1.e eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? this.f21960d.B0().s0(eVar, cancellationSignal) : this.f21960d.B0().S0(eVar);
    }

    @Deprecated
    public void t() {
        this.f21960d.B0().G();
    }

    /* JADX INFO: compiled from: RoomDatabase.java */
    public static abstract class b {
        public void a(S1.b bVar) {
        }

        public void b(S1.b bVar) {
        }

        public void c(S1.b bVar) {
        }
    }
}
