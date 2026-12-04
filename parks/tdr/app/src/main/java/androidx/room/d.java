package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.p005lifecycle.LiveData;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: InvalidationTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f12579m = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String[] f12581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Set<String>> f12582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final f f12583d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile T1.f f12586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f12587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.room.c f12588i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MultiInstanceInvalidationClient f12590k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    AtomicBoolean f12584e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f12585f = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SuppressLint({"RestrictedApi"})
    final p046j.b<c, C0129d> f12589j = new p046j.b<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Runnable f12591l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final HashMap<String, Integer> f12580a = new HashMap<>();

    /* JADX INFO: compiled from: InvalidationTracker.java */
    class a implements Runnable {
        a() {
        }

        private Set<Integer> a() {
            HashSet hashSet = new HashSet();
            Cursor cursorR = d.this.f12583d.r(new T1.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
            while (cursorR.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(cursorR.getInt(0)));
                } catch (Throwable th) {
                    cursorR.close();
                    throw th;
                }
            }
            cursorR.close();
            if (!hashSet.isEmpty()) {
                d.this.f12586g.t();
            }
            return hashSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            Lock lockH = d.this.f12583d.h();
            Set<Integer> setA = null;
            try {
                try {
                    lockH.lock();
                    if (!d.this.e()) {
                        lockH.unlock();
                        return;
                    }
                    if (!d.this.f12584e.compareAndSet(true, false)) {
                        lockH.unlock();
                        return;
                    }
                    if (d.this.f12583d.m()) {
                        lockH.unlock();
                        return;
                    }
                    f fVar = d.this.f12583d;
                    if (fVar.f12611g) {
                        T1.b bVarX0 = fVar.j().x0();
                        bVarX0.beginTransaction();
                        try {
                            setA = a();
                            bVarX0.C();
                            bVarX0.K();
                        } catch (Throwable th) {
                            bVarX0.K();
                            throw th;
                        }
                    } else {
                        setA = a();
                    }
                    lockH.unlock();
                    if (setA == null || setA.isEmpty()) {
                        return;
                    }
                    synchronized (d.this.f12589j) {
                        try {
                            Iterator<Map.Entry<c, C0129d>> it = d.this.f12589j.iterator();
                            while (it.hasNext()) {
                                it.next().getValue().a(setA);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (SQLiteException | IllegalStateException e5) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e5);
                }
            } catch (Throwable th3) {
                lockH.unlock();
                throw th3;
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f12593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean[] f12594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int[] f12595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12596d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f12597e;

        b(int i5) {
            long[] jArr = new long[i5];
            this.f12593a = jArr;
            boolean[] zArr = new boolean[i5];
            this.f12594b = zArr;
            this.f12595c = new int[i5];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        int[] a() {
            synchronized (this) {
                try {
                    if (this.f12596d && !this.f12597e) {
                        int length = this.f12593a.length;
                        int i5 = 0;
                        while (true) {
                            int i6 = 1;
                            if (i5 >= length) {
                                this.f12597e = true;
                                this.f12596d = false;
                                return this.f12595c;
                            }
                            boolean z4 = this.f12593a[i5] > 0;
                            boolean[] zArr = this.f12594b;
                            if (z4 != zArr[i5]) {
                                int[] iArr = this.f12595c;
                                if (!z4) {
                                    i6 = 2;
                                }
                                iArr[i5] = i6;
                            } else {
                                this.f12595c[i5] = 0;
                            }
                            zArr[i5] = z4;
                            i5++;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(int... iArr) {
            boolean z4;
            synchronized (this) {
                try {
                    z4 = false;
                    for (int i5 : iArr) {
                        long[] jArr = this.f12593a;
                        long j5 = jArr[i5];
                        jArr[i5] = 1 + j5;
                        if (j5 == 0) {
                            z4 = true;
                            this.f12596d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z4;
        }

        boolean c(int... iArr) {
            boolean z4;
            synchronized (this) {
                try {
                    z4 = false;
                    for (int i5 : iArr) {
                        long[] jArr = this.f12593a;
                        long j5 = jArr[i5];
                        jArr[i5] = j5 - 1;
                        if (j5 == 1) {
                            z4 = true;
                            this.f12596d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z4;
        }

        void d() {
            synchronized (this) {
                this.f12597e = false;
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.java */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f12598a;

        public c(String[] strArr) {
            this.f12598a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        boolean a() {
            return false;
        }

        public abstract void b(Set<String> set);
    }

    /* JADX INFO: renamed from: androidx.room.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InvalidationTracker.java */
    static class C0129d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f12599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f12600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c f12601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set<String> f12602d;

        C0129d(c cVar, int[] iArr, String[] strArr) {
            this.f12601c = cVar;
            this.f12599a = iArr;
            this.f12600b = strArr;
            if (iArr.length != 1) {
                this.f12602d = null;
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(strArr[0]);
            this.f12602d = Collections.unmodifiableSet(hashSet);
        }

        void a(Set<Integer> set) {
            int length = this.f12599a.length;
            Set<String> hashSet = null;
            for (int i5 = 0; i5 < length; i5++) {
                if (set.contains(Integer.valueOf(this.f12599a[i5]))) {
                    if (length == 1) {
                        hashSet = this.f12602d;
                    } else {
                        if (hashSet == null) {
                            hashSet = new HashSet<>(length);
                        }
                        hashSet.add(this.f12600b[i5]);
                    }
                }
            }
            if (hashSet != null) {
                this.f12601c.b(hashSet);
            }
        }

        void b(String[] strArr) {
            Set<String> set = null;
            if (this.f12600b.length == 1) {
                for (String str : strArr) {
                    if (str.equalsIgnoreCase(this.f12600b[0])) {
                        set = this.f12602d;
                        break;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str2 : strArr) {
                    for (String str3 : this.f12600b) {
                        if (str3.equalsIgnoreCase(str2)) {
                            hashSet.add(str3);
                            break;
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    set = hashSet;
                }
            }
            if (set != null) {
                this.f12601c.b(set);
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.java */
    static class e extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f12603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WeakReference<c> f12604c;

        e(d dVar, c cVar) {
            super(cVar.f12598a);
            this.f12603b = dVar;
            this.f12604c = new WeakReference<>(cVar);
        }

        @Override // androidx.room.d.c
        public void b(Set<String> set) {
            c cVar = this.f12604c.get();
            if (cVar == null) {
                this.f12603b.i(this);
            } else {
                cVar.b(set);
            }
        }
    }

    public d(f fVar, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f12583d = fVar;
        this.f12587h = new b(strArr.length);
        this.f12582c = map2;
        this.f12588i = new androidx.room.c(fVar);
        int length = strArr.length;
        this.f12581b = new String[length];
        for (int i5 = 0; i5 < length; i5++) {
            String str = strArr[i5];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f12580a.put(lowerCase, Integer.valueOf(i5));
            String str2 = map.get(strArr[i5]);
            if (str2 != null) {
                this.f12581b[i5] = str2.toLowerCase(locale);
            } else {
                this.f12581b[i5] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = value.toLowerCase(locale2);
            if (this.f12580a.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(locale2);
                HashMap<String, Integer> map3 = this.f12580a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    private static void c(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    private String[] j(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f12582c.containsKey(lowerCase)) {
                hashSet.addAll(this.f12582c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private void l(T1.b bVar, int i5) {
        bVar.q("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i5 + ", 0)");
        String str = this.f12581b[i5];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f12579m) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            c(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append("room_table_modification_log");
            sb.append(" SET ");
            sb.append("invalidated");
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append("table_id");
            sb.append(" = ");
            sb.append(i5);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            bVar.q(sb.toString());
        }
    }

    private void m(T1.b bVar, int i5) {
        String str = this.f12581b[i5];
        StringBuilder sb = new StringBuilder();
        for (String str2 : f12579m) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            c(sb, str, str2);
            bVar.q(sb.toString());
        }
    }

    private String[] p(String[] strArr) {
        String[] strArrJ = j(strArr);
        for (String str : strArrJ) {
            if (!this.f12580a.containsKey(str.toLowerCase(Locale.US))) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        return strArrJ;
    }

    @SuppressLint({"RestrictedApi"})
    public void a(c cVar) {
        C0129d c0129dJ;
        String[] strArrJ = j(cVar.f12598a);
        int[] iArr = new int[strArrJ.length];
        int length = strArrJ.length;
        for (int i5 = 0; i5 < length; i5++) {
            Integer num = this.f12580a.get(strArrJ[i5].toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + strArrJ[i5]);
            }
            iArr[i5] = num.intValue();
        }
        C0129d c0129d = new C0129d(cVar, iArr, strArrJ);
        synchronized (this.f12589j) {
            c0129dJ = this.f12589j.j(cVar, c0129d);
        }
        if (c0129dJ == null && this.f12587h.b(iArr)) {
            n();
        }
    }

    public void b(c cVar) {
        a(new e(this, cVar));
    }

    public <T> LiveData<T> d(String[] strArr, boolean z4, Callable<T> callable) {
        return this.f12588i.a(p(strArr), z4, callable);
    }

    boolean e() {
        if (!this.f12583d.q()) {
            return false;
        }
        if (!this.f12585f) {
            this.f12583d.j().x0();
        }
        if (this.f12585f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    void f(T1.b bVar) {
        synchronized (this) {
            try {
                if (this.f12585f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                bVar.q("PRAGMA temp_store = MEMORY;");
                bVar.q("PRAGMA recursive_triggers='ON';");
                bVar.q("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                o(bVar);
                this.f12586g = bVar.n0("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.f12585f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(String... strArr) {
        synchronized (this.f12589j) {
            try {
                for (Map.Entry<c, C0129d> entry : this.f12589j) {
                    if (!entry.getKey().a()) {
                        entry.getValue().b(strArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h() {
        if (this.f12584e.compareAndSet(false, true)) {
            this.f12583d.k().execute(this.f12591l);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void i(c cVar) {
        C0129d c0129dK;
        synchronized (this.f12589j) {
            c0129dK = this.f12589j.k(cVar);
        }
        if (c0129dK == null || !this.f12587h.c(c0129dK.f12599a)) {
            return;
        }
        n();
    }

    void k(Context context, String str) {
        this.f12590k = new MultiInstanceInvalidationClient(context, str, this, this.f12583d.k());
    }

    void n() {
        if (this.f12583d.q()) {
            o(this.f12583d.j().x0());
        }
    }

    void o(T1.b bVar) {
        if (bVar.P0()) {
            return;
        }
        while (true) {
            try {
                Lock lockH = this.f12583d.h();
                lockH.lock();
                try {
                    int[] iArrA = this.f12587h.a();
                    if (iArrA == null) {
                        lockH.unlock();
                        return;
                    }
                    int length = iArrA.length;
                    bVar.beginTransaction();
                    for (int i5 = 0; i5 < length; i5++) {
                        try {
                            int i6 = iArrA[i5];
                            if (i6 == 1) {
                                l(bVar, i5);
                            } else if (i6 == 2) {
                                m(bVar, i5);
                            }
                        } catch (Throwable th) {
                            bVar.K();
                            throw th;
                        }
                    }
                    bVar.C();
                    bVar.K();
                    this.f12587h.d();
                    lockH.unlock();
                } catch (Throwable th2) {
                    lockH.unlock();
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException e5) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e5);
                return;
            }
        }
    }
}
