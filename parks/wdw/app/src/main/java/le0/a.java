package le0;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.google.zxing.m;
import com.google.zxing.t;
import qe0.l;
import se0.c;
import se0.e;

/* JADX INFO: loaded from: classes36.dex */
public final class a {
    private static final int[] g = {3808, 476, 2107, 1799};
    private final qe0.b a;
    private boolean b;
    private int c;
    private int d;
    private int e;
    private int f;

    /* JADX INFO: renamed from: le0.a$a, reason: collision with other inner class name */
    static final class C0017a {
        private final int a;
        private final int b;

        C0017a(int i, int i2) {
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

        t c() {
            return new t(this.a, this.b);
        }

        public String toString() {
            return "<" + this.a + ' ' + this.b + '>';
        }
    }

    public a(qe0.b bVar) {
        this.a = bVar;
    }

    private static float b(t tVar, t tVar2) {
        return re0.a.a(tVar.c(), tVar.d(), tVar2.c(), tVar2.d());
    }

    private static float c(b bVar, b bVar2) {
        return re0.a.b(bVar.a(), bVar.b(), bVar2.a(), bVar2.b());
    }

    private static t[] d(t[] tVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float fC = tVarArr[0].c() - tVarArr[2].c();
        float fD = tVarArr[0].d() - tVarArr[2].d();
        float fC2 = (tVarArr[0].c() + tVarArr[2].c()) / 2.0f;
        float fD2 = (tVarArr[0].d() + tVarArr[2].d()) / 2.0f;
        float f2 = fC * f;
        float f3 = fD * f;
        t tVar = new t(fC2 + f2, fD2 + f3);
        t tVar2 = new t(fC2 - f2, fD2 - f3);
        float fC3 = tVarArr[1].c() - tVarArr[3].c();
        float fD3 = tVarArr[1].d() - tVarArr[3].d();
        float fC4 = (tVarArr[1].c() + tVarArr[3].c()) / 2.0f;
        float fD4 = (tVarArr[1].d() + tVarArr[3].d()) / 2.0f;
        float f4 = fC3 * f;
        float f5 = f * fD3;
        return new t[]{tVar, new t(fC4 + f4, fD4 + f5), tVar2, new t(fC4 - f4, fD4 - f5)};
    }

    private int e(t[] tVarArr) throws m {
        long j;
        long j2;
        if (!o(tVarArr[0]) || !o(tVarArr[1]) || !o(tVarArr[2]) || !o(tVarArr[3])) {
            throw m.a();
        }
        int i = this.e * 2;
        int[] iArr = {r(tVarArr[0], tVarArr[1], i), r(tVarArr[1], tVarArr[2], i), r(tVarArr[2], tVarArr[3], i), r(tVarArr[3], tVarArr[0], i)};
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
        C0017a c0017aH = h(j3, this.b);
        int iA = c0017aH.a();
        if (this.b) {
            this.c = (iA >> 6) + 1;
            this.d = (iA & 63) + 1;
        } else {
            this.c = (iA >> 11) + 1;
            this.d = (iA & 2047) + 1;
        }
        return c0017aH.b();
    }

    private t[] f(b bVar) throws m {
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
        t[] tVarArr = {new t(bVar.a() + 0.5f, bVar.b() - 0.5f), new t(bVar2.a() + 0.5f, bVar2.b() + 0.5f), new t(bVar3.a() - 0.5f, bVar3.b() + 0.5f), new t(bVar4.a() - 0.5f, bVar4.b() - 0.5f)};
        int i2 = this.e;
        return d(tVarArr, (i2 * 2) - 3, i2 * 2);
    }

    private int g(b bVar, b bVar2) {
        float fC = c(bVar, bVar2);
        if (fC == CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA) {
            return 0;
        }
        float fA = (bVar2.a() - bVar.a()) / fC;
        float fB = (bVar2.b() - bVar.b()) / fC;
        float fA2 = bVar.a();
        float fB2 = bVar.b();
        boolean zF = this.a.f(bVar.a(), bVar.b());
        int iFloor = (int) Math.floor(fC);
        int i = 0;
        for (int i2 = 0; i2 < iFloor; i2++) {
            if (this.a.f(re0.a.c(fA2), re0.a.c(fB2)) != zF) {
                i++;
            }
            fA2 += fA;
            fB2 += fB;
        }
        float f = i / fC;
        if (f <= 0.1f || f >= 0.9f) {
            return (f <= 0.1f) == zF ? 1 : -1;
        }
        return 0;
    }

