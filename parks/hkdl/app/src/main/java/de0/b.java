package de0;

import vd0.m;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b {
    private final ce0.b a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    public b(ce0.b bVar) throws m {
        this(bVar, 10, bVar.n() / 2, bVar.k() / 2);
    }

    private s[] a(s sVar, s sVar2, s sVar3, s sVar4) {
        float fC = sVar.c();
        float fD = sVar.d();
        float fC2 = sVar2.c();
        float fD2 = sVar2.d();
        float fC3 = sVar3.c();
        float fD3 = sVar3.d();
        float fC4 = sVar4.c();
        float fD4 = sVar4.d();
        return fC < ((float) this.c) / 2.0f ? new s[]{new s(fC4 - 1.0f, fD4 + 1.0f), new s(fC2 + 1.0f, fD2 + 1.0f), new s(fC3 - 1.0f, fD3 - 1.0f), new s(fC + 1.0f, fD - 1.0f)} : new s[]{new s(fC4 + 1.0f, fD4 + 1.0f), new s(fC2 + 1.0f, fD2 - 1.0f), new s(fC3 - 1.0f, fD3 + 1.0f), new s(fC - 1.0f, fD - 1.0f)};
    }

    private boolean b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.a.g(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.a.g(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    private s d(float f, float f2, float f3, float f4) {
        int iC = a.c(a.a(f, f2, f3, f4));
        float f5 = iC;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < iC; i++) {
            float f8 = i;
            int iC2 = a.c((f8 * f6) + f);
            int iC3 = a.c((f8 * f7) + f2);
            if (this.a.g(iC2, iC3)) {
                return new s(iC2, iC3);
            }
        }
        return null;
    }

    public s[] c() throws m {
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
        s sVarD = null;
        s sVarD2 = null;
        for (int i6 = 1; sVarD2 == null && i6 < i5; i6++) {
            sVarD2 = d(i, i4 - i6, i + i6, i4);
        }
        if (sVarD2 == null) {
            throw m.a();
        }
        s sVarD3 = null;
        for (int i7 = 1; sVarD3 == null && i7 < i5; i7++) {
            sVarD3 = d(i, i3 + i7, i + i7, i3);
        }
        if (sVarD3 == null) {
            throw m.a();
        }
        s sVarD4 = null;
        for (int i8 = 1; sVarD4 == null && i8 < i5; i8++) {
            sVarD4 = d(i2, i3 + i8, i2 - i8, i3);
        }
        if (sVarD4 == null) {
            throw m.a();
        }
        for (int i9 = 1; sVarD == null && i9 < i5; i9++) {
            sVarD = d(i2, i4 - i9, i2 - i9, i4);
        }
        if (sVarD != null) {
            return a(sVarD, sVarD2, sVarD4, sVarD3);
        }
        throw m.a();
    }

    public b(ce0.b bVar, int i, int i2, int i3) throws m {
        this.a = bVar;
        int iK = bVar.k();
        this.b = iK;
        int iN = bVar.n();
        this.c = iN;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.d = i5;
        int i6 = i2 + i4;
        this.e = i6;
        int i7 = i3 - i4;
        this.g = i7;
        int i8 = i3 + i4;
        this.f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= iK || i6 >= iN) {
            throw m.a();
        }
    }
}
