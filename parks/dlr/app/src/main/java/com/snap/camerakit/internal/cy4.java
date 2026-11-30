package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class cy4 {
    public static volatile rp3 a;
    public static volatile rp3 b;
    public static volatile rp3 c;
    public static volatile rp3 d;
    public static volatile rp3 e;
    public static volatile rp3 f;
    public static volatile rp3 g;
    public static volatile rp3 h;
    public static volatile rp3 i;
    public static volatile rp3 j;
    public static volatile rp3 k;
    public static volatile rp3 l;
    public static volatile rp3 m;
    public static volatile rp3 n;

    static {
        k();
        if (b == null) {
            synchronized (cy4.class) {
                try {
                    if (b == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "getAbConfigValues");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(2));
                        xu2VarA.b = new es1(new do4(3));
                        b = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f();
        e();
        d();
        c();
        b();
        i();
        l();
        h();
        a();
        j();
        m();
        g();
    }

    public static void a() {
        if (k == null) {
            synchronized (cy4.class) {
                try {
                    if (k == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "addRuidsForDebugging");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(20));
                        xu2VarA.b = new es1(new do4(21));
                        k = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void b() {
        if (g == null) {
            synchronized (cy4.class) {
                try {
                    if (g == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "generateConfigSet");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(12));
                        xu2VarA.b = new es1(new do4(13));
                        g = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void c() {
        if (f == null) {
            synchronized (cy4.class) {
                try {
                    if (f == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "getBitmapByToken");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(10));
                        xu2VarA.b = new es1(new do4(11));
                        f = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void d() {
        if (e == null) {
            synchronized (cy4.class) {
                try {
                    if (e == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "getCachedConfigResultSequenceIds");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(8));
                        xu2VarA.b = new es1(new do4(9));
                        e = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void e() {
        if (d == null) {
            synchronized (cy4.class) {
                try {
                    if (d == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "getConfigResultsBySequenceIds");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(6));
                        xu2VarA.b = new es1(new do4(7));
                        d = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void f() {
        if (c == null) {
            synchronized (cy4.class) {
                try {
                    if (c == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "getConfigValuesByToken");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(4));
                        xu2VarA.b = new es1(new do4(5));
                        c = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void g() {
        if (n == null) {
            synchronized (cy4.class) {
                try {
                    if (n == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "getPinnedTargetingProperties");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(26));
                        xu2VarA.b = new es1(new do4(27));
                        n = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void h() {
        if (j == null) {
            synchronized (cy4.class) {
                try {
                    if (j == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "getUnevaluatedConfigResultsWithAbTargeting");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(18));
                        xu2VarA.b = new es1(new do4(19));
                        j = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void i() {
        if (h == null) {
            synchronized (cy4.class) {
                try {
                    if (h == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "pinConfigSet");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(14));
                        xu2VarA.b = new es1(new do4(15));
                        h = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void j() {
        if (l == null) {
            synchronized (cy4.class) {
                try {
                    if (l == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "pinTargetingProperties");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(22));
                        xu2VarA.b = new es1(new do4(23));
                        l = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static rp3 k() {
        rp3 rp3VarA;
        rp3 rp3Var = a;
        if (rp3Var != null) {
            return rp3Var;
        }
        synchronized (cy4.class) {
            try {
                rp3VarA = a;
                if (rp3VarA == null) {
                    xu2 xu2VarA = rp3.a();
                    xu2VarA.c = xe3.UNARY;
                    xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "targetingQuery");
                    xu2VarA.g = true;
                    xu2VarA.a = new es1(new do4(0));
                    xu2VarA.b = new es1(new do4(1));
                    rp3VarA = xu2VarA.a();
                    a = rp3VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rp3VarA;
    }

    public static void l() {
        if (i == null) {
            synchronized (cy4.class) {
                try {
                    if (i == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "unpinConfigSet");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(16));
                        xu2VarA.b = new es1(new do4(17));
                        i = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void m() {
        if (m == null) {
            synchronized (cy4.class) {
                try {
                    if (m == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.cdp.cof.CircumstancesService", "unpinTargetingProperties");
                        xu2VarA.g = true;
                        xu2VarA.a = new es1(new do4(24));
                        xu2VarA.b = new es1(new do4(25));
                        m = xu2VarA.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
