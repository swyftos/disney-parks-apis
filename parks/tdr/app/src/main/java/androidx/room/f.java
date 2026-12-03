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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    protected volatile T1.b f12605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f12606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Executor f12607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T1.c f12608d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f12611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    protected List<b> f12612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ReentrantReadWriteLock f12613i = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ThreadLocal<Integer> f12614j = new ThreadLocal<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<String, Object> f12615k = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.room.d f12609e = e();

    /* JADX INFO: compiled from: RoomDatabase.java */
    public static class a<T extends f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f12616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f12617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f12618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<b> f12619d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Executor f12620e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f12621f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private T1.c.InterfaceC0047c f12622g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f12623h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f12625j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f12627l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Set<Integer> f12629n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Set<Integer> f12630o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f12631p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private File f12632q;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c f12624i = c.AUTOMATIC;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f12626k = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final d f12628m = new d();

        a(Context context, Class<T> cls, String str) {
            this.f12618c = context;
            this.f12616a = cls;
            this.f12617b = str;
        }

        public a<T> a(b bVar) {
            if (this.f12619d == null) {
                this.f12619d = new ArrayList<>();
            }
            this.f12619d.add(bVar);
            return this;
        }

        public a<T> b(Q1.a... aVarArr) {
            if (this.f12630o == null) {
                this.f12630o = new HashSet();
            }
            for (Q1.a aVar : aVarArr) {
                this.f12630o.add(Integer.valueOf(aVar.f3766a));
                this.f12630o.add(Integer.valueOf(aVar.f3767b));
            }
            this.f12628m.b(aVarArr);
            return this;
        }

        public a<T> c() {
            this.f12623h = true;
            return this;
        }

        @SuppressLint({"RestrictedApi"})
        public T d() {
            Executor executor;
            if (this.f12618c == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            if (this.f12616a == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            Executor executor2 = this.f12620e;
            if (executor2 == null && this.f12621f == null) {
                Executor executorG = p041i.c.g();
                this.f12621f = executorG;
                this.f12620e = executorG;
            } else if (executor2 != null && this.f12621f == null) {
                this.f12621f = executor2;
            } else if (executor2 == null && (executor = this.f12621f) != null) {
                this.f12620e = executor;
            }
            Set<Integer> set = this.f12630o;
            if (set != null && this.f12629n != null) {
                for (Integer num : set) {
                    if (this.f12629n.contains(num)) {
                        throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + num);
                    }
                }
            }
            if (this.f12622g == null) {
                this.f12622g = new U1.c();
            }
            String str = this.f12631p;
            if (str != null || this.f12632q != null) {
                if (this.f12617b == null) {
                    throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                }
                if (str != null && this.f12632q != null) {
                    throw new IllegalArgumentException("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                }
                this.f12622g = new l(str, this.f12632q, this.f12622g);
            }
            Context context = this.f12618c;
            androidx.room.a aVar = new androidx.room.a(context, this.f12617b, this.f12622g, this.f12628m, this.f12619d, this.f12623h, this.f12624i.b(context), this.f12620e, this.f12621f, this.f12625j, this.f12626k, this.f12627l, this.f12629n, this.f12631p, this.f12632q);
            T t5 = (T) e.b(this.f12616a, "_Impl");
            t5.n(aVar);
            return t5;
        }

        public a<T> e() {
            this.f12626k = false;
            this.f12627l = true;
            return this;
        }

        public a<T> f(T1.c.InterfaceC0047c interfaceC0047c) {
            this.f12622g = interfaceC0047c;
            return this;
        }

        public a<T> g(Executor executor) {
            this.f12620e = executor;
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
        private HashMap<Integer, TreeMap<Integer, Q1.a>> f12637a = new HashMap<>();

        private void a(Q1.a aVar) {
            int i5 = aVar.f3766a;
            int i6 = aVar.f3767b;
            TreeMap<Integer, Q1.a> treeMap = this.f12637a.get(Integer.valueOf(i5));
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                this.f12637a.put(Integer.valueOf(i5), treeMap);
            }
            Q1.a aVar2 = treeMap.get(Integer.valueOf(i6));
            if (aVar2 != null) {
                Log.w("ROOM", "Overriding migration " + aVar2 + " with " + aVar);
            }
            treeMap.put(Integer.valueOf(i6), aVar);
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
        private List<Q1.a> d(List<Q1.a> list, boolean z4, int i5, int i6) {
            TreeMap<Integer, Q1.a> treeMap;
            Set<Integer> setKeySet;
            Iterator<Integer> it;
            int iIntValue;
            boolean z5;
            while (true) {
                if (z4) {
                    if (i5 >= i6) {
                        break;
                    }
                    treeMap = this.f12637a.get(Integer.valueOf(i5));
                    if (treeMap == null) {
                        return null;
                    }
                    if (z4) {
                        setKeySet = treeMap.descendingKeySet();
                    } else {
                        setKeySet = treeMap.keySet();
                    }
                    it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            iIntValue = i5;
                            z5 = false;
                            break;
                        }
                        Integer next = it.next();
                        iIntValue = next.intValue();
                        if (!z4) {
                            if (iIntValue >= i6 && iIntValue < i5) {
                                list.add(treeMap.get(next));
                                z5 = true;
                                break;
                            }
                        } else if (iIntValue <= i6 && iIntValue > i5) {
                            list.add(treeMap.get(next));
                            z5 = true;
                            break;
                        }
                    }
                    if (!z5) {
                        return null;
                    }
                    i5 = iIntValue;
                } else {
                    if (i5 <= i6) {
                        break;
                    }
                    treeMap = this.f12637a.get(Integer.valueOf(i5));
                    if (treeMap == null) {
                        return null;
                    }
                    if (z4) {
                        setKeySet = treeMap.descendingKeySet();
                    } else {
                        setKeySet = treeMap.keySet();
                    }
                    it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            iIntValue = i5;
                            z5 = false;
                            break;
                        }
                        Integer next2 = it.next();
                        iIntValue = next2.intValue();
                        if (!z4) {
                            if (iIntValue <= i6) {
                                continue;
                            }
                        } else if (iIntValue >= i6) {
                            continue;
                        }
                    }
                    if (!z5) {
                        return null;
                    }
                    i5 = iIntValue;
                }
            }
            return list;
        }

        public void b(Q1.a... aVarArr) {
            for (Q1.a aVar : aVarArr) {
                a(aVar);
            }
        }

        public List<Q1.a> c(int i5, int i6) {
            if (i5 == i6) {
                return Collections.EMPTY_LIST;
            }
            return d(new ArrayList(), i6 > i5, i5, i6);
        }
    }

    private static boolean p() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void a() {
        if (!this.f12610f && p()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void b() {
        if (!m() && this.f12614j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public void c() {
        a();
        T1.b bVarX0 = this.f12608d.x0();
        this.f12609e.o(bVarX0);
        bVarX0.beginTransaction();
    }

    public T1.f d(String str) {
        a();
        b();
        return this.f12608d.x0().n0(str);
    }

    protected abstract androidx.room.d e();

    protected abstract T1.c f(androidx.room.a aVar);

    @Deprecated
    public void g() {
        this.f12608d.x0().K();
        if (m()) {
            return;
        }
        this.f12609e.h();
    }

    Lock h() {
        return this.f12613i.readLock();
    }

    public androidx.room.d i() {
        return this.f12609e;
    }

    public T1.c j() {
        return this.f12608d;
    }

    public Executor k() {
        return this.f12606b;
    }

    public Executor l() {
        return this.f12607c;
    }

    public boolean m() {
        return this.f12608d.x0().P0();
    }

    public void n(androidx.room.a aVar) {
        T1.c cVarF = f(aVar);
        this.f12608d = cVarF;
        if (cVarF instanceof k) {
            ((k) cVarF).c(aVar);
        }
        boolean z4 = aVar.f12568g == c.WRITE_AHEAD_LOGGING;
        this.f12608d.setWriteAheadLoggingEnabled(z4);
        this.f12612h = aVar.f12566e;
        this.f12606b = aVar.f12569h;
        this.f12607c = new n(aVar.f12570i);
        this.f12610f = aVar.f12567f;
        this.f12611g = z4;
        if (aVar.f12571j) {
            this.f12609e.k(aVar.f12563b, aVar.f12564c);
        }
    }

    protected void o(T1.b bVar) {
        this.f12609e.f(bVar);
    }

    public boolean q() {
        T1.b bVar = this.f12605a;
        return bVar != null && bVar.isOpen();
    }

    public Cursor r(T1.e eVar) {
        return s(eVar, null);
    }

    public Cursor s(T1.e eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? this.f12608d.x0().D(eVar, cancellationSignal) : this.f12608d.x0().a0(eVar);
    }

    @Deprecated
    public void t() {
        this.f12608d.x0().C();
    }

    /* JADX INFO: compiled from: RoomDatabase.java */
    public static abstract class b {
        public void a(T1.b bVar) {
        }

        public void b(T1.b bVar) {
        }

        public void c(T1.b bVar) {
        }
    }
}
