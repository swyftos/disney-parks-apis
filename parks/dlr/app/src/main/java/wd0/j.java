package wd0;

import com.google.zxing.m;
import com.google.zxing.t;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class j {
    private static final xd0.a a = new xd0.a();

    private static c a(h hVar) throws m {
        int[] iArrJ;
        if (hVar == null || (iArrJ = hVar.j()) == null) {
            return null;
        }
        int iP = p(iArrJ);
        int i = 0;
        int i2 = 0;
        for (int i3 : iArrJ) {
            i2 += iP - i3;
            if (i3 > 0) {
                break;
            }
        }
        d[] dVarArrD = hVar.d();
        for (int i4 = 0; i2 > 0 && dVarArrD[i4] == null; i4++) {
            i2--;
        }
        for (int length = iArrJ.length - 1; length >= 0; length--) {
            int i5 = iArrJ[length];
            i += iP - i5;
            if (i5 > 0) {
                break;
            }
        }
        for (int length2 = dVarArrD.length - 1; i > 0 && dVarArrD[length2] == null; length2--) {
            i--;
        }
        return hVar.a().a(i2, i, hVar.k());
    }

    private static void b(f fVar, b[][] bVarArr) throws m {
        b bVar = bVarArr[0][1];
        int[] iArrA = bVar.a();
        int iJ = (fVar.j() * fVar.l()) - r(fVar.k());
        if (iArrA.length == 0) {
            if (iJ < 1 || iJ > 928) {
                throw m.a();
            }
            bVar.b(iJ);
            return;
        }
        if (iArrA[0] == iJ || iJ < 1 || iJ > 928) {
            return;
        }
        bVar.b(iJ);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011  */
    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[LOOP:1: B:8:0x000a->B:17:0x0020, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0022 A[EDGE_INSN: B:24:0x0022->B:18:0x0022 BREAK  A[LOOP:1: B:8:0x000a->B:17:0x0020], SYNTHETIC] */
    private static int c(id0.b bVar, int i, int i2, boolean z, int i3, int i4) {
        int i5 = z ? -1 : 1;
        int i6 = i3;
        for (int i7 = 0; i7 < 2; i7++) {
            while (true) {
                if (!z) {
                    if (i6 >= i2) {
                        break;
                    }
                    if (z == bVar.f(i6, i4)) {
                        break;
                        break;
                    }
                    if (Math.abs(i3 - i6) > 2) {
                        return i3;
                    }
                    i6 += i5;
                } else {
                    if (i6 < i) {
                        break;
                    }
                    if (z == bVar.f(i6, i4)) {
                        break;
                    }
                    if (Math.abs(i3 - i6) > 2) {
                        return i3;
                    }
                    i6 += i5;
                }
            }
            i5 = -i5;
            z = !z;
        }
        return i6;
    }

    private static boolean d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    private static int e(int[] iArr, int[] iArr2, int i) throws com.google.zxing.d {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return a.a(iArr, i, iArr2);
        }
        throw com.google.zxing.d.a();
    }

    private static b[][] f(f fVar) {
        int iC;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, fVar.l(), fVar.j() + 2);
        for (b[] bVarArr2 : bVarArr) {
            int i = 0;
            while (true) {
                if (i < bVarArr2.length) {
                    bVarArr2[i] = new b();
                    i++;
                }
            }
        }
        int i2 = 0;
        for (g gVar : fVar.o()) {
            if (gVar != null) {
                for (d dVar : gVar.d()) {
                    if (dVar != null && (iC = dVar.c()) >= 0 && iC < bVarArr.length) {
                        bVarArr[iC][i2].b(dVar.e());
                    }
                }
            }
            i2++;
        }
        return bVarArr;
    }

    private static id0.e g(f fVar) throws m, com.google.zxing.d, com.google.zxing.h {
        b[][] bVarArrF = f(fVar);
        b(fVar, bVarArrF);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[fVar.l() * fVar.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < fVar.l(); i++) {
            int i2 = 0;
            while (i2 < fVar.j()) {
                int i3 = i2 + 1;
                int[] iArrA = bVarArrF[i][i3].a();
                int iJ = (fVar.j() * i) + i2;
                if (iArrA.length == 0) {
                    arrayList.add(Integer.valueOf(iJ));
                } else if (iArrA.length == 1) {
                    iArr[iJ] = iArrA[0];
                } else {
                    arrayList3.add(Integer.valueOf(iJ));
                    arrayList2.add(iArrA);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return h(fVar.k(), iArr, vd0.a.b(arrayList), vd0.a.b(arrayList3), iArr2);
    }

    private static id0.e h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws com.google.zxing.d, com.google.zxing.h {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                throw com.google.zxing.d.a();
            }
            for (int i4 = 0; i4 < length; i4++) {
                iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
            }
            try {
                return j(iArr, i, iArr2);
            } catch (com.google.zxing.d unused) {
                if (length == 0) {
                    throw com.google.zxing.d.a();
                }
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = iArr5[i5];
                    if (i6 < iArr4[i5].length - 1) {
                        iArr5[i5] = i6 + 1;
                        break;
                    }
                    iArr5[i5] = 0;
                    if (i5 == length - 1) {
                        throw com.google.zxing.d.a();
                    }
                }
                i2 = i3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1 A[SYNTHETIC] */
    public static id0.e i(id0.b bVar, t tVar, t tVar2, t tVar3, t tVar4, int i, int i2) throws m, com.google.zxing.d, com.google.zxing.h {
        g hVar;
        g gVar;
        int i3;
        int i4;
        d dVarK;
        h hVar2 = null;
        boolean z = true;
        c cVar = new c(bVar, tVar, tVar2, tVar3, tVar4);
        h hVarS = null;
        boolean z2 = true;
        while (true) {
            h hVarS2 = tVar != null ? s(bVar, cVar, tVar, true, i, i2) : hVar2;
            if (tVar3 != null) {
                hVarS = s(bVar, cVar, tVar3, false, i, i2);
            }
            c cVar2 = cVar;
            f fVarV = v(hVarS2, hVarS);
            if (fVarV == null) {
                throw m.a();
            }
            cVar = fVarV.m();
            if (!z2 || cVar == null || (cVar.g() >= cVar2.g() && cVar.e() <= cVar2.e())) {
                fVarV.p(cVar2);
                int iJ = fVarV.j() + 1;
                fVarV.q(0, hVarS2);
                fVarV.q(iJ, hVarS);
                boolean z3 = hVarS2 != null;
                int i5 = i;
                int i6 = i2;
                int i7 = 1;
                while (i7 <= iJ) {
                    int i8 = z3 ? i7 : iJ - i7;
                    if (fVarV.n(i8) == null) {
                        if (i8 == 0 || i8 == iJ) {
                            hVar = new h(cVar2, i8 == 0 ? z : false);
                        } else {
                            hVar = new g(cVar2);
                        }
                        fVarV.q(i8, hVar);
                        int i9 = -1;
                        int iMin = i5;
                        int iMax = i6;
                        int iG = cVar2.g();
                        int i10 = -1;
                        while (iG <= cVar2.e()) {
                            int iT = t(fVarV, i8, iG, z3);
                            if (iT >= 0 && iT <= cVar2.d()) {
                                gVar = hVar;
                                i3 = i9;
                                i4 = iT;
                                dVarK = k(bVar, cVar2.f(), cVar2.d(), z3, i4, iG, iMin, iMax);
                                if (dVarK != null) {
                                    gVar.f(iG, dVarK);
                                    iMin = Math.min(iMin, dVarK.f());
                                    iMax = Math.max(iMax, dVarK.f());
                                    i10 = i4;
                                }
                            } else if (i10 == i9) {
                                gVar = hVar;
                                i3 = i9;
                            } else {
                                iT = i10;
                                gVar = hVar;
                                i3 = i9;
                                i4 = iT;
                                dVarK = k(bVar, cVar2.f(), cVar2.d(), z3, i4, iG, iMin, iMax);
                                if (dVarK != null) {
                                    gVar.f(iG, dVarK);
                                    iMin = Math.min(iMin, dVarK.f());
                                    iMax = Math.max(iMax, dVarK.f());
                                    i10 = i4;
                                }
                            }
                            iG++;
                            hVar = gVar;
                            i9 = i3;
                        }
                        i5 = iMin;
                        i6 = iMax;
                    }
                    i7++;
                    z = true;
                }
                return g(fVarV);
            }
            hVar2 = hVarS2;
            z2 = false;
        }
    }

    private static id0.e j(int[] iArr, int i, int[] iArr2) throws com.google.zxing.d, com.google.zxing.h {
        if (iArr.length == 0) {
            throw com.google.zxing.h.a();
        }
        int i2 = 1 << (i + 1);
        int iE = e(iArr, iArr2, i2);
        w(iArr, i2);
        id0.e eVarB = e.b(iArr, String.valueOf(i));
        eVarB.n(Integer.valueOf(iE));
        eVarB.m(Integer.valueOf(iArr2.length));
        return eVarB;
    }

    private static d k(id0.b bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int iD;
        int iA;
        int iC = c(bVar, i, i2, z, i3, i4);
        int[] iArrQ = q(bVar, i, i2, z, iC, i4);
        if (iArrQ == null) {
            return null;
        }
        int iD2 = jd0.a.d(iArrQ);
        if (z) {
            i7 = iC + iD2;
        } else {
            for (int i8 = 0; i8 < iArrQ.length / 2; i8++) {
                int i9 = iArrQ[i8];
                iArrQ[i8] = iArrQ[(iArrQ.length - 1) - i8];
                iArrQ[(iArrQ.length - 1) - i8] = i9;
            }
            iC -= iD2;
            i7 = iC;
        }
        if (d(iD2, i5, i6) && (iA = vd0.a.a((iD = i.d(iArrQ)))) != -1) {
            return new d(iC, i7, n(iD), iA);
        }
        return null;
    }

    private static a l(h hVar, h hVar2) {
        a aVarI;
        a aVarI2;
        if (hVar == null || (aVarI = hVar.i()) == null) {
            if (hVar2 == null) {
                return null;
            }
            return hVar2.i();
        }
        if (hVar2 == null || (aVarI2 = hVar2.i()) == null || aVarI.a() == aVarI2.a() || aVarI.b() == aVarI2.b() || aVarI.c() == aVarI2.c()) {
            return aVarI;
        }
        return null;
    }

    private static int[] m(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    private static int n(int i) {
        return o(m(i));
    }

    private static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    private static int p(int[] iArr) {
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:28:0x0027 A[EDGE_INSN: B:28:0x0027->B:16:0x0027 BREAK  A[LOOP:0: B:7:0x000c->B:31:0x000c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x001b A[SYNTHETIC] */
    private static int[] q(id0.b bVar, int i, int i2, boolean z, int i3, int i4) {
        int[] iArr = new int[8];
        int i5 = z ? 1 : -1;
        int i6 = 0;
        boolean z2 = z;
        while (true) {
            if (!z) {
                if (i3 < i) {
                    break;
                }
                if (i6 < 8) {
                    break;
                    break;
                }
                if (bVar.f(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            } else {
                if (i3 >= i2) {
                    break;
                }
                if (i6 < 8) {
                    break;
                }
                if (bVar.f(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            }
        }
        if (i6 != 8) {
            if (z) {
                i = i2;
            }
            if (i3 != i || i6 != 7) {
                return null;
            }
        }
        return iArr;
    }

    private static int r(int i) {
        return 2 << i;
    }

    private static h s(id0.b bVar, c cVar, t tVar, boolean z, int i, int i2) {
        h hVar = new h(cVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int iC = (int) tVar.c();
            for (int iD = (int) tVar.d(); iD <= cVar.e() && iD >= cVar.g(); iD += i4) {
                d dVarK = k(bVar, 0, bVar.l(), z, iC, iD, i, i2);
                if (dVarK != null) {
                    hVar.f(iD, dVarK);
                    iC = z ? dVarK.d() : dVarK.b();
                }
            }
            i3++;
        }
        return hVar;
    }

    private static int t(f fVar, int i, int i2, boolean z) {
        int i3 = z ? 1 : -1;
        int i4 = i - i3;
        d dVarB = u(fVar, i4) ? fVar.n(i4).b(i2) : null;
        if (dVarB != null) {
            return z ? dVarB.b() : dVarB.d();
        }
        d dVarC = fVar.n(i).c(i2);
        if (dVarC != null) {
            return z ? dVarC.d() : dVarC.b();
        }
        if (u(fVar, i4)) {
            dVarC = fVar.n(i4).c(i2);
        }
        if (dVarC != null) {
            return z ? dVarC.b() : dVarC.d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!u(fVar, i)) {
                c cVarM = fVar.m();
                return z ? cVarM.f() : cVarM.d();
            }
            for (d dVar : fVar.n(i).d()) {
                if (dVar != null) {
                    return (z ? dVar.b() : dVar.d()) + (i3 * i5 * (dVar.b() - dVar.d()));
                }
            }
            i5++;
        }
    }

    private static boolean u(f fVar, int i) {
        return i >= 0 && i <= fVar.j() + 1;
    }

    private static f v(h hVar, h hVar2) throws m {
        a aVarL;
        if ((hVar == null && hVar2 == null) || (aVarL = l(hVar, hVar2)) == null) {
            return null;
        }
        return new f(aVarL, c.j(a(hVar), a(hVar2)));
    }

    private static void w(int[] iArr, int i) throws com.google.zxing.h {
        if (iArr.length < 4) {
            throw com.google.zxing.h.a();
        }
        int i2 = iArr[0];
        if (i2 > iArr.length) {
            throw com.google.zxing.h.a();
        }
        if (i2 == 0) {
            if (i >= iArr.length) {
                throw com.google.zxing.h.a();
            }
            iArr[0] = iArr.length - i;
        }
    }
}
