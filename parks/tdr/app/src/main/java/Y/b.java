package Y;

import java.util.ArrayList;

/* JADX INFO: compiled from: BasicMeasure.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<X.e> f5161a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f5162b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private X.f f5163c;

    /* JADX INFO: compiled from: BasicMeasure.java */
    public static class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static int f5164k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static int f5165l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static int f5166m = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public X.e.b f5167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public X.e.b f5168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5171e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5172f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5173g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f5174h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f5175i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f5176j;
    }

    /* JADX INFO: renamed from: Y.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicMeasure.java */
    public interface InterfaceC0061b {
        void a();

        void b(X.e eVar, a aVar);
    }

    public b(X.f fVar) {
        this.f5163c = fVar;
    }

    private boolean a(InterfaceC0061b interfaceC0061b, X.e eVar, int i5) {
        this.f5162b.f5167a = eVar.y();
        this.f5162b.f5168b = eVar.R();
        this.f5162b.f5169c = eVar.U();
        this.f5162b.f5170d = eVar.v();
        a aVar = this.f5162b;
        aVar.f5175i = false;
        aVar.f5176j = i5;
        X.e.b bVar = aVar.f5167a;
        X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
        boolean z4 = bVar == bVar2;
        boolean z5 = aVar.f5168b == bVar2;
        boolean z6 = z4 && eVar.f4824d0 > 0.0f;
        boolean z7 = z5 && eVar.f4824d0 > 0.0f;
        if (z6 && eVar.f4865y[0] == 4) {
            aVar.f5167a = X.e.b.FIXED;
        }
        if (z7 && eVar.f4865y[1] == 4) {
            aVar.f5168b = X.e.b.FIXED;
        }
        interfaceC0061b.b(eVar, aVar);
        eVar.h1(this.f5162b.f5171e);
        eVar.I0(this.f5162b.f5172f);
        eVar.H0(this.f5162b.f5174h);
        eVar.x0(this.f5162b.f5173g);
        a aVar2 = this.f5162b;
        aVar2.f5176j = a.f5164k;
        return aVar2.f5175i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
  0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    private void b(X.f fVar) {
        boolean z4;
        l lVar;
        n nVar;
        int size = fVar.f4931L0.size();
        boolean zP1 = fVar.P1(64);
        InterfaceC0061b interfaceC0061bF1 = fVar.F1();
        for (int i5 = 0; i5 < size; i5++) {
            X.e eVar = fVar.f4931L0.get(i5);
            if (!(eVar instanceof X.g) && !(eVar instanceof X.a) && !eVar.j0() && (!zP1 || (lVar = eVar.f4825e) == null || (nVar = eVar.f4827f) == null || !lVar.f5245e.f5197j || !nVar.f5245e.f5197j)) {
                X.e.b bVarS = eVar.s(0);
                X.e.b bVarS2 = eVar.s(1);
                X.e.b bVar = X.e.b.MATCH_CONSTRAINT;
                boolean z5 = bVarS == bVar && eVar.f4861w != 1 && bVarS2 == bVar && eVar.f4863x != 1;
                if (!z5 && fVar.P1(1) && !(eVar instanceof X.k)) {
                    if (bVarS == bVar && eVar.f4861w == 0 && bVarS2 != bVar && !eVar.g0()) {
                        z5 = true;
                    }
                    if (bVarS2 == bVar && eVar.f4863x == 0 && bVarS != bVar && !eVar.g0()) {
                        z5 = true;
                    }
                    z4 = (!(bVarS == bVar || bVarS2 == bVar) || eVar.f4824d0 <= 0.0f) ? z5 : true;
                }
                if (!z4) {
                    a(interfaceC0061bF1, eVar, a.f5164k);
                }
            }
        }
        interfaceC0061bF1.a();
    }

    private void c(X.f fVar, String str, int i5, int i6, int i7) {
        int iG = fVar.G();
        int iF = fVar.F();
        fVar.X0(0);
        fVar.W0(0);
        fVar.h1(i6);
        fVar.I0(i7);
        fVar.X0(iG);
        fVar.W0(iF);
        this.f5163c.T1(i5);
        this.f5163c.p1();
    }

    public long d(X.f fVar, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        int i14;
        boolean zE1;
        int i15;
        int i16;
        int i17;
        long j5;
        boolean z4;
        int i18;
        boolean zE2;
        b bVar = this;
        InterfaceC0061b interfaceC0061bF1 = fVar.F1();
        int size = fVar.f4931L0.size();
        int iU = fVar.U();
        int iV = fVar.v();
        boolean zB = X.j.b(i5, 128);
        int i19 = (zB || X.j.b(i5, 64)) ? 1 : 0;
        if (i19 != 0) {
            int i20 = 0;
            while (true) {
                if (i20 < size) {
                    X.e eVar = fVar.f4931L0.get(i20);
                    X.e.b bVarY = eVar.y();
                    X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
                    i14 = 1;
                    boolean z5 = (bVarY == bVar2) && (eVar.R() == bVar2) && eVar.t() > 0.0f;
                    if ((eVar.g0() && z5) || ((eVar.i0() && z5) || (eVar instanceof X.k) || eVar.g0() || eVar.i0())) {
                        i19 = 0;
                    } else {
                        i20++;
                    }
                } else {
                    i14 = 1;
                }
            }
        } else {
            i14 = 1;
        }
        if (i19 != 0) {
            boolean z6 = U.d.f4371r;
        }
        int i21 = i19 & (((i8 == 1073741824 && i10 == 1073741824) || zB) ? i14 : 0);
        int i22 = 2;
        if (i21 != 0) {
            int iMin = Math.min(fVar.E(), i9);
            int iMin2 = Math.min(fVar.D(), i11);
            if (i8 == 1073741824 && fVar.U() != iMin) {
                fVar.h1(iMin);
                fVar.I1();
            }
            if (i10 == 1073741824 && fVar.v() != iMin2) {
                fVar.I0(iMin2);
                fVar.I1();
            }
            if (i8 == 1073741824 && i10 == 1073741824) {
                zE1 = fVar.C1(zB);
                i15 = 2;
            } else {
                boolean zD1 = fVar.D1(zB);
                if (i8 == 1073741824) {
                    zE2 = zD1 & fVar.E1(zB, 0);
                    i15 = i14;
                } else {
                    zE2 = zD1;
                    i15 = 0;
                }
                if (i10 == 1073741824) {
                    int i23 = i14;
                    zE1 = fVar.E1(zB, i23) & zE2;
                    i15 += i23;
                } else {
                    zE1 = zE2;
                }
            }
            if (zE1) {
                fVar.m1(i8 == 1073741824, i10 == 1073741824);
            }
        } else {
            zE1 = false;
            i15 = 0;
        }
        long j6 = 0;
        if (zE1 && i15 == 2) {
            return 0L;
        }
        int iG1 = fVar.G1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = bVar.f5161a.size();
        if (size > 0) {
            bVar.c(fVar, "First pass", 0, iU, iV);
            i16 = iU;
            i17 = iV;
        } else {
            i16 = iU;
            i17 = iV;
        }
        if (size2 > 0) {
            X.e.b bVarY2 = fVar.y();
            X.e.b bVar3 = X.e.b.WRAP_CONTENT;
            boolean z7 = bVarY2 == bVar3;
            boolean z8 = fVar.R() == bVar3;
            int iMax = Math.max(fVar.U(), bVar.f5163c.G());
            int iMax2 = Math.max(fVar.v(), bVar.f5163c.F());
            int i24 = 0;
            boolean zS1 = false;
            while (i24 < size2) {
                long j7 = j6;
                X.e eVar2 = bVar.f5161a.get(i24);
                if (eVar2 instanceof X.k) {
                    int iU2 = eVar2.U();
                    int iV2 = eVar2.v();
                    boolean zA = zS1 | bVar.a(interfaceC0061bF1, eVar2, a.f5165l);
                    int iU3 = eVar2.U();
                    int iV3 = eVar2.v();
                    if (iU3 != iU2) {
                        eVar2.h1(iU3);
                        if (z7 && eVar2.K() > iMax) {
                            iMax = Math.max(iMax, eVar2.K() + eVar2.m(X.d.b.RIGHT).e());
                        }
                        zA = true;
                    }
                    if (iV3 != iV2) {
                        eVar2.I0(iV3);
                        if (z8 && eVar2.p() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar2.p() + eVar2.m(X.d.b.BOTTOM).e());
                        }
                        zA = true;
                    }
                    zS1 = zA | ((X.k) eVar2).s1();
                }
                i24++;
                i16 = i16;
                j6 = j7;
                i21 = i21;
                i22 = 2;
            }
            int i25 = i16;
            int i26 = i21;
            j5 = j6;
            int i27 = i22;
            int i28 = 0;
            while (i28 < i27) {
                int i29 = 0;
                while (i29 < size2) {
                    X.e eVar3 = bVar.f5161a.get(i29);
                    if (((eVar3 instanceof X.h) && !(eVar3 instanceof X.k)) || (eVar3 instanceof X.g) || eVar3.T() == 8 || ((i26 != 0 && eVar3.f4825e.f5245e.f5197j && eVar3.f4827f.f5245e.f5197j) || (eVar3 instanceof X.k))) {
                        i18 = 1;
                    } else {
                        int iU4 = eVar3.U();
                        int iV4 = eVar3.v();
                        int iN = eVar3.n();
                        int i30 = a.f5165l;
                        if (i28 == 1) {
                            i30 = a.f5166m;
                        }
                        boolean zA2 = zS1 | bVar.a(interfaceC0061bF1, eVar3, i30);
                        int iU5 = eVar3.U();
                        int iV5 = eVar3.v();
                        if (iU5 != iU4) {
                            eVar3.h1(iU5);
                            if (z7 && eVar3.K() > iMax) {
                                iMax = Math.max(iMax, eVar3.K() + eVar3.m(X.d.b.RIGHT).e());
                            }
                            z4 = true;
                        } else {
                            z4 = zA2;
                        }
                        if (iV5 != iV4) {
                            eVar3.I0(iV5);
                            if (z8 && eVar3.p() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar3.p() + eVar3.m(X.d.b.BOTTOM).e());
                            }
                            z4 = true;
                        }
                        if (!eVar3.X() || iN == eVar3.n()) {
                            zS1 = z4;
                            i18 = 1;
                        } else {
                            i18 = 1;
                            zS1 = true;
                        }
                    }
                    i29 += i18;
                    bVar = this;
                }
                if (!zS1) {
                    break;
                }
                i28++;
                c(fVar, "intermediate pass", i28, i25, i17);
                i27 = 2;
                zS1 = false;
                bVar = this;
            }
        } else {
            j5 = 0;
        }
        fVar.S1(iG1);
        return j5;
    }

    public void e(X.f fVar) {
        this.f5161a.clear();
        int size = fVar.f4931L0.size();
        for (int i5 = 0; i5 < size; i5++) {
            X.e eVar = fVar.f4931L0.get(i5);
            X.e.b bVarY = eVar.y();
            X.e.b bVar = X.e.b.MATCH_CONSTRAINT;
            if (bVarY == bVar || eVar.R() == bVar) {
                this.f5161a.add(eVar);
            }
        }
        fVar.I1();
    }
}
