package org.chromium.base;

import android.os.Process;
import android.os.SystemClock;
import internal.org.jni_zero.CalledByNative;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class EarlyTraceEvent {
    static volatile int a;
    private static boolean b;
    static List<d> d;
    static List<c> e;
    static final Object c = new Object();
    static final List<b> f = new ArrayList();
    static final List<a> g = new ArrayList();

    static final class a {
        final long a;
        final long b;
        final int c;
    }

    static final class b {
        final long a;
        final long b;
    }

    static final class c {
        final boolean a;
        final String b;
        final long c;
        final long d = System.nanoTime();

        c(String str, long j, boolean z) {
            this.b = str;
            this.c = j;
            this.a = z;
        }
    }

    static final class d {
        final boolean a;
        final boolean b;
        final String c;
        final int d = Process.myTid();
        final long e = System.nanoTime();
        final long f = SystemClock.currentThreadTimeMillis();

        d(String str, boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
            this.c = str;
        }
    }

    interface e {
        void a(String str, long j, int i, long j2);

        void b(String str, long j, int i, long j2);

        void c(String str, long j, long j2);

        void d(String str, long j, int i, long j2);

        void e(String str, long j, int i, long j2);

        void f(long j, long j2);
    }

    public static void a(String str, boolean z) {
        if (f()) {
            d dVar = new d(str, true, z);
            synchronized (c) {
                try {
                    if (f()) {
                        d.add(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static void b() {
        synchronized (c) {
            try {
                if (f()) {
                    if (!d.isEmpty()) {
                        e(d);
                        d.clear();
                    }
                    if (!e.isEmpty()) {
                        d(e);
                        e.clear();
                    }
                    a = 2;
                    d = null;
                    e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c() {
        synchronized (c) {
            try {
                List<b> list = f;
                if (!list.isEmpty()) {
                    for (b bVar : list) {
                        z.n().e(bVar.a, bVar.b);
                    }
                    f.clear();
                }
                List<a> list2 = g;
                if (!list2.isEmpty()) {
                    for (a aVar : list2) {
                        z.n().m(aVar.a, aVar.b, aVar.c);
                    }
                    g.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void d(List<c> list) {
        for (c cVar : list) {
            if (cVar.a) {
                i.g().c(cVar.b, cVar.c, cVar.d);
            } else {
                i.g().f(cVar.c, cVar.d);
            }
        }
    }

    private static void e(List<d> list) {
        for (d dVar : list) {
            if (dVar.a) {
                if (dVar.b) {
                    i.g().d(dVar.c, dVar.e, dVar.d, dVar.f);
                } else {
                    i.g().a(dVar.c, dVar.e, dVar.d, dVar.f);
                }
            } else if (dVar.b) {
                i.g().b(dVar.c, dVar.e, dVar.d, dVar.f);
            } else {
                i.g().e(dVar.c, dVar.e, dVar.d, dVar.f);
            }
        }
    }

    static boolean f() {
        return a == 1;
    }

    public static void g(String str, boolean z) {
        if (f()) {
            d dVar = new d(str, false, z);
            synchronized (c) {
                try {
                    if (f()) {
                        d.add(dVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @CalledByNative
    public static boolean getBackgroundStartupTracingFlag() {
        return b;
    }

    public static void h(String str, long j) {
        if (f()) {
            c cVar = new c(str, j, false);
            synchronized (c) {
                try {
                    if (f()) {
                        e.add(cVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @CalledByNative
    static void setBackgroundStartupTracingFlag(boolean z) {
        t tVarF = t.f();
        try {
            g.c().edit().putBoolean("bg_startup_tracing", z).apply();
            if (tVarF != null) {
                tVarF.close();
            }
        } catch (Throwable th) {
            if (tVarF != null) {
                try {
                    tVarF.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
