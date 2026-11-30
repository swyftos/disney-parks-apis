package com.snap.camerakit.internal;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rc5 implements dv3 {
    public final boolean a;
    public final ArrayList b = new ArrayList(1);
    public int c;
    public fi4 d;

    public rc5(boolean z) {
        this.a = z;
    }

    @Override // com.snap.camerakit.internal.dv3
    public final void c(il4 il4Var) {
        il4Var.getClass();
        if (this.b.contains(il4Var)) {
            return;
        }
        this.b.add(il4Var);
        this.c++;
    }

    public final void d(int i) {
        fi4 fi4Var = this.d;
        int i2 = up3.a;
        for (int i3 = 0; i3 < this.c; i3++) {
            il4 il4Var = (il4) this.b.get(i3);
            boolean z = this.a;
            vs0 vs0Var = (vs0) il4Var;
            synchronized (vs0Var) {
                if5 if5Var = vs0.n;
                if (z) {
                    int i4 = fi4Var.g;
                    vs0Var.h += (long) i;
                }
            }
        }
    }

    public final void e(fi4 fi4Var) {
        this.d = fi4Var;
        for (int i = 0; i < this.c; i++) {
            il4 il4Var = (il4) this.b.get(i);
            boolean z = this.a;
            vs0 vs0Var = (vs0) il4Var;
            synchronized (vs0Var) {
                try {
                    if5 if5Var = vs0.n;
                    if (z) {
                        int i2 = fi4Var.g;
                        if (vs0Var.f == 0) {
                            vs0Var.d.getClass();
                            vs0Var.g = SystemClock.elapsedRealtime();
                        }
                        vs0Var.f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void f() {
        int i;
        nl5 nl5Var;
        float f;
        fi4 fi4Var = this.d;
        int i2 = up3.a;
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.c) {
            il4 il4Var = (il4) this.b.get(i4);
            boolean z = this.a;
            vs0 vs0Var = (vs0) il4Var;
            synchronized (vs0Var) {
                try {
                    if5 if5Var = vs0.n;
                    if (z) {
                        int i5 = fi4Var.g;
                        if (vs0Var.f <= 0) {
                            throw new IllegalStateException();
                        }
                        vs0Var.d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i6 = (int) (jElapsedRealtime - vs0Var.g);
                        vs0Var.j += (long) i6;
                        long j = vs0Var.k;
                        long j2 = vs0Var.h;
                        vs0Var.k = j + j2;
                        if (i6 > 0) {
                            float f2 = (j2 * 8000.0f) / i6;
                            rv5 rv5Var = vs0Var.c;
                            int iSqrt = (int) Math.sqrt(j2);
                            if (rv5Var.d != 1) {
                                Collections.sort(rv5Var.b, rv5.h);
                                rv5Var.d = 1;
                            }
                            int i7 = rv5Var.g;
                            if (i7 > 0) {
                                nl5[] nl5VarArr = rv5Var.c;
                                int i8 = i7 - 1;
                                rv5Var.g = i8;
                                nl5Var = nl5VarArr[i8];
                            } else {
                                nl5Var = new nl5();
                            }
                            int i9 = rv5Var.e;
                            rv5Var.e = i9 + 1;
                            nl5Var.a = i9;
                            nl5Var.b = iSqrt;
                            nl5Var.c = f2;
                            rv5Var.b.add(nl5Var);
                            rv5Var.f += iSqrt;
                            while (true) {
                                int i10 = rv5Var.f;
                                int i11 = rv5Var.a;
                                if (i10 <= i11) {
                                    break;
                                }
                                int i12 = i10 - i11;
                                nl5 nl5Var2 = (nl5) rv5Var.b.get(i3);
                                int i13 = nl5Var2.b;
                                if (i13 <= i12) {
                                    rv5Var.f -= i13;
                                    rv5Var.b.remove(i3);
                                    int i14 = rv5Var.g;
                                    if (i14 < 5) {
                                        nl5[] nl5VarArr2 = rv5Var.c;
                                        rv5Var.g = i14 + 1;
                                        nl5VarArr2[i14] = nl5Var2;
                                    }
                                } else {
                                    nl5Var2.b = i13 - i12;
                                    rv5Var.f -= i12;
                                }
                            }
                            if (vs0Var.j >= 2000 || vs0Var.k >= 524288) {
                                rv5 rv5Var2 = vs0Var.c;
                                if (rv5Var2.d != 0) {
                                    Collections.sort(rv5Var2.b, rv5.i);
                                    rv5Var2.d = i3;
                                }
                                float f3 = 0.5f * rv5Var2.f;
                                int i15 = i3;
                                int i16 = i15;
                                while (true) {
                                    if (i15 >= rv5Var2.b.size()) {
                                        if (!rv5Var2.b.isEmpty()) {
                                            ArrayList arrayList = rv5Var2.b;
                                            f = ((nl5) arrayList.get(arrayList.size() - 1)).c;
                                            break;
                                        } else {
                                            f = Float.NaN;
                                            break;
                                        }
                                    }
                                    nl5 nl5Var3 = (nl5) rv5Var2.b.get(i15);
                                    i16 += nl5Var3.b;
                                    if (i16 >= f3) {
                                        f = nl5Var3.c;
                                        break;
                                    }
                                    i15++;
                                }
                                vs0Var.l = (long) f;
                            }
                            long j3 = vs0Var.h;
                            long j4 = vs0Var.l;
                            if (i6 == 0 && j3 == 0) {
                                i = i4;
                                if (j4 == vs0Var.m) {
                                }
                                vs0Var.g = jElapsedRealtime;
                                vs0Var.h = 0;
                            } else {
                                i = i4;
                            }
                            vs0Var.m = j4;
                            vs0Var.b.a(i6, j3, j4);
                            vs0Var.g = jElapsedRealtime;
                            vs0Var.h = 0;
                        } else {
                            i = i4;
                        }
                        vs0Var.f--;
                    } else {
                        i = i4;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i4 = i + 1;
            i3 = 0;
        }
        this.d = null;
    }

    public final void g() {
        for (int i = 0; i < this.c; i++) {
            ((il4) this.b.get(i)).getClass();
        }
    }
}
