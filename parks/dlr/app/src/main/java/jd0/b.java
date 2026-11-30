package jd0;

import com.google.zxing.m;
import com.google.zxing.t;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class b {
    private final id0.b a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    public b(id0.b bVar) throws m {
        this(bVar, 10, bVar.l() / 2, bVar.i() / 2);
    }

    private t[] a(t tVar, t tVar2, t tVar3, t tVar4) {
        float fC = tVar.c();
        float fD = tVar.d();
        float fC2 = tVar2.c();
        float fD2 = tVar2.d();
        float fC3 = tVar3.c();
        float fD3 = tVar3.d();
        float fC4 = tVar4.c();
        float fD4 = tVar4.d();
        return fC < ((float) this.c) / 2.0f ? new t[]{new t(fC4 - 1.0f, fD4 + 1.0f), new t(fC2 + 1.0f, fD2 + 1.0f), new t(fC3 - 1.0f, fD3 - 1.0f), new t(fC + 1.0f, fD - 1.0f)} : new t[]{new t(fC4 + 1.0f, fD4 + 1.0f), new t(fC2 + 1.0f, fD2 - 1.0f), new t(fC3 - 1.0f, fD3 + 1.0f), new t(fC - 1.0f, fD - 1.0f)};
    }

    private boolean b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.a.f(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.a.f(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    private t d(float f, float f2, float f3, float f4) {
        int iC = a.c(a.a(f, f2, f3, f4));
        float f5 = iC;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < iC; i++) {
            float f8 = i;
            int iC2 = a.c((f8 * f6) + f);
            int iC3 = a.c((f8 * f7) + f2);
            if (this.a.f(iC2, iC3)) {
                return new t(iC2, iC3);
            }
        }
        return null;
    }

    public t[] c() throws m {
        int i = this.d;
        int i2 = this.e;
        int i3 = this.g;
        int i4 = this.f;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = true;
        while (z6) {
            boolean z7 = false;
            boolean zB = true;
            while (true) {
                if ((!zB && z2) || i2 >= this.c) {
                    break;
                }
                zB = b(i3, i4, i2, false);
                if (zB) {
                    i2++;
                    z2 = true;
                    z7 = true;
                } else if (!z2) {
                    i2++;
                }
            }
            if (i2 < this.c) {
                boolean zB2 = true;
                while (true) {
                    if ((!zB2 && z3) || i4 >= this.b) {
                        break;
                    }
                    zB2 = b(i, i2, i4, true);
                    if (zB2) {
                        i4++;
                        z3 = true;
                        z7 = true;
                    } else if (!z3) {
                        i4++;
                    }
                }
                if (i4 < this.b) {
                    boolean zB3 = true;
                    while (true) {
                        if ((!zB3 && z4) || i < 0) {
                            break;
                        }
                        zB3 = b(i3, i4, i, false);
                        if (zB3) {
                            i--;
                            z4 = true;
                            z7 = true;
                        } else if (!z4) {
                            i--;
                        }
                    }
                    if (i >= 0) {
                        z6 = z7;
                        boolean zB4 = true;
                        while (true) {
                            if ((!zB4 && z5) || i3 < 0) {
                                break;
                            }
                            zB4 = b(i, i2, i3, true);
                            if (zB4) {
                                i3--;
                                z6 = true;
                                z5 = true;
                            } else if (!z5) {
                                i3--;
                            }
                        }
                        if (i3 < 0) {
                        }
                    }
                }
            }
            z = true;
            break;
        }
        if (z) {
            throw m.a();
        }
        int i5 = i2 - i;
        t tVarD = null;
        t tVarD2 = null;
        for (int i6 = 1; tVarD2 == null && i6 < i5; i6++) {
            tVarD2 = d(i, i4 - i6, i + i6, i4);
        }
        if (tVarD2 == null) {
            throw m.a();
        }
        t tVarD3 = null;
        for (int i7 = 1; tVarD3 == null && i7 < i5; i7++) {
            tVarD3 = d(i, i3 + i7, i + i7, i3);
        }
        if (tVarD3 == null) {
            throw m.a();
        }
        t tVarD4 = null;
        for (int i8 = 1; tVarD4 == null && i8 < i5; i8++) {
            tVarD4 = d(i2, i3 + i8, i2 - i8, i3);
        }
        if (tVarD4 == null) {
            throw m.a();
        }
        for (int i9 = 1; tVarD == null && i9 < i5; i9++) {
            tVarD = d(i2, i4 - i9, i2 - i9, i4);
        }
        if (tVarD != null) {
            return a(tVarD, tVarD2, tVarD4, tVarD3);
        }
        throw m.a();
    }

    public b(id0.b bVar, int i, int i2, int i3) throws m {
        this.a = bVar;
        int i4 = bVar.i();
        this.b = i4;
        int iL = bVar.l();
        this.c = iL;
        int i5 = i / 2;
        int i6 = i2 - i5;
        this.d = i6;
        int i7 = i2 + i5;
        this.e = i7;
        int i8 = i3 - i5;
        this.g = i8;
        int i9 = i3 + i5;
        this.f = i9;
        if (i8 < 0 || i6 < 0 || i9 >= i4 || i7 >= iL) {
            throw m.a();
        }
    }
}
