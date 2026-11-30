package com.snap.camerakit.internal;

import android.net.Uri;
import java.io.EOFException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ve {
    private final x a;
    private f95 b;
    private fj5 c;

    public ve(x xVar) {
        this.a = xVar;
    }

    public int a(rd rdVar) {
        f95 f95Var = this.b;
        f95Var.getClass();
        fj5 fj5Var = this.c;
        fj5Var.getClass();
        return f95Var.d(fj5Var, rdVar);
    }

    public void b() {
        f95 f95Var = this.b;
        if (f95Var instanceof kr1) {
            ((kr1) f95Var).o = true;
        }
    }

    public void c(long j, long j2) {
        f95 f95Var = this.b;
        f95Var.getClass();
        f95Var.e(j, j2);
    }

    public void d(nq2 nq2Var, Uri uri, Map<String, List<String>> map, long j, long j2, ct5 ct5Var) throws up5 {
        h23 h23Var = new h23(nq2Var, j, j2);
        this.c = h23Var;
        if (this.b != null) {
            return;
        }
        f95[] f95VarArrA = this.a.a(uri, map);
        if (f95VarArrA.length == 1) {
            this.b = f95VarArrA[0];
        } else {
            for (f95 f95Var : f95VarArrA) {
                try {
                    if (f95Var.c(h23Var)) {
                        this.b = f95Var;
                        h23Var.f = 0;
                        break;
                    } else if (this.b == null && h23Var.d != j) {
                        throw new IllegalStateException();
                    }
                } catch (EOFException unused) {
                    if (this.b != null) {
                        continue;
                    } else if (h23Var.d != j) {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    if (this.b == null && h23Var.d != j) {
                        throw new IllegalStateException();
                    }
                    h23Var.f = 0;
                    throw th;
                }
                h23Var.f = 0;
            }
            if (this.b == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                int i = up3.a;
                StringBuilder sb2 = new StringBuilder();
                for (int i2 = 0; i2 < f95VarArrA.length; i2++) {
                    sb2.append(f95VarArrA[i2].getClass().getSimpleName());
                    if (i2 < f95VarArrA.length - 1) {
                        sb2.append(", ");
                    }
                }
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String string = sb.toString();
                uri.getClass();
                throw new up5(string);
            }
        }
        this.b.a(ct5Var);
    }

    public long e() {
        fj5 fj5Var = this.c;
        if (fj5Var != null) {
            return ((h23) fj5Var).d;
        }
        return -1L;
    }

    public void f() {
        if (this.b != null) {
            this.b = null;
        }
        this.c = null;
    }
}
