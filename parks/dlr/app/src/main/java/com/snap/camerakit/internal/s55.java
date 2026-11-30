package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class s55 {
    public static volatile rp3 a;

    public static rp3 a() {
        rp3 rp3VarA;
        rp3 rp3Var = a;
        if (rp3Var != null) {
            return rp3Var;
        }
        synchronized (s55.class) {
            try {
                rp3VarA = a;
                if (rp3VarA == null) {
                    xu2 xu2VarA = rp3.a();
                    xu2VarA.c = xe3.UNARY;
                    xu2VarA.d = rp3.b("com.snap.camerakit.v3.RemoteApiSpecs", "GetRemoteApiSpecs");
                    xu2VarA.f = true;
                    xu2VarA.e = true;
                    xu2VarA.g = true;
                    aj0 aj0VarT = aj0.t();
                    lj ljVar = n4.a;
                    xu2VarA.a = new x76(aj0VarT);
                    xu2VarA.b = new x76(hd1.t());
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
