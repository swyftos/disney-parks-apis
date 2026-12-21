package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.p013lifecycle.LiveData;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f21931m = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String[] f21933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Set<String>> f21934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final f f21935d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile S1.f f21938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f21939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.room.c f21940i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MultiInstanceInvalidationClient f21942k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    AtomicBoolean f21936e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f21937f = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SuppressLint({"RestrictedApi"})
    final p118j.b<c, C0245d> f21941j = new p118j.b<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Runnable f21943l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final HashMap<String, Integer> f21932a = new HashMap<>();

    /* JADX INFO: compiled from: InvalidationTracker.java */
    class a implements Runnable {
        a() {
        }

        private Set<Integer> a() {
            HashSet hashSet = new HashSet();
            Cursor cursorR = d.this.f21935d.r(new S1.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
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
                d.this.f21938g.u();
            }
            return hashSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            Lock lockH = d.this.f21935d.h();
            Set<Integer> setA = null;
            try {
                try {
                    lockH.lock();
                    if (!d.this.e()) {
                        lockH.unlock();
                        return;
                    }
                    if (!d.this.f21936e.compareAndSet(true, false)) {
                        lockH.unlock();
                        return;
                    }
                    if (d.this.f21935d.m()) {
                        lockH.unlock();
                        return;
                    }
                    f fVar = d.this.f21935d;
                    if (fVar.f21963g) {
                        S1.b bVarB0 = fVar.j().B0();
                        bVarB0.beginTransaction();
                        try {
                            setA = a();
                            bVarB0.G();
                            bVarB0.N();
                        } catch (Throwable th) {
                            bVarB0.N();
                            throw th;
                        }
                    } else {
                        setA = a();
                    }
                    lockH.unlock();
                    if (setA == null || setA.isEmpty()) {
                        return;
                    }
                    synchronized (d.this.f21941j) {
                        try {
                            Iterator<Map.Entry<c, C0245d>> it = d.this.f21941j.iterator();
                            while (it.hasNext()) {
                                it.next().getValue().a(setA);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (SQLiteException | IllegalStateException e10) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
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
        final long[] f21945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean[] f21946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int[] f21947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f21948d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f21949e;

        b(int i10) {
            long[] jArr = new long[i10];
            this.f21945a = jArr;
            boolean[] zArr = new boolean[i10];
            this.f21946b = zArr;
            this.f21947c = new int[i10];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        int[] a() {
            synchronized (this) {
                try {
                    if (this.f21948d && !this.f21949e) {
                        int length = this.f21945a.length;
                        int i10 = 0;
                        while (true) {
                            int i11 = 1;
                            if (i10 >= length) {
                                this.f21949e = true;
                                this.f21948d = false;
                                return this.f21947c;
                            }
                            boolean z10 = this.f21945a[i10] > 0;
                            boolean[] zArr = this.f21946b;
                            if (z10 != zArr[i10]) {
                                int[] iArr = this.f21947c;
                                if (!z10) {
                                    i11 = 2;
                                }
                                iArr[i10] = i11;
                            } else {
                                this.f21947c[i10] = 0;
                            }
                            zArr[i10] = z10;
                            i10++;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f21945a;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            z10 = true;
                            this.f21948d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        boolean c(int... iArr) {
            boolean z10;
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : iArr) {
                        long[] jArr = this.f21945a;
                        long j10 = jArr[i10];
                        jArr[i10] = j10 - 1;
                        if (j10 == 1) {
                            z10 = true;
                            this.f21948d = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        void d() {
            synchronized (this) {
                this.f21949e = false;
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.java */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f21950a;

        public c(String[] strArr) {
            this.f21950a = (String[]) Arrays.copyOf(strArr, strArr.length);
        }

        boolean a() {
            return false;
        }

        public abstract void b(Set<String> set);
    }

    /* JADX INFO: renamed from: androidx.room.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InvalidationTracker.java */
    static class C0245d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f21951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f21952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c f21953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set<String> f21954d;

        C0245d(c cVar, int[] iArr, String[] strArr) {
            this.f21953c = cVar;
            this.f21951a = iArr;
            this.f21952b = strArr;
            if (iArr.length != 1) {
                this.f21954d = null;
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(strArr[0]);
            this.f21954d = Collections.unmodifiableSet(hashSet);
        }

        void a(Set<Integer> set) {
            int length = this.f21951a.length;
            Set<String> hashSet = null;
            for (int i10 = 0; i10 < length; i10++) {
                if (set.contains(Integer.valueOf(this.f21951a[i10]))) {
                    if (length == 1) {
                        hashSet = this.f21954d;
                    } else {
                        if (hashSet == null) {
                            hashSet = new HashSet<>(length);
                        }
                        hashSet.add(this.f21952b[i10]);
                    }
                }
            }
            if (hashSet != null) {
                this.f21953c.b(hashSet);
            }
        }

        void b(String[] strArr) {
            Set<String> set = null;
            if (this.f21952b.length == 1) {
                for (String str : strArr) {
                    if (str.equalsIgnoreCase(this.f21952b[0])) {
                        set = this.f21954d;
                        break;
                    }
                }
            } else {
                HashSet hashSet = new HashSet();
                for (String str2 : strArr) {
                    for (String str3 : this.f21952b) {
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
                this.f21953c.b(set);
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.java */
    static class e extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f21955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WeakReference<c> f21956c;

        e(d dVar, c cVar) {
            super(cVar.f21950a);
            this.f21955b = dVar;
            this.f21956c = new WeakReference<>(cVar);
        }

        @Override // androidx.room.d.c
        public void b(Set<String> set) {
            c cVar = this.f21956c.get();
            if (cVar == null) {
                this.f21955b.i(this);
            } else {
                cVar.b(set);
            }
        }
    }

    public d(f fVar, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        this.f21935d = fVar;
        this.f21939h = new b(strArr.length);
        this.f21934c = map2;
        this.f21940i = new androidx.room.c(fVar);
        int length = strArr.length;
        this.f21933b = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f21932a.put(lowerCase, Integer.valueOf(i10));
            String str2 = map.get(strArr[i10]);
            if (str2 != null) {
                this.f21933b[i10] = str2.toLowerCase(locale);
            } else {
                this.f21933b[i10] = lowerCase;
            }
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = value.toLowerCase(locale2);
            if (this.f21932a.containsKey(lowerCase2)) {
                String lowerCase3 = entry.getKey().toLowerCase(locale2);
                HashMap<String, Integer> map3 = this.f21932a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    private static void c(StringBuilder sb2, String str, String str2) {
        sb2.append("`");
        sb2.append("room_table_modification_trigger_");
        sb2.append(str);
        sb2.append("_");
        sb2.append(str2);
        sb2.append("`");
    }

    private String[] j(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.f21934c.containsKey(lowerCase)) {
                hashSet.addAll(this.f21934c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private void l(S1.b bVar, int i10) {
        bVar.r("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f21933b[i10];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f21931m) {
            sb2.setLength(0);
            sb2.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            c(sb2, str, str2);
            sb2.append(" AFTER ");
            sb2.append(str2);
            sb2.append(" ON `");
            sb2.append(str);
            sb2.append("` BEGIN UPDATE ");
            sb2.append("room_table_modification_log");
            sb2.append(" SET ");
            sb2.append("invalidated");
            sb2.append(" = 1");
            sb2.append(" WHERE ");
            sb2.append("table_id");
            sb2.append(" = ");
            sb2.append(i10);
            sb2.append(" AND ");
            sb2.append("invalidated");
            sb2.append(" = 0");
            sb2.append("; END");
            bVar.r(sb2.toString());
        }
    }

    private void m(S1.b bVar, int i10) {
        String str = this.f21933b[i10];
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : f21931m) {
            sb2.setLength(0);
            sb2.append("DROP TRIGGER IF EXISTS ");
            c(sb2, str, str2);
            bVar.r(sb2.toString());
        }
    }

    private String[] p(String[] strArr) {
        String[] strArrJ = j(strArr);
        for (String str : strArrJ) {
            if (!this.f21932a.containsKey(str.toLowerCase(Locale.US))) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        return strArrJ;
    }

    @SuppressLint({"RestrictedApi"})
    public void a(c cVar) {
        C0245d c0245dJ;
        String[] strArrJ = j(cVar.f21950a);
        int[] iArr = new int[strArrJ.length];
        int length = strArrJ.length;
        for (int i10 = 0; i10 < length; i10++) {
            Integer num = this.f21932a.get(strArrJ[i10].toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + strArrJ[i10]);
            }
            iArr[i10] = num.intValue();
        }
        C0245d c0245d = new C0245d(cVar, iArr, strArrJ);
        synchronized (this.f21941j) {
            c0245dJ = this.f21941j.j(cVar, c0245d);
        }
        if (c0245dJ == null && this.f21939h.b(iArr)) {
            n();
        }
    }

    public void b(c cVar) {
        a(new e(this, cVar));
    }

    public <T> LiveData<T> d(String[] strArr, boolean z10, Callable<T> callable) {
        return this.f21940i.a(p(strArr), z10, callable);
    }

    boolean e() {
        if (!this.f21935d.q()) {
            return false;
        }
        if (!this.f21937f) {
            this.f21935d.j().B0();
        }
        if (this.f21937f) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    void f(S1.b bVar) {
        synchronized (this) {
            try {
                if (this.f21937f) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                bVar.r("PRAGMA temp_store = MEMORY;");
                bVar.r("PRAGMA recursive_triggers='ON';");
                bVar.r("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                o(bVar);
                this.f21938g = bVar.q0("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.f21937f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(String... strArr) {
        synchronized (this.f21941j) {
            try {
                for (Map.Entry<c, C0245d> entry : this.f21941j) {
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
        if (this.f21936e.compareAndSet(false, true)) {
            this.f21935d.k().execute(this.f21943l);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void i(c cVar) {
        C0245d c0245dK;
        synchronized (this.f21941j) {
            c0245dK = this.f21941j.k(cVar);
        }
        if (c0245dK == null || !this.f21939h.c(c0245dK.f21951a)) {
            return;
        }
        n();
    }

    void k(Context context, String str) {
        this.f21942k = new MultiInstanceInvalidationClient(context, str, this, this.f21935d.k());
    }

    void n() {
        if (this.f21935d.q()) {
            o(this.f21935d.j().B0());
        }
    }

    void o(S1.b bVar) {
        if (bVar.P0()) {
            return;
        }
        while (true) {
            try {
                Lock lockH = this.f21935d.h();
                lockH.lock();
                try {
                    int[] iArrA = this.f21939h.a();
                    if (iArrA == null) {
                        lockH.unlock();
                        return;
                    }
                    int length = iArrA.length;
                    bVar.beginTransaction();
                    for (int i10 = 0; i10 < length; i10++) {
                        try {
                            int i11 = iArrA[i10];
                            if (i11 == 1) {
                                l(bVar, i10);
                            } else if (i11 == 2) {
                                m(bVar, i10);
                            }
                        } catch (Throwable th) {
                            bVar.N();
                            throw th;
                        }
                    }
                    bVar.G();
                    bVar.N();
                    this.f21939h.d();
                    lockH.unlock();
                } catch (Throwable th2) {
                    lockH.unlock();
                    throw th2;
                }
            } catch (SQLiteException | IllegalStateException e10) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                return;
            }
        }
    }
}
