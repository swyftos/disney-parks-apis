package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yd2 {
    public final boolean a;
    public String[] b;
    public String[] c;
    public boolean d;

    public yd2(boolean z) {
        this.a = z;
    }

    public final yd2 a(yj0... yj0VarArr) {
        if (!this.a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (yj0VarArr.length == 0) {
            throw new IllegalArgumentException("At least one TlsVersion is required");
        }
        String[] strArr = new String[yj0VarArr.length];
        for (int i = 0; i < yj0VarArr.length; i++) {
            strArr[i] = yj0VarArr[i].javaName;
        }
        this.c = strArr;
        return this;
    }

    public final yd2 b(q14... q14VarArr) {
        if (!this.a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        String[] strArr = new String[q14VarArr.length];
        for (int i = 0; i < q14VarArr.length; i++) {
            strArr[i] = q14VarArr[i].javaName;
        }
        this.b = strArr;
        return this;
    }

    public yd2(ny2 ny2Var) {
        this.a = ny2Var.a;
        this.b = ny2Var.b;
        this.c = ny2Var.c;
        this.d = ny2Var.d;
    }
}
