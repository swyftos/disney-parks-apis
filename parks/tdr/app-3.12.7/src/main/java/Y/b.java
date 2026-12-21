package Y;

import java.util.ArrayList;

/* JADX INFO: compiled from: BasicMeasure.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<X.e> f13456a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f13457b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private X.f f13458c;

    /* JADX INFO: compiled from: BasicMeasure.java */
    public static class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static int f13459k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static int f13460l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static int f13461m = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public X.e.b f13462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public X.e.b f13463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f13467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f13468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f13469h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f13470i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f13471j;
    }

    /* JADX INFO: renamed from: Y.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicMeasure.java */
    public interface InterfaceC0151b {
        void a();

        void b(X.e eVar, a aVar);
    }

    public b(X.f fVar) {
        this.f13458c = fVar;
    }

    private boolean a(InterfaceC0151b interfaceC0151b, X.e eVar, int i10) {
        this.f13457b.f13462a = eVar.y();
        this.f13457b.f13463b = eVar.R();
        this.f13457b.f13464c = eVar.U();
        this.f13457b.f13465d = eVar.v();
        a aVar = this.f13457b;
        aVar.f13470i = false;
        aVar.f13471j = i10;
        X.e.b bVar = aVar.f13462a;
        X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar == bVar2;
        boolean z11 = aVar.f13463b == bVar2;
        boolean z12 = z10 && eVar.f12906d0 > 0.0f;
        boolean z13 = z11 && eVar.f12906d0 > 0.0f;
        if (z12 && eVar.f12947y[0] == 4) {
            aVar.f13462a = X.e.b.FIXED;
        }
        if (z13 && eVar.f12947y[1] == 4) {
            aVar.f13463b = X.e.b.FIXED;
        }
        interfaceC0151b.b(eVar, aVar);
        eVar.h1(this.f13457b.f13466e);
        eVar.I0(this.f13457b.f13467f);
        eVar.H0(this.f13457b.f13469h);
        eVar.x0(this.f13457b.f13468g);
        a aVar2 = this.f13457b;
        aVar2.f13471j = a.f13459k;
        return aVar2.f13470i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
  0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    private void b(X.f fVar) {
        boolean z10;
        l lVar;
        n nVar;
        int size = fVar.f13013L0.size();
        boolean zP1 = fVar.P1(64);
        InterfaceC0151b interfaceC0151bF1 = fVar.F1();
        for (int i10 = 0; i10 < size; i10++) {
            X.e eVar = fVar.f13013L0.get(i10);
            if (!(eVar instanceof X.g) && !(eVar instanceof X.a) && !eVar.j0() && (!zP1 || (lVar = eVar.f12907e) == null || (nVar = eVar.f12909f) == null || !lVar.f13540e.f13492j || !nVar.f13540e.f13492j)) {
                X.e.b bVarS = eVar.s(0);
                X.e.b bVarS2 = eVar.s(1);
                X.e.b bVar = X.e.b.MATCH_CONSTRAINT;
                boolean z11 = bVarS == bVar && eVar.f12943w != 1 && bVarS2 == bVar && eVar.f12945x != 1;
                if (!z11 && fVar.P1(1) && !(eVar instanceof X.k)) {
                    if (bVarS == bVar && eVar.f12943w == 0 && bVarS2 != bVar && !eVar.g0()) {
                        z11 = true;
                    }
                    if (bVarS2 == bVar && eVar.f12945x == 0 && bVarS != bVar && !eVar.g0()) {
                        z11 = true;
                    }
                    z10 = (!(bVarS == bVar || bVarS2 == bVar) || eVar.f12906d0 <= 0.0f) ? z11 : true;
                }
                if (!z10) {
                    a(interfaceC0151bF1, eVar, a.f13459k);
                }
            }
        }
        interfaceC0151bF1.a();
    }

    private void c(X.f fVar, String str, int i10, int i11, int i12) {
        int iG = fVar.G();
        int iF = fVar.F();
        fVar.X0(0);
        fVar.W0(0);
        fVar.h1(i11);
        fVar.I0(i12);
        fVar.X0(iG);
        fVar.W0(iF);
        this.f13458c.T1(i10);
        this.f13458c.p1();
    }

    public long d(X.f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19;
        boolean zE1;
        int i20;
        int i21;
        int i22;
        long j10;
        boolean z10;
        int i23;
        boolean zE2;
        b bVar = this;
        InterfaceC0151b interfaceC0151bF1 = fVar.F1();
        int size = fVar.f13013L0.size();
        int iU = fVar.U();
        int iV = fVar.v();
        boolean zB = X.j.b(i10, 128);
        int i24 = (zB || X.j.b(i10, 64)) ? 1 : 0;
        if (i24 != 0) {
            int i25 = 0;
            while (true) {
                if (i25 < size) {
                    X.e eVar = fVar.f13013L0.get(i25);
                    X.e.b bVarY = eVar.y();
                    X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
                    i19 = 1;
                    boolean z11 = (bVarY == bVar2) && (eVar.R() == bVar2) && eVar.t() > 0.0f;
                    if ((eVar.g0() && z11) || ((eVar.i0() && z11) || (eVar instanceof X.k) || eVar.g0() || eVar.i0())) {
                        i24 = 0;
                    } else {
                        i25++;
                    }
                } else {
                    i19 = 1;
                }
            }
        } else {
            i19 = 1;
        }
        if (i24 != 0) {
            boolean z12 = U.d.f11476r;
        }
        int i26 = i24 & (((i13 == 1073741824 && i15 == 1073741824) || zB) ? i19 : 0);
        int i27 = 2;
        if (i26 != 0) {
            int iMin = Math.min(fVar.E(), i14);
            int iMin2 = Math.min(fVar.D(), i16);
            if (i13 == 1073741824 && fVar.U() != iMin) {
                fVar.h1(iMin);
                fVar.I1();
            }
            if (i15 == 1073741824 && fVar.v() != iMin2) {
                fVar.I0(iMin2);
                fVar.I1();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zE1 = fVar.C1(zB);
                i20 = 2;
            } else {
                boolean zD1 = fVar.D1(zB);
                if (i13 == 1073741824) {
                    zE2 = zD1 & fVar.E1(zB, 0);
                    i20 = i19;
                } else {
                    zE2 = zD1;
                    i20 = 0;
                }
                if (i15 == 1073741824) {
                    int i28 = i19;
                    zE1 = fVar.E1(zB, i28) & zE2;
                    i20 += i28;
                } else {
                    zE1 = zE2;
                }
            }
            if (zE1) {
                fVar.m1(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zE1 = false;
            i20 = 0;
        }
        long j11 = 0;
        if (zE1 && i20 == 2) {
            return 0L;
        }
        int iG1 = fVar.G1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = bVar.f13456a.size();
        if (size > 0) {
            bVar.c(fVar, "First pass", 0, iU, iV);
            i21 = iU;
            i22 = iV;
        } else {
            i21 = iU;
            i22 = iV;
        }
        if (size2 > 0) {
            X.e.b bVarY2 = fVar.y();
            X.e.b bVar3 = X.e.b.WRAP_CONTENT;
            boolean z13 = bVarY2 == bVar3;
            boolean z14 = fVar.R() == bVar3;
            int iMax = Math.max(fVar.U(), bVar.f13458c.G());
            int iMax2 = Math.max(fVar.v(), bVar.f13458c.F());
            int i29 = 0;
            boolean zS1 = false;
            while (i29 < size2) {
                long j12 = j11;
                X.e eVar2 = bVar.f13456a.get(i29);
                if (eVar2 instanceof X.k) {
                    int iU2 = eVar2.U();
                    int iV2 = eVar2.v();
                    boolean zA = zS1 | bVar.a(interfaceC0151bF1, eVar2, a.f13460l);
                    int iU3 = eVar2.U();
                    int iV3 = eVar2.v();
                    if (iU3 != iU2) {
                        eVar2.h1(iU3);
                        if (z13 && eVar2.K() > iMax) {
                            iMax = Math.max(iMax, eVar2.K() + eVar2.m(X.d.b.RIGHT).e());
                        }
                        zA = true;
                    }
                    if (iV3 != iV2) {
                        eVar2.I0(iV3);
                        if (z14 && eVar2.p() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar2.p() + eVar2.m(X.d.b.BOTTOM).e());
                        }
                        zA = true;
                    }
                    zS1 = zA | ((X.k) eVar2).s1();
                }
                i29++;
                i21 = i21;
                j11 = j12;
                i26 = i26;
                i27 = 2;
            }
            int i30 = i21;
            int i31 = i26;
            j10 = j11;
            int i32 = i27;
            int i33 = 0;
            while (i33 < i32) {
                int i34 = 0;
                while (i34 < size2) {
                    X.e eVar3 = bVar.f13456a.get(i34);
                    if (((eVar3 instanceof X.h) && !(eVar3 instanceof X.k)) || (eVar3 instanceof X.g) || eVar3.T() == 8 || ((i31 != 0 && eVar3.f12907e.f13540e.f13492j && eVar3.f12909f.f13540e.f13492j) || (eVar3 instanceof X.k))) {
                        i23 = 1;
                    } else {
                        int iU4 = eVar3.U();
                        int iV4 = eVar3.v();
                        int iN = eVar3.n();
                        int i35 = a.f13460l;
                        if (i33 == 1) {
                            i35 = a.f13461m;
                        }
                        boolean zA2 = zS1 | bVar.a(interfaceC0151bF1, eVar3, i35);
                        int iU5 = eVar3.U();
                        int iV5 = eVar3.v();
                        if (iU5 != iU4) {
                            eVar3.h1(iU5);
                            if (z13 && eVar3.K() > iMax) {
                                iMax = Math.max(iMax, eVar3.K() + eVar3.m(X.d.b.RIGHT).e());
                            }
                            z10 = true;
                        } else {
                            z10 = zA2;
                        }
                        if (iV5 != iV4) {
                            eVar3.I0(iV5);
                            if (z14 && eVar3.p() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar3.p() + eVar3.m(X.d.b.BOTTOM).e());
                            }
                            z10 = true;
                        }
                        if (!eVar3.X() || iN == eVar3.n()) {
                            zS1 = z10;
                            i23 = 1;
                        } else {
                            i23 = 1;
                            zS1 = true;
                        }
                    }
                    i34 += i23;
                    bVar = this;
                }
                if (!zS1) {
                    break;
                }
                i33++;
                c(fVar, "intermediate pass", i33, i30, i22);
                i32 = 2;
                zS1 = false;
                bVar = this;
            }
        } else {
            j10 = 0;
        }
        fVar.S1(iG1);
        return j10;
    }

    public void e(X.f fVar) {
        this.f13456a.clear();
        int size = fVar.f13013L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            X.e eVar = fVar.f13013L0.get(i10);
            X.e.b bVarY = eVar.y();
            X.e.b bVar = X.e.b.MATCH_CONSTRAINT;
            if (bVarY == bVar || eVar.R() == bVar) {
                this.f13456a.add(eVar);
            }
        }
        fVar.I1();
    }
}