    private static C0017a h(long j, boolean z) throws m {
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
            int iA = new c(se0.a.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return new C0017a(i5, iA);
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
            if (!n(iA, iB) || this.a.f(iA, iB) != z) {
                break;
            }
            iA += i;
        }
        int i3 = iA - i;
        int i4 = iB - i2;
        while (n(i3, i4) && this.a.f(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (n(i5, i4) && this.a.f(i5, i4) == z) {
            i4 += i2;
        }
        return new b(i5, i4 - i2);
    }

    private b k() {
        t tVarC;
        t tVar;
        t tVar2;
        t tVar3;
        t tVarC2;
        t tVarC3;
        t tVarC4;
        t tVarC5;
        try {
            t[] tVarArrC = new re0.b(this.a).c();
            tVar2 = tVarArrC[0];
            tVar3 = tVarArrC[1];
            tVar = tVarArrC[2];
            tVarC = tVarArrC[3];
        } catch (m unused) {
            int iM = this.a.m() / 2;
            int i = this.a.i() / 2;
            int i2 = iM + 7;
            int i3 = i - 7;
            t tVarC6 = j(new b(i2, i3), false, 1, -1).c();
            int i4 = i + 7;
            t tVarC7 = j(new b(i2, i4), false, 1, 1).c();
            int i5 = iM - 7;
            t tVarC8 = j(new b(i5, i4), false, -1, 1).c();
            tVarC = j(new b(i5, i3), false, -1, -1).c();
            tVar = tVarC8;
            tVar2 = tVarC6;
            tVar3 = tVarC7;
        }
        int iC = re0.a.c((((tVar2.c() + tVarC.c()) + tVar3.c()) + tVar.c()) / 4.0f);
        int iC2 = re0.a.c((((tVar2.d() + tVarC.d()) + tVar3.d()) + tVar.d()) / 4.0f);
        try {
            t[] tVarArrC2 = new re0.b(this.a, 15, iC, iC2).c();
            tVarC2 = tVarArrC2[0];
            tVarC3 = tVarArrC2[1];
            tVarC4 = tVarArrC2[2];
            tVarC5 = tVarArrC2[3];
        } catch (m unused2) {
            int i6 = iC + 7;
            int i7 = iC2 - 7;
            tVarC2 = j(new b(i6, i7), false, 1, -1).c();
            int i8 = iC2 + 7;
            tVarC3 = j(new b(i6, i8), false, 1, 1).c();
            int i9 = iC - 7;
            tVarC4 = j(new b(i9, i8), false, -1, 1).c();
            tVarC5 = j(new b(i9, i7), false, -1, -1).c();
        }
        return new b(re0.a.c((((tVarC2.c() + tVarC5.c()) + tVarC3.c()) + tVarC4.c()) / 4.0f), re0.a.c((((tVarC2.d() + tVarC5.d()) + tVarC3.d()) + tVarC4.d()) / 4.0f));
    }

    private t[] l(t[] tVarArr) {
        return d(tVarArr, this.e * 2, i());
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
        return i >= 0 && i < this.a.m() && i2 >= 0 && i2 < this.a.i();
    }

    private boolean o(t tVar) {
        return n(re0.a.c(tVar.c()), re0.a.c(tVar.d()));
    }

    private boolean p(b bVar, b bVar2, b bVar3, b bVar4) {
        b bVar5 = new b(Math.max(0, bVar.a() - 3), Math.min(this.a.i() - 1, bVar.b() + 3));
        b bVar6 = new b(Math.max(0, bVar2.a() - 3), Math.max(0, bVar2.b() - 3));
        b bVar7 = new b(Math.min(this.a.m() - 1, bVar3.a() + 3), Math.max(0, Math.min(this.a.i() - 1, bVar3.b() - 3)));
        b bVar8 = new b(Math.min(this.a.m() - 1, bVar4.a() + 3), Math.min(this.a.i() - 1, bVar4.b() + 3));
        int iG = g(bVar8, bVar5);
        return iG != 0 && g(bVar5, bVar6) == iG && g(bVar6, bVar7) == iG && g(bVar7, bVar8) == iG;
    }

    private qe0.b q(qe0.b bVar, t tVar, t tVar2, t tVar3, t tVar4) throws m {
        l lVarB = l.b();
        int i = i();
        float f = i / 2.0f;
        int i2 = this.e;
        float f2 = f - i2;
        float f3 = f + i2;
        return lVarB.c(bVar, i, i, f2, f2, f3, f2, f3, f3, f2, f3, tVar.c(), tVar.d(), tVar2.c(), tVar2.d(), tVar3.c(), tVar3.d(), tVar4.c(), tVar4.d());
    }

    private int r(t tVar, t tVar2, int i) {
        float fB = b(tVar, tVar2);
        float f = fB / i;
        float fC = tVar.c();
        float fD = tVar.d();
        float fC2 = ((tVar2.c() - tVar.c()) * f) / fB;
        float fD2 = (f * (tVar2.d() - tVar.d())) / fB;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.a.f(re0.a.c((f2 * fC2) + fC), re0.a.c((f2 * fD2) + fD))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    public je0.a a(boolean z) throws m {
        t[] tVarArrF = f(k());
        if (z) {
            t tVar = tVarArrF[0];
            tVarArrF[0] = tVarArrF[2];
            tVarArrF[2] = tVar;
        }
        int iE = e(tVarArrF);
        qe0.b bVar = this.a;
        int i = this.f;
        return new je0.a(q(bVar, tVarArrF[i % 4], tVarArrF[(i + 1) % 4], tVarArrF[(i + 2) % 4], tVarArrF[(i + 3) % 4]), l(tVarArrF), this.b, this.d, this.c, iE);
    }
}
