package he0;

import ce0.b;
import ce0.g;
import ce0.l;
import vd0.m;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a {
    private final b a;
    private final de0.b b;

    public a(b bVar) throws m {
        this.a = bVar;
        this.b = new de0.b(bVar);
    }

    private s a(s[] sVarArr) {
        s sVar = sVarArr[0];
        s sVar2 = sVarArr[1];
        s sVar3 = sVarArr[2];
        s sVar4 = sVarArr[3];
        int iJ = j(sVar, sVar4);
        s sVarH = h(sVar, sVar2, (j(sVar2, sVar4) + 1) * 4);
        s sVarH2 = h(sVar3, sVar2, (iJ + 1) * 4);
        int iJ2 = j(sVarH, sVar4);
        int iJ3 = j(sVarH2, sVar4);
        float f = iJ2 + 1;
        s sVar5 = new s(sVar4.c() + ((sVar3.c() - sVar2.c()) / f), sVar4.d() + ((sVar3.d() - sVar2.d()) / f));
        float f2 = iJ3 + 1;
        s sVar6 = new s(sVar4.c() + ((sVar.c() - sVar2.c()) / f2), sVar4.d() + ((sVar.d() - sVar2.d()) / f2));
        if (e(sVar5)) {
            if (!e(sVar6) || j(sVarH, sVar5) + j(sVarH2, sVar5) > j(sVarH, sVar6) + j(sVarH2, sVar6)) {
                return sVar5;
            }
        } else if (!e(sVar6)) {
            return null;
        }
        return sVar6;
    }

    private s[] c(s[] sVarArr) {
        s sVar = sVarArr[0];
        s sVar2 = sVarArr[1];
        s sVar3 = sVarArr[3];
        s sVar4 = sVarArr[2];
        int iJ = j(sVar, sVar2);
        int iJ2 = j(sVar2, sVar3);
        int iJ3 = j(sVar3, sVar4);
        int iJ4 = j(sVar4, sVar);
        s[] sVarArr2 = {sVar4, sVar, sVar2, sVar3};
        if (iJ > iJ2) {
            sVarArr2[0] = sVar;
            sVarArr2[1] = sVar2;
            sVarArr2[2] = sVar3;
            sVarArr2[3] = sVar4;
            iJ = iJ2;
        }
        if (iJ > iJ3) {
            sVarArr2[0] = sVar2;
            sVarArr2[1] = sVar3;
            sVarArr2[2] = sVar4;
            sVarArr2[3] = sVar;
        } else {
            iJ3 = iJ;
        }
        if (iJ3 > iJ4) {
            sVarArr2[0] = sVar3;
            sVarArr2[1] = sVar4;
            sVarArr2[2] = sVar;
            sVarArr2[3] = sVar2;
        }
        return sVarArr2;
    }

    private s[] d(s[] sVarArr) {
        s sVar = sVarArr[0];
        s sVar2 = sVarArr[1];
        s sVar3 = sVarArr[2];
        s sVar4 = sVarArr[3];
        int iJ = (j(sVar, sVar4) + 1) * 4;
        if (j(h(sVar2, sVar3, iJ), sVar) < j(h(sVar3, sVar2, iJ), sVar4)) {
            sVarArr[0] = sVar;
            sVarArr[1] = sVar2;
            sVarArr[2] = sVar3;
            sVarArr[3] = sVar4;
            return sVarArr;
        }
        sVarArr[0] = sVar2;
        sVarArr[1] = sVar3;
        sVarArr[2] = sVar4;
        sVarArr[3] = sVar;
        return sVarArr;
    }

    private boolean e(s sVar) {
        return sVar.c() >= 0.0f && sVar.c() <= ((float) (this.a.n() - 1)) && sVar.d() > 0.0f && sVar.d() <= ((float) (this.a.k() - 1));
    }

    private static s f(s sVar, float f, float f2) {
        float fC = sVar.c();
        float fD = sVar.d();
        return new s(fC < f ? fC - 1.0f : fC + 1.0f, fD < f2 ? fD - 1.0f : fD + 1.0f);
    }

    private static b g(b bVar, s sVar, s sVar2, s sVar3, s sVar4, int i, int i2) throws m {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return l.b().c(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, sVar.c(), sVar.d(), sVar4.c(), sVar4.d(), sVar3.c(), sVar3.d(), sVar2.c(), sVar2.d());
    }

    private static s h(s sVar, s sVar2, int i) {
        float f = i + 1;
        return new s(sVar.c() + ((sVar2.c() - sVar.c()) / f), sVar.d() + ((sVar2.d() - sVar.d()) / f));
    }

    private s[] i(s[] sVarArr) {
        s sVar = sVarArr[0];
        s sVar2 = sVarArr[1];
        s sVar3 = sVarArr[2];
        s sVar4 = sVarArr[3];
        int iJ = j(sVar, sVar4) + 1;
        s sVarH = h(sVar, sVar2, (j(sVar3, sVar4) + 1) * 4);
        s sVarH2 = h(sVar3, sVar2, iJ * 4);
        int iJ2 = j(sVarH, sVar4);
        int i = iJ2 + 1;
        int iJ3 = j(sVarH2, sVar4);
        int i2 = iJ3 + 1;
        if ((i & 1) == 1) {
            i = iJ2 + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iJ3 + 2;
        }
        float fC = (((sVar.c() + sVar2.c()) + sVar3.c()) + sVar4.c()) / 4.0f;
        float fD = (((sVar.d() + sVar2.d()) + sVar3.d()) + sVar4.d()) / 4.0f;
        s sVarF = f(sVar, fC, fD);
        s sVarF2 = f(sVar2, fC, fD);
        s sVarF3 = f(sVar3, fC, fD);
        s sVarF4 = f(sVar4, fC, fD);
        int i3 = i2 * 4;
        int i4 = i * 4;
        return new s[]{h(h(sVarF, sVarF2, i3), sVarF4, i4), h(h(sVarF2, sVarF, i3), sVarF3, i4), h(h(sVarF3, sVarF4, i3), sVarF2, i4), h(h(sVarF4, sVarF3, i3), sVarF, i4)};
    }

    private int j(s sVar, s sVar2) {
        int iC = (int) sVar.c();
        int iD = (int) sVar.d();
        int iC2 = (int) sVar2.c();
        int iMin = Math.min(this.a.k() - 1, (int) sVar2.d());
        int i = 0;
        boolean z = Math.abs(iMin - iD) > Math.abs(iC2 - iC);
        if (z) {
            iD = iC;
            iC = iD;
            iMin = iC2;
            iC2 = iMin;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iMin - iD);
        int i2 = (-iAbs) / 2;
        int i3 = iD < iMin ? 1 : -1;
        int i4 = iC >= iC2 ? -1 : 1;
        boolean zG = this.a.g(z ? iD : iC, z ? iC : iD);
        while (iC != iC2) {
            boolean zG2 = this.a.g(z ? iD : iC, z ? iC : iD);
            if (zG2 != zG) {
                i++;
                zG = zG2;
            }
            i2 += iAbs2;
            if (i2 > 0) {
                if (iD == iMin) {
                    return i;
                }
                iD += i3;
                i2 -= iAbs;
            }
            iC += i4;
        }
        return i;
    }

    public g b() throws m {
        int iMax;
        s[] sVarArrD = d(c(this.b.c()));
        s sVarA = a(sVarArrD);
        sVarArrD[3] = sVarA;
        if (sVarA == null) {
            throw m.a();
        }
        s[] sVarArrI = i(sVarArrD);
        s sVar = sVarArrI[0];
        s sVar2 = sVarArrI[1];
        s sVar3 = sVarArrI[2];
        s sVar4 = sVarArrI[3];
        int iJ = j(sVar, sVar4);
        int i = iJ + 1;
        int iJ2 = j(sVar3, sVar4);
        int i2 = iJ2 + 1;
        if ((i & 1) == 1) {
            i = iJ + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iJ2 + 2;
        }
        if (i * 4 >= i2 * 6 || i2 * 4 >= i * 6) {
            iMax = i;
        } else {
            iMax = Math.max(i, i2);
            i2 = iMax;
        }
        return new g(g(this.a, sVar, sVar2, sVar3, sVar4, iMax, i2), new s[]{sVar, sVar2, sVar3, sVar4});
    }
}
