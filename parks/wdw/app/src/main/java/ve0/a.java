package ve0;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.google.zxing.m;
import com.google.zxing.t;
import qe0.b;
import qe0.g;
import qe0.l;

/* JADX INFO: loaded from: classes36.dex */
public final class a {
    private final b a;
    private final re0.b b;

    public a(b bVar) throws m {
        this.a = bVar;
        this.b = new re0.b(bVar);
    }

    private t a(t[] tVarArr) {
        t tVar = tVarArr[0];
        t tVar2 = tVarArr[1];
        t tVar3 = tVarArr[2];
        t tVar4 = tVarArr[3];
        int iJ = j(tVar, tVar4);
        t tVarH = h(tVar, tVar2, (j(tVar2, tVar4) + 1) * 4);
        t tVarH2 = h(tVar3, tVar2, (iJ + 1) * 4);
        int iJ2 = j(tVarH, tVar4);
        int iJ3 = j(tVarH2, tVar4);
        float f = iJ2 + 1;
        t tVar5 = new t(tVar4.c() + ((tVar3.c() - tVar2.c()) / f), tVar4.d() + ((tVar3.d() - tVar2.d()) / f));
        float f2 = iJ3 + 1;
        t tVar6 = new t(tVar4.c() + ((tVar.c() - tVar2.c()) / f2), tVar4.d() + ((tVar.d() - tVar2.d()) / f2));
        if (e(tVar5)) {
            if (!e(tVar6) || j(tVarH, tVar5) + j(tVarH2, tVar5) > j(tVarH, tVar6) + j(tVarH2, tVar6)) {
                return tVar5;
            }
        } else if (!e(tVar6)) {
            return null;
        }
        return tVar6;
    }

    private t[] c(t[] tVarArr) {
        t tVar = tVarArr[0];
        t tVar2 = tVarArr[1];
        t tVar3 = tVarArr[3];
        t tVar4 = tVarArr[2];
        int iJ = j(tVar, tVar2);
        int iJ2 = j(tVar2, tVar3);
        int iJ3 = j(tVar3, tVar4);
        int iJ4 = j(tVar4, tVar);
        t[] tVarArr2 = {tVar4, tVar, tVar2, tVar3};
        if (iJ > iJ2) {
            tVarArr2[0] = tVar;
            tVarArr2[1] = tVar2;
            tVarArr2[2] = tVar3;
            tVarArr2[3] = tVar4;
            iJ = iJ2;
        }
        if (iJ > iJ3) {
            tVarArr2[0] = tVar2;
            tVarArr2[1] = tVar3;
            tVarArr2[2] = tVar4;
            tVarArr2[3] = tVar;
        } else {
            iJ3 = iJ;
        }
        if (iJ3 > iJ4) {
            tVarArr2[0] = tVar3;
            tVarArr2[1] = tVar4;
            tVarArr2[2] = tVar;
            tVarArr2[3] = tVar2;
        }
        return tVarArr2;
    }

    private t[] d(t[] tVarArr) {
        t tVar = tVarArr[0];
        t tVar2 = tVarArr[1];
        t tVar3 = tVarArr[2];
        t tVar4 = tVarArr[3];
        int iJ = (j(tVar, tVar4) + 1) * 4;
        if (j(h(tVar2, tVar3, iJ), tVar) < j(h(tVar3, tVar2, iJ), tVar4)) {
            tVarArr[0] = tVar;
            tVarArr[1] = tVar2;
            tVarArr[2] = tVar3;
            tVarArr[3] = tVar4;
            return tVarArr;
        }
        tVarArr[0] = tVar2;
        tVarArr[1] = tVar3;
        tVarArr[2] = tVar4;
        tVarArr[3] = tVar;
        return tVarArr;
    }

    private boolean e(t tVar) {
        return tVar.c() >= CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA && tVar.c() <= ((float) (this.a.m() - 1)) && tVar.d() > CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA && tVar.d() <= ((float) (this.a.i() - 1));
    }

    private static t f(t tVar, float f, float f2) {
        float fC = tVar.c();
        float fD = tVar.d();
        return new t(fC < f ? fC - 1.0f : fC + 1.0f, fD < f2 ? fD - 1.0f : fD + 1.0f);
    }

    private static b g(b bVar, t tVar, t tVar2, t tVar3, t tVar4, int i, int i2) throws m {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return l.b().c(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, tVar.c(), tVar.d(), tVar4.c(), tVar4.d(), tVar3.c(), tVar3.d(), tVar2.c(), tVar2.d());
    }

    private static t h(t tVar, t tVar2, int i) {
        float f = i + 1;
        return new t(tVar.c() + ((tVar2.c() - tVar.c()) / f), tVar.d() + ((tVar2.d() - tVar.d()) / f));
    }

    private t[] i(t[] tVarArr) {
        t tVar = tVarArr[0];
        t tVar2 = tVarArr[1];
        t tVar3 = tVarArr[2];
        t tVar4 = tVarArr[3];
        int iJ = j(tVar, tVar4) + 1;
        t tVarH = h(tVar, tVar2, (j(tVar3, tVar4) + 1) * 4);
        t tVarH2 = h(tVar3, tVar2, iJ * 4);
        int iJ2 = j(tVarH, tVar4);
        int i = iJ2 + 1;
        int iJ3 = j(tVarH2, tVar4);
        int i2 = iJ3 + 1;
        if ((i & 1) == 1) {
            i = iJ2 + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iJ3 + 2;
        }
        float fC = (((tVar.c() + tVar2.c()) + tVar3.c()) + tVar4.c()) / 4.0f;
        float fD = (((tVar.d() + tVar2.d()) + tVar3.d()) + tVar4.d()) / 4.0f;
        t tVarF = f(tVar, fC, fD);
        t tVarF2 = f(tVar2, fC, fD);
        t tVarF3 = f(tVar3, fC, fD);
        t tVarF4 = f(tVar4, fC, fD);
        int i3 = i2 * 4;
        int i4 = i * 4;
        return new t[]{h(h(tVarF, tVarF2, i3), tVarF4, i4), h(h(tVarF2, tVarF, i3), tVarF3, i4), h(h(tVarF3, tVarF4, i3), tVarF2, i4), h(h(tVarF4, tVarF3, i3), tVarF, i4)};
    }

    private int j(t tVar, t tVar2) {
        int iC = (int) tVar.c();
        int iD = (int) tVar.d();
        int iC2 = (int) tVar2.c();
        int iMin = Math.min(this.a.i() - 1, (int) tVar2.d());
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
        boolean zF = this.a.f(z ? iD : iC, z ? iC : iD);
        while (iC != iC2) {
            boolean zF2 = this.a.f(z ? iD : iC, z ? iC : iD);
            if (zF2 != zF) {
                i++;
                zF = zF2;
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
        t[] tVarArrD = d(c(this.b.c()));
        t tVarA = a(tVarArrD);
        tVarArrD[3] = tVarA;
        if (tVarA == null) {
            throw m.a();
        }
        t[] tVarArrI = i(tVarArrD);
        t tVar = tVarArrI[0];
        t tVar2 = tVarArrI[1];
        t tVar3 = tVarArrI[2];
        t tVar4 = tVarArrI[3];
        int iJ = j(tVar, tVar4);
        int i = iJ + 1;
        int iJ2 = j(tVar3, tVar4);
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
        return new g(g(this.a, tVar, tVar2, tVar3, tVar4, iMax, i2), new t[]{tVar, tVar2, tVar3, tVar4});
    }
}
