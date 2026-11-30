package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pm1 {
    public final zw5 a;
    public final String b;

    public pm1(String str) {
        zw5 zw5Var;
        synchronized (zw5.class) {
            try {
                if (zw5.d == null) {
                    List<vc5> listA = v34.a(vc5.class, zw5.e, vc5.class.getClassLoader(), new um5());
                    zw5.d = new zw5();
                    for (vc5 vc5Var : listA) {
                        zw5.c.fine("Service loader found " + vc5Var);
                        zw5.d.b(vc5Var);
                    }
                    zw5.d.a();
                }
                zw5Var = zw5.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a = (zw5) gt0.a(zw5Var, "registry");
        this.b = (String) gt0.a(str, "defaultPolicy");
    }

    public static vc5 a(pm1 pm1Var, String str) throws ic1 {
        vc5 vc5Var;
        zw5 zw5Var = pm1Var.a;
        synchronized (zw5Var) {
            vc5Var = (vc5) zw5Var.b.get(gt0.a(str, "policy"));
        }
        if (vc5Var != null) {
            return vc5Var;
        }
        throw new ic1(t74.a("Trying to load '", str, "' because using default policy, but it's unavailable"));
    }
}
