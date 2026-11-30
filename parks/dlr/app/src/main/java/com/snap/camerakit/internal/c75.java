package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class c75 {
    public static volatile rp3 a;
    public static volatile rp3 b;
    public static volatile rp3 c;
    public static volatile rp3 d;

    public static rp3 a() {
        rp3 rp3VarA;
        rp3 rp3Var = d;
        if (rp3Var != null) {
            return rp3Var;
        }
        synchronized (c75.class) {
            try {
                rp3VarA = d;
                if (rp3VarA == null) {
                    xu2 xu2VarA = rp3.a();
                    xu2VarA.c = xe3.UNARY;
                    xu2VarA.d = rp3.b("com.snap.camerakit.v3.Metrics", "GetInitializationConfig");
                    xu2VarA.f = true;
                    xu2VarA.e = true;
                    xu2VarA.g = true;
                    hn5 hn5VarT = hn5.t();
                    lj ljVar = n4.a;
                    xu2VarA.a = new x76(hn5VarT);
                    xu2VarA.b = new x76(x3.v());
                    rp3VarA = xu2VarA.a();
                    d = rp3VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rp3VarA;
    }

    public static rp3 b() {
        rp3 rp3VarA;
        rp3 rp3Var = b;
        if (rp3Var != null) {
            return rp3Var;
        }
        synchronized (c75.class) {
            try {
                rp3VarA = b;
                if (rp3VarA == null) {
                    xu2 xu2VarA = rp3.a();
                    xu2VarA.c = xe3.UNARY;
                    xu2VarA.d = rp3.b("com.snap.camerakit.v3.Metrics", "SetBusinessEvents");
                    xu2VarA.g = true;
                    fa faVarU = fa.u();
                    lj ljVar = n4.a;
                    xu2VarA.a = new x76(faVarU);
                    xu2VarA.b = new x76(n50.t());
                    rp3VarA = xu2VarA.a();
                    b = rp3VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rp3VarA;
    }

    public static rp3 c() {
        rp3 rp3VarA;
        rp3 rp3Var = c;
        if (rp3Var != null) {
            return rp3Var;
        }
        synchronized (c75.class) {
            try {
                rp3VarA = c;
                if (rp3VarA == null) {
                    xu2 xu2VarA = rp3.a();
                    xu2VarA.c = xe3.UNARY;
                    xu2VarA.d = rp3.b("com.snap.camerakit.v3.Metrics", "SetExtensionBusinessEvents");
                    xu2VarA.g = true;
                    t91 t91VarU = t91.u();
                    lj ljVar = n4.a;
                    xu2VarA.a = new x76(t91VarU);
                    xu2VarA.b = new x76(h42.t());
                    rp3VarA = xu2VarA.a();
                    c = rp3VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rp3VarA;
    }

    public static rp3 d() {
        rp3 rp3VarA;
        rp3 rp3Var = a;
        if (rp3Var != null) {
            return rp3Var;
        }
        synchronized (c75.class) {
            try {
                rp3VarA = a;
                if (rp3VarA == null) {
                    xu2 xu2VarA = rp3.a();
                    xu2VarA.c = xe3.UNARY;
                    xu2VarA.d = rp3.b("com.snap.camerakit.v3.Metrics", "SetOperationalMetrics");
                    xu2VarA.g = true;
                    fj3 fj3VarU = fj3.u();
                    lj ljVar = n4.a;
                    xu2VarA.a = new x76(fj3VarU);
                    xu2VarA.b = new x76(eg4.t());
                    rp3VarA = xu2VarA.a();
                    a = rp3VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rp3VarA;
    }
}
