package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class to5 {
    public static final z20 a(z20 z20Var) {
        if ((z20Var != null ? z20Var.g : null) == null) {
            return z20Var;
        }
        z20Var.getClass();
        w43 w43Var = z20Var.a;
        qj0 qj0Var = z20Var.b;
        int i = z20Var.d;
        String str = z20Var.c;
        qo1 qo1Var = z20Var.e;
        qo5 qo5VarA = z20Var.f.a();
        z20 z20Var2 = z20Var.h;
        z20 z20Var3 = z20Var.i;
        z20 z20Var4 = z20Var.j;
        long j = z20Var.k;
        long j2 = z20Var.l;
        ki5 ki5Var = z20Var.m;
        if (i < 0) {
            throw new IllegalStateException(ue5.a(i, "code < 0: ").toString());
        }
        if (w43Var == null) {
            throw new IllegalStateException("request == null");
        }
        if (qj0Var == null) {
            throw new IllegalStateException("protocol == null");
        }
        if (str != null) {
            return new z20(w43Var, qj0Var, str, i, qo1Var, qo5VarA.a(), null, z20Var2, z20Var3, z20Var4, j, j2, ki5Var);
        }
        throw new IllegalStateException("message == null");
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
