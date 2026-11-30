package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ks {
    public w43 a;
    public qj0 b;
    public String d;
    public qo1 e;
    public long g;
    public long h;
    public ki5 i;
    public int c = -1;
    public qo5 f = new qo5();

    public static void b(z20 z20Var, String str) {
        if (z20Var != null) {
            if (z20Var.g != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (z20Var.h != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (z20Var.i != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (z20Var.j != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final z20 a() {
        int i = this.c;
        if (i < 0) {
            throw new IllegalStateException(("code < 0: " + this.c).toString());
        }
        w43 w43Var = this.a;
        if (w43Var == null) {
            throw new IllegalStateException("request == null");
        }
        qj0 qj0Var = this.b;
        if (qj0Var == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.d;
        if (str != null) {
            return new z20(w43Var, qj0Var, str, i, this.e, this.f.a(), null, null, null, null, this.g, this.h, this.i);
        }
        throw new IllegalStateException("message == null");
    }
}
