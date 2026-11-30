package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class xk3 {
    public static volatile rp3 a;
    public static volatile rp3 b;

    public static rp3 a() {
        rp3 rp3VarA;
        rp3 rp3Var = b;
        if (rp3Var != null) {
            return rp3Var;
        }
        synchronized (xk3.class) {
            try {
                rp3VarA = b;
                if (rp3VarA == null) {
                    xu2 xu2VarA = rp3.a();
                    xu2VarA.c = xe3.UNARY;
                    xu2VarA.d = rp3.b("com.snap.camerakit.v3.Lenses", "GetGroupLens");
                    xu2VarA.f = true;
                    xu2VarA.e = true;
                    xu2VarA.g = true;
                    j72 j72VarV = j72.v();
                    lj ljVar = n4.a;
                    xu2VarA.a = new x76(j72VarV);
                    xu2VarA.b = new x76(o13.t());
                    rp3VarA = xu2VarA.a();
                    b = rp3VarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rp3VarA;
    }

    public static rp3 b() {
        rp3 rp3VarA;
        rp3 rp3Var = a;
        if (rp3Var != null) {
            return rp3Var;
        }
        synchronized (xk3.class) {
            try {
                rp3VarA = a;
                if (rp3VarA == null) {
                    xu2 xu2VarA = rp3.a();
                    xu2VarA.c = xe3.UNARY;
                    xu2VarA.d = rp3.b("com.snap.camerakit.v3.Lenses", "GetGroup");
                    xu2VarA.f = true;
                    xu2VarA.e = true;
                    xu2VarA.g = true;
                    ow3 ow3VarV = ow3.v();
                    lj ljVar = n4.a;
                    xu2VarA.a = new x76(ow3VarV);
                    xu2VarA.b = new x76(it4.t());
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
