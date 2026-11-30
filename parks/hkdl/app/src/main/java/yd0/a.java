package yd0;

import ce0.l;
import ee0.c;
import ee0.e;
import vd0.m;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class a {
    private static final int[] g = {3808, 476, 2107, 1799};
    private final ce0.b a;
    private boolean b;
    private int c;
    private int d;
    private int e;
    private int f;

    /* JADX INFO: renamed from: yd0.a$a, reason: collision with other inner class name */
    static final class C0054a {
        private final int a;
        private final int b;

        C0054a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        int a() {
            return this.a;
        }

        int b() {
            return this.b;
        }
    }

    static final class b {
        private final int a;
        private final int b;

        b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        int a() {
            return this.a;
        }

        int b() {
            return this.b;
        }

        s c() {
            return new s(this.a, this.b);
        }

        public String toString() {
            return "<" + this.a + ' ' + this.b + '>';
        }
    }

    public a(ce0.b bVar) {
        this.a = bVar;
    }

    private static float b(s sVar, s sVar2) {
        return de0.a.a(sVar.c(), sVar.d(), sVar2.c(), sVar2.d());
    }

    private static float c(b bVar, b bVar2) {
        return de0.a.b(bVar.a(), bVar.b(), bVar2.a(), bVar2.b());
    }

    private static s[] d(s[] sVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float fC = sVarArr[0].c() - sVarArr[2].c();
        float fD = sVarArr[0].d() - sVarArr[2].d();
        float fC2 = (sVarArr[0].c() + sVarArr[2].c()) / 2.0f;
        float fD2 = (sVarArr[0].d() + sVarArr[2].d()) / 2.0f;
        float f2 = fC * f;
        float f3 = fD * f;
        s sVar = new s(fC2 + f2, fD2 + f3);
        s sVar2 = new s(fC2 - f2, fD2 - f3);
        float fC3 = sVarArr[1].c() - sVarArr[3].c();
        float fD3 = sVarArr[1].d() - sVarArr[3].d();
        float fC4 = (sVarArr[1].c() + sVarArr[3].c()) / 2.0f;
        float fD4 = (sVarArr[1].d() + sVarArr[3].d()) / 2.0f;
        float f4 = fC3 * f;
        float f5 = f * fD3;
        return new s[]{sVar, new s(fC4 + f4, fD4 + f5), sVar2, new s(fC4 - f4, fD4 - f5)};
    }

    private int e(s[] sVarArr) throws m {
        long j;
        long j2;
        if (!o(sVarArr[0]) || !o(sVarArr[1]) || !o(sVarArr[2]) || !o(sVarArr[3])) {
            throw m.a();
        }
        int i = this.e * 2;
        int[] iArr = {r(sVarArr[0], sVarArr[1], i), r(sVarArr[1], sVarArr[2], i), r(sVarArr[2], sVarArr[3], i), r(sVarArr[3], sVarArr[0], i)};
        this.f = m(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f + i2) % 4];
            if (this.b) {
                j = j3 << 7;
                j2 = (i3 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j + j2;
        }
        C0054a c0054aH = h(j3, this.b);
        int iA = c0054aH.a();
        if (this.b) {
            this.c = (iA >> 6) + 1;
            this.d = (iA & 63) + 1;
        } else {
            this.c = (iA >> 11) + 1;
            this.d = (iA & 2047) + 1;
        }
        return c0054aH.b();
    }

    private s[] f(b bVar) throws m {
        this.e = 1;
        b bVar2 = bVar;
        b bVar3 = bVar2;
        b bVar4 = bVar3;
        boolean z = true;
        while (this.e < 9) {
            b bVarJ = j(bVar, z, 1, -1);
            b bVarJ2 = j(bVar2, z, 1, 1);
            b bVarJ3 = j(bVar3, z, -1, 1);
            b bVarJ4 = j(bVar4, z, -1, -1);
            if (this.e > 2) {
                double dC = (c(bVarJ4, bVarJ) * this.e) / (c(bVar4, bVar) * (this.e + 2));
                if (dC < 0.75d || dC > 1.25d || !p(bVarJ, bVarJ2, bVarJ3, bVarJ4)) {
                    break;
                }
            }
            z = !z;
            this.e++;
            bVar4 = bVarJ4;
            bVar = bVarJ;
            bVar2 = bVarJ2;
            bVar3 = bVarJ3;
        }
        int i = this.e;
        if (i != 5 && i != 7) {
            throw m.a();
        }
        this.b = i == 5;
        s[] sVarArr = {new s(bVar.a() + 0.5f, bVar.b() - 0.5f), new s(bVar2.a() + 0.5f, bVar2.b() + 0.5f), new s(bVar3.a() - 0.5f, bVar3.b() + 0.5f), new s(bVar4.a() - 0.5f, bVar4.b() - 0.5f)};
        int i2 = this.e;
        return d(sVarArr, (i2 * 2) - 3, i2 * 2);
    }

    private int g(b bVar, b bVar2) {
        float fC = c(bVar, bVar2);
        if (fC == 0.0f) {
            return 0;
        }
        float fA = (bVar2.a() - bVar.a()) / fC;
        float fB = (bVar2.b() - bVar.b()) / fC;
        float fA2 = bVar.a();
        float fB2 = bVar.b();
        boolean zG = this.a.g(bVar.a(), bVar.b());
        int iFloor = (int) Math.floor(fC);
        int i = 0;
        for (int i2 = 0; i2 < iFloor; i2++) {
            if (this.a.g(de0.a.c(fA2), de0.a.c(fB2)) != zG) {
                i++;
            }
            fA2 += fA;
            fB2 += fB;
        }
        float f = i / fC;
        if (f <= 0.1f || f >= 0.9f) {
            return (f <= 0.1f) == zG ? 1 : -1;
        }
        return 0;
    }

    private static C0054a h(long j, boolean z) throws m {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            int iA = new c(ee0.a.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return new C0054a(i5, iA);
        } catch (e unused) {
            throw m.a();
        }
    }

    private int i() {
        if (this.b) {
            return (this.c * 4) + 11;
        }
        int i = this.c;
        return (i * 4) + ((((i * 2) + 6) / 15) * 2) + 15;
    }

    private b j(b bVar, boolean z, int i, int i2) {
        int iA = bVar.a() + i;
        int iB = bVar.b();
        while (true) {
            iB += i2;
            if (!n(iA, iB) || this.a.g(iA, iB) != z) {
                break;
            }
            iA += i;
        }
        int i3 = iA - i;
        int i4 = iB - i2;
        while (n(i3, i4) && this.a.g(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (n(i5, i4) && this.a.g(i5, i4) == z) {
            i4 += i2;
        }
        return new b(i5, i4 - i2);
    }

    private b k() {
        s sVarC;
        s sVar;
        s sVar2;
        s sVar3;
        s sVarC2;
        s sVarC3;
        s sVarC4;
        s sVarC5;
        try {
            s[] sVarArrC = new de0.b(this.a).c();
            sVar2 = sVarArrC[0];
            sVar3 = sVarArrC[1];
            sVar = sVarArrC[2];
            sVarC = sVarArrC[3];
        } catch (m unused) {
            int iN = this.a.n() / 2;
            int iK = this.a.k() / 2;
            int i = iN + 7;
            int i2 = iK - 7;
            s sVarC6 = j(new b(i, i2), false, 1, -1).c();
            int i3 = iK + 7;
            s sVarC7 = j(new b(i, i3), false, 1, 1).c();
            int i4 = iN - 7;
            s sVarC8 = j(new b(i4, i3), false, -1, 1).c();
            sVarC = j(new b(i4, i2), false, -1, -1).c();
            sVar = sVarC8;
            sVar2 = sVarC6;
            sVar3 = sVarC7;
        }
        int iC = de0.a.c((((sVar2.c() + sVarC.c()) + sVar3.c()) + sVar.c()) / 4.0f);
        int iC2 = de0.a.c((((sVar2.d() + sVarC.d()) + sVar3.d()) + sVar.d()) / 4.0f);
        try {
            s[] sVarArrC2 = new de0.b(this.a, 15, iC, iC2).c();
            sVarC2 = sVarArrC2[0];
            sVarC3 = sVarArrC2[1];
            sVarC4 = sVarArrC2[2];
            sVarC5 = sVarArrC2[3];
        } catch (m unused2) {
            int i5 = iC + 7;
            int i6 = iC2 - 7;
            sVarC2 = j(new b(i5, i6), false, 1, -1).c();
            int i7 = iC2 + 7;
            sVarC3 = j(new b(i5, i7), false, 1, 1).c();
            int i8 = iC - 7;
            sVarC4 = j(new b(i8, i7), false, -1, 1).c();
            sVarC5 = j(new b(i8, i6), false, -1, -1).c();
        }
        return new b(de0.a.c((((sVarC2.c() + sVarC5.c()) + sVarC3.c()) + sVarC4.c()) / 4.0f), de0.a.c((((sVarC2.d() + sVarC5.d()) + sVarC3.d()) + sVarC4.d()) / 4.0f));
    }

    private s[] l(s[] sVarArr) {
        return d(sVarArr, this.e * 2, i());
    }

    private static int m(int[] iArr, int i) throws m {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw m.a();
    }

    private boolean n(int i, int i2) {
        return i >= 0 && i < this.a.n() && i2 >= 0 && i2 < this.a.k();
    }

    private boolean o(s sVar) {
        return n(de0.a.c(sVar.c()), de0.a.c(sVar.d()));
    }

    private boolean p(b bVar, b bVar2, b bVar3, b bVar4) {
        b bVar5 = new b(Math.max(0, bVar.a() - 3), Math.min(this.a.k() - 1, bVar.b() + 3));
        b bVar6 = new b(Math.max(0, bVar2.a() - 3), Math.max(0, bVar2.b() - 3));
        b bVar7 = new b(Math.min(this.a.n() - 1, bVar3.a() + 3), Math.max(0, Math.min(this.a.k() - 1, bVar3.b() - 3)));
        b bVar8 = new b(Math.min(this.a.n() - 1, bVar4.a() + 3), Math.min(this.a.k() - 1, bVar4.b() + 3));
        int iG = g(bVar8, bVar5);
        return iG != 0 && g(bVar5, bVar6) == iG && g(bVar6, bVar7) == iG && g(bVar7, bVar8) == iG;
    }

    private ce0.b q(ce0.b bVar, s sVar, s sVar2, s sVar3, s sVar4) throws m {
        l lVarB = l.b();
        int i = i();
        float f = i / 2.0f;
        int i2 = this.e;
        float f2 = f - i2;
        float f3 = f + i2;
        return lVarB.c(bVar, i, i, f2, f2, f3, f2, f3, f3, f2, f3, sVar.c(), sVar.d(), sVar2.c(), sVar2.d(), sVar3.c(), sVar3.d(), sVar4.c(), sVar4.d());
    }

    private int r(s sVar, s sVar2, int i) {
        float fB = b(sVar, sVar2);
        float f = fB / i;
        float fC = sVar.c();
        float fD = sVar.d();
        float fC2 = ((sVar2.c() - sVar.c()) * f) / fB;
        float fD2 = (f * (sVar2.d() - sVar.d())) / fB;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.a.g(de0.a.c((f2 * fC2) + fC), de0.a.c((f2 * fD2) + fD))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    public wd0.a a(boolean z) throws m {
        s[] sVarArrF = f(k());
        if (z) {
            s sVar = sVarArrF[0];
            sVarArrF[0] = sVarArrF[2];
            sVarArrF[2] = sVar;
        }
        int iE = e(sVarArrF);
        ce0.b bVar = this.a;
        int i = this.f;
        return new wd0.a(q(bVar, sVarArrF[i % 4], sVarArrF[(i + 1) % 4], sVarArrF[(i + 2) % 4], sVarArrF[(i + 3) % 4]), l(sVarArrF), this.b, this.d, this.c, iE);
    }
}
