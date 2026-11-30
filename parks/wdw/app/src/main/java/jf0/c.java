package jf0;

import com.google.zxing.h;
import com.google.zxing.m;
import com.google.zxing.qrcode.decoder.j;
import com.google.zxing.t;
import com.google.zxing.u;
import java.util.Map;
import qe0.g;
import qe0.l;
import qe0.o;

/* JADX INFO: loaded from: classes36.dex */
public class c {
    private final qe0.b a;
    private u b;

    public c(qe0.b bVar) {
        this.a = bVar;
    }

    private float b(t tVar, t tVar2) {
        float fJ = j((int) tVar.c(), (int) tVar.d(), (int) tVar2.c(), (int) tVar2.d());
        float fJ2 = j((int) tVar2.c(), (int) tVar2.d(), (int) tVar.c(), (int) tVar.d());
        if (Float.isNaN(fJ)) {
            return fJ2 / 7.0f;
        }
        return Float.isNaN(fJ2) ? fJ / 7.0f : (fJ + fJ2) / 14.0f;
    }

    private static int c(t tVar, t tVar2, t tVar3, float f) throws m {
        int iC = (re0.a.c(t.b(tVar, tVar2) / f) + re0.a.c(t.b(tVar, tVar3) / f)) / 2;
        int i = iC + 7;
        int i2 = i & 3;
        if (i2 == 0) {
            return iC + 8;
        }
        if (i2 == 2) {
            return iC + 6;
        }
        if (i2 != 3) {
            return i;
        }
        throw m.a();
    }

    private static o d(t tVar, t tVar2, t tVar3, t tVar4, int i) {
        float fC;
        float fD;
        float f;
        float f2 = i - 3.5f;
        if (tVar4 != null) {
            fC = tVar4.c();
            fD = tVar4.d();
            f = f2 - 3.0f;
        } else {
            fC = (tVar2.c() - tVar.c()) + tVar3.c();
            fD = (tVar2.d() - tVar.d()) + tVar3.d();
            f = f2;
        }
        return o.b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, tVar.c(), tVar.d(), tVar2.c(), tVar2.d(), fC, fD, tVar3.c(), tVar3.d());
    }

    private static qe0.b h(qe0.b bVar, o oVar, int i) throws m {
        return l.b().d(bVar, i, i, oVar);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088 A[RETURN] */
    private float i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int iAbs2 = Math.abs(i8 - i6);
        int i11 = 2;
        int i12 = (-iAbs) / 2;
        int i13 = i5 < i7 ? 1 : -1;
        int i14 = i6 < i8 ? 1 : -1;
        int i15 = i7 + i13;
        int i16 = i5;
        int i17 = i6;
        int i18 = 0;
        while (i16 != i15) {
            boolean z2 = z;
            if ((i18 == i10 ? i10 : 0) == this.a.f(z ? i17 : i16, z ? i16 : i17)) {
                if (i18 == 2) {
                    return re0.a.b(i16, i17, i5, i6);
                }
                i18++;
            }
            i12 += iAbs2;
            if (i12 > 0) {
                if (i17 == i8) {
                    i9 = 2;
                    if (i18 == i9) {
                        return re0.a.b(i15, i8, i5, i6);
                    }
                    return Float.NaN;
                }
                i17 += i14;
                i12 -= iAbs;
            }
            i16 += i13;
            iAbs = iAbs;
            z = z2;
            i10 = 1;
            i11 = 2;
        }
        i9 = i11;
        if (i18 == i9) {
            return re0.a.b(i15, i8, i5, i6);
        }
        return Float.NaN;
    }

    private float j(int i, int i2, int i3, int i4) {
        float fM;
        float fI;
        float fI2 = i(i, i2, i3, i4);
        int iM = i - (i3 - i);
        int i5 = 0;
        if (iM < 0) {
            fM = i / (i - iM);
            iM = 0;
        } else if (iM >= this.a.m()) {
            fM = ((this.a.m() - 1) - i) / (iM - i);
            iM = this.a.m() - 1;
        } else {
            fM = 1.0f;
        }
        float f = i2;
        int i6 = (int) (f - ((i4 - i2) * fM));
        if (i6 < 0) {
            fI = f / (i2 - i6);
        } else if (i6 >= this.a.i()) {
            fI = ((this.a.i() - 1) - i2) / (i6 - i2);
            i5 = this.a.i() - 1;
        } else {
            i5 = i6;
            fI = 1.0f;
        }
        return (fI2 + i(i, i2, (int) (i + ((iM - i) * fI)), i5)) - 1.0f;
    }

    protected final float a(t tVar, t tVar2, t tVar3) {
        return (b(tVar, tVar2) + b(tVar, tVar3)) / 2.0f;
    }

    public final g e(Map<com.google.zxing.e, ?> map) throws m, h {
        this.b = map == null ? null : (u) map.get(com.google.zxing.e.NEED_RESULT_POINT_CALLBACK);
        return g(new e(this.a, this.b).g(map));
    }

    protected final a f(float f, int i, int i2, float f2) throws m {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.a.m() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw m.a();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(this.a.i() - 1, i2 + i3) - iMax2;
        if (iMin2 >= f3) {
            return new b(this.a, iMax, iMax2, iMin, iMin2, f, this.b).c();
        }
        throw m.a();
    }

    protected final g g(f fVar) throws m, h {
        a aVarF;
        d dVarB = fVar.b();
        d dVarC = fVar.c();
        d dVarA = fVar.a();
        float fA = a(dVarB, dVarC, dVarA);
        if (fA < 1.0f) {
            throw m.a();
        }
        int iC = c(dVarB, dVarC, dVarA, fA);
        j jVarG = j.g(iC);
        int iE = jVarG.e() - 7;
        if (jVarG.d().length <= 0) {
            aVarF = null;
            break;
        }
        float fC = (dVarC.c() - dVarB.c()) + dVarA.c();
        float fD = (dVarC.d() - dVarB.d()) + dVarA.d();
        float f = 1.0f - (3.0f / iE);
        int iC2 = (int) (dVarB.c() + ((fC - dVarB.c()) * f));
        int iD = (int) (dVarB.d() + (f * (fD - dVarB.d())));
        int i = 4;
        while (true) {
            if (i > 16) {
                aVarF = null;
                break;
            }
            try {
                aVarF = f(fA, iC2, iD, i);
                break;
            } catch (m unused) {
                i <<= 1;
            }
        }
        return new g(h(this.a, d(dVarB, dVarC, dVarA, aVarF, iC), iC), aVarF == null ? new t[]{dVarA, dVarB, dVarC} : new t[]{dVarA, dVarB, dVarC, aVarF});
    }
}
