package ve0;

import ce0.g;
import ce0.l;
import ce0.o;
import com.google.zxing.qrcode.decoder.j;
import java.util.Map;
import vd0.h;
import vd0.m;
import vd0.s;
import vd0.t;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class c {
    private final ce0.b a;
    private t b;

    public c(ce0.b bVar) {
        this.a = bVar;
    }

    private float b(s sVar, s sVar2) {
        float fJ = j((int) sVar.c(), (int) sVar.d(), (int) sVar2.c(), (int) sVar2.d());
        float fJ2 = j((int) sVar2.c(), (int) sVar2.d(), (int) sVar.c(), (int) sVar.d());
        if (Float.isNaN(fJ)) {
            return fJ2 / 7.0f;
        }
        return Float.isNaN(fJ2) ? fJ / 7.0f : (fJ + fJ2) / 14.0f;
    }

    private static int c(s sVar, s sVar2, s sVar3, float f) throws m {
        int iC = (de0.a.c(s.b(sVar, sVar2) / f) + de0.a.c(s.b(sVar, sVar3) / f)) / 2;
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

    private static o d(s sVar, s sVar2, s sVar3, s sVar4, int i) {
        float fC;
        float fD;
        float f;
        float f2 = i - 3.5f;
        if (sVar4 != null) {
            fC = sVar4.c();
            fD = sVar4.d();
            f = f2 - 3.0f;
        } else {
            fC = (sVar2.c() - sVar.c()) + sVar3.c();
            fD = (sVar2.d() - sVar.d()) + sVar3.d();
            f = f2;
        }
        return o.b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, sVar.c(), sVar.d(), sVar2.c(), sVar2.d(), fC, fD, sVar3.c(), sVar3.d());
    }

    private static ce0.b h(ce0.b bVar, o oVar, int i) throws m {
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
            if ((i18 == i10 ? i10 : 0) == this.a.g(z ? i17 : i16, z ? i16 : i17)) {
                if (i18 == 2) {
                    return de0.a.b(i16, i17, i5, i6);
                }
                i18++;
            }
            i12 += iAbs2;
            if (i12 > 0) {
                if (i17 == i8) {
                    i9 = 2;
                    if (i18 == i9) {
                        return de0.a.b(i15, i8, i5, i6);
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
            return de0.a.b(i15, i8, i5, i6);
        }
        return Float.NaN;
    }

    private float j(int i, int i2, int i3, int i4) {
        float fN;
        float fK;
        float fI = i(i, i2, i3, i4);
        int iN = i - (i3 - i);
        int iK = 0;
        if (iN < 0) {
            fN = i / (i - iN);
            iN = 0;
        } else if (iN >= this.a.n()) {
            fN = ((this.a.n() - 1) - i) / (iN - i);
            iN = this.a.n() - 1;
        } else {
            fN = 1.0f;
        }
        float f = i2;
        int i5 = (int) (f - ((i4 - i2) * fN));
        if (i5 < 0) {
            fK = f / (i2 - i5);
        } else if (i5 >= this.a.k()) {
            fK = ((this.a.k() - 1) - i2) / (i5 - i2);
            iK = this.a.k() - 1;
        } else {
            iK = i5;
            fK = 1.0f;
        }
        return (fI + i(i, i2, (int) (i + ((iN - i) * fK)), iK)) - 1.0f;
    }

    protected final float a(s sVar, s sVar2, s sVar3) {
        return (b(sVar, sVar2) + b(sVar, sVar3)) / 2.0f;
    }

    public final g e(Map<vd0.e, ?> map) throws h, m {
        this.b = map == null ? null : (t) map.get(vd0.e.NEED_RESULT_POINT_CALLBACK);
        return g(new e(this.a, this.b).g(map));
    }

    protected final a f(float f, int i, int i2, float f2) throws m {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.a.n() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw m.a();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(this.a.k() - 1, i2 + i3) - iMax2;
        if (iMin2 >= f3) {
            return new b(this.a, iMax, iMax2, iMin, iMin2, f, this.b).c();
        }
        throw m.a();
    }

    protected final g g(f fVar) throws h, m {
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
        return new g(h(this.a, d(dVarB, dVarC, dVarA, aVarF, iC), iC), aVarF == null ? new s[]{dVarA, dVarB, dVarC} : new s[]{dVarA, dVarB, dVarC, aVarF});
    }
}
