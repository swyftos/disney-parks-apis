package f4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<e4.e> f11184a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f11185b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e4.f f11186c;

    public static class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static int f11187k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static int f11188l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static int f11189m = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e4.e.b f11190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e4.e.b f11191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11192c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11193d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11194e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11195f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11196g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f11197h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f11198i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f11199j;
    }

    /* JADX INFO: renamed from: f4.b$b, reason: collision with other inner class name */
    public interface InterfaceC0152b {
        void a();

        void b(e4.e eVar, a aVar);
    }

    public b(e4.f fVar) {
        this.f11186c = fVar;
    }

    private boolean a(InterfaceC0152b interfaceC0152b, e4.e eVar, int i6) {
        this.f11185b.f11190a = eVar.C();
        this.f11185b.f11191b = eVar.V();
        this.f11185b.f11192c = eVar.Y();
        this.f11185b.f11193d = eVar.z();
        a aVar = this.f11185b;
        aVar.f11198i = false;
        aVar.f11199j = i6;
        e4.e.b bVar = aVar.f11190a;
        e4.e.b bVar2 = e4.e.b.MATCH_CONSTRAINT;
        boolean z5 = bVar == bVar2;
        boolean z6 = aVar.f11191b == bVar2;
        boolean z7 = z5 && eVar.f10980f0 > 0.0f;
        boolean z8 = z6 && eVar.f10980f0 > 0.0f;
        if (z7 && eVar.f11017y[0] == 4) {
            aVar.f11190a = e4.e.b.FIXED;
        }
        if (z8 && eVar.f11017y[1] == 4) {
            aVar.f11191b = e4.e.b.FIXED;
        }
        interfaceC0152b.b(eVar, aVar);
        eVar.o1(this.f11185b.f11194e);
        eVar.P0(this.f11185b.f11195f);
        eVar.O0(this.f11185b.f11197h);
        eVar.E0(this.f11185b.f11196g);
        a aVar2 = this.f11185b;
        aVar2.f11199j = a.f11187k;
        return aVar2.f11198i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
  0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    private void b(e4.f fVar) {
        boolean z5;
        l lVar;
        n nVar;
        int size = fVar.V0.size();
        boolean zY1 = fVar.Y1(64);
        InterfaceC0152b interfaceC0152bN1 = fVar.N1();
        for (int i6 = 0; i6 < size; i6++) {
            e4.e eVar = fVar.V0.get(i6);
            if (!(eVar instanceof e4.h) && !(eVar instanceof e4.a) && !eVar.n0() && (!zY1 || (lVar = eVar.f10977e) == null || (nVar = eVar.f10979f) == null || !lVar.f11259e.f11220j || !nVar.f11259e.f11220j)) {
                e4.e.b bVarW = eVar.w(0);
                e4.e.b bVarW2 = eVar.w(1);
                e4.e.b bVar = e4.e.b.MATCH_CONSTRAINT;
                boolean z6 = bVarW == bVar && eVar.f11013w != 1 && bVarW2 == bVar && eVar.f11015x != 1;
                if (!z6 && fVar.Y1(1) && !(eVar instanceof e4.m)) {
                    if (bVarW == bVar && eVar.f11013w == 0 && bVarW2 != bVar && !eVar.k0()) {
                        z6 = true;
                    }
                    if (bVarW2 == bVar && eVar.f11015x == 0 && bVarW != bVar && !eVar.k0()) {
                        z6 = true;
                    }
                    z5 = (!(bVarW == bVar || bVarW2 == bVar) || eVar.f10980f0 <= 0.0f) ? z6 : true;
                }
                if (!z5) {
                    a(interfaceC0152bN1, eVar, a.f11187k);
                }
            }
        }
        interfaceC0152bN1.a();
    }

    private void c(e4.f fVar, String str, int i6, int i7, int i8) {
        int iK = fVar.K();
        int iJ = fVar.J();
        fVar.e1(0);
        fVar.d1(0);
        fVar.o1(i7);
        fVar.P0(i8);
        fVar.e1(iK);
        fVar.d1(iJ);
        this.f11186c.c2(i6);
        this.f11186c.w1();
    }

    public long d(e4.f fVar, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        boolean zL1;
        int i15;
        int i16;
        int i17;
        long j6;
        int i18;
        b bVar = this;
        InterfaceC0152b interfaceC0152bN1 = fVar.N1();
        int size = fVar.V0.size();
        int iY = fVar.Y();
        int iZ = fVar.z();
        boolean zB = e4.k.b(i6, 128);
        boolean z5 = zB || e4.k.b(i6, 64);
        if (z5) {
            for (int i19 = 0; i19 < size; i19++) {
                e4.e eVar = fVar.V0.get(i19);
                e4.e.b bVarC = eVar.C();
                e4.e.b bVar2 = e4.e.b.MATCH_CONSTRAINT;
                boolean z6 = (bVarC == bVar2) && (eVar.V() == bVar2) && eVar.x() > 0.0f;
                if ((eVar.k0() && z6) || ((eVar.m0() && z6) || (eVar instanceof e4.m) || eVar.k0() || eVar.m0())) {
                    z5 = false;
                    break;
                }
            }
        }
        if (z5) {
            boolean z7 = b4.d.f8255r;
        }
        boolean z8 = z5 & ((i9 == 1073741824 && i11 == 1073741824) || zB);
        int i20 = 2;
        if (z8) {
            int iMin = Math.min(fVar.I(), i10);
            int iMin2 = Math.min(fVar.H(), i12);
            if (i9 == 1073741824 && fVar.Y() != iMin) {
                fVar.o1(iMin);
                fVar.R1();
            }
            if (i11 == 1073741824 && fVar.z() != iMin2) {
                fVar.P0(iMin2);
                fVar.R1();
            }
            if (i9 == 1073741824 && i11 == 1073741824) {
                zL1 = fVar.J1(zB);
                i15 = 2;
            } else {
                boolean zK1 = fVar.K1(zB);
                if (i9 == 1073741824) {
                    zK1 &= fVar.L1(zB, 0);
                    i15 = 1;
                } else {
                    i15 = 0;
                }
                if (i11 == 1073741824) {
                    zL1 = fVar.L1(zB, 1) & zK1;
                    i15++;
                } else {
                    zL1 = zK1;
                }
            }
            if (zL1) {
                fVar.t1(i9 == 1073741824, i11 == 1073741824);
            }
        } else {
            zL1 = false;
            i15 = 0;
        }
        long j7 = 0;
        if (zL1 && i15 == 2) {
            return 0L;
        }
        int iO1 = fVar.O1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = bVar.f11184a.size();
        if (size > 0) {
            bVar.c(fVar, "First pass", 0, iY, iZ);
            i16 = iY;
            i17 = iZ;
        } else {
            i16 = iY;
            i17 = iZ;
        }
        if (size2 > 0) {
            e4.e.b bVarC2 = fVar.C();
            e4.e.b bVar3 = e4.e.b.WRAP_CONTENT;
            boolean z9 = bVarC2 == bVar3;
            boolean z10 = fVar.V() == bVar3;
            int iMax = Math.max(fVar.Y(), bVar.f11186c.K());
            int iMax2 = Math.max(fVar.z(), bVar.f11186c.J());
            int i21 = 0;
            boolean zJ1 = false;
            while (i21 < size2) {
                long j8 = j7;
                e4.e eVar2 = bVar.f11184a.get(i21);
                if (eVar2 instanceof e4.m) {
                    int iY2 = eVar2.Y();
                    int iZ2 = eVar2.z();
                    boolean zA = zJ1 | bVar.a(interfaceC0152bN1, eVar2, a.f11188l);
                    int iY3 = eVar2.Y();
                    int iZ3 = eVar2.z();
                    if (iY3 != iY2) {
                        eVar2.o1(iY3);
                        if (z9 && eVar2.O() > iMax) {
                            iMax = Math.max(iMax, eVar2.O() + eVar2.q(e4.d.b.RIGHT).f());
                        }
                        zA = true;
                    }
                    if (iZ3 != iZ2) {
                        eVar2.P0(iZ3);
                        if (z10 && eVar2.t() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar2.t() + eVar2.q(e4.d.b.BOTTOM).f());
                        }
                        zA = true;
                    }
                    zJ1 = zA | ((e4.m) eVar2).J1();
                }
                i21++;
                i16 = i16;
                j7 = j8;
                z8 = z8;
                i20 = 2;
            }
            int i22 = i16;
            boolean z11 = z8;
            j6 = j7;
            int i23 = i20;
            int i24 = 0;
            while (i24 < i23) {
                int i25 = 0;
                while (i25 < size2) {
                    e4.e eVar3 = bVar.f11184a.get(i25);
                    if (((eVar3 instanceof e4.i) && !(eVar3 instanceof e4.m)) || (eVar3 instanceof e4.h) || eVar3.X() == 8 || ((z11 && eVar3.f10977e.f11259e.f11220j && eVar3.f10979f.f11259e.f11220j) || (eVar3 instanceof e4.m))) {
                        i18 = i24;
                    } else {
                        int iY4 = eVar3.Y();
                        int iZ4 = eVar3.z();
                        int iR = eVar3.r();
                        int i26 = a.f11188l;
                        if (i24 == 1) {
                            i26 = a.f11189m;
                        }
                        boolean zA2 = zJ1 | bVar.a(interfaceC0152bN1, eVar3, i26);
                        int iY5 = eVar3.Y();
                        i18 = i24;
                        int iZ5 = eVar3.z();
                        if (iY5 != iY4) {
                            eVar3.o1(iY5);
                            if (z9 && eVar3.O() > iMax) {
                                iMax = Math.max(iMax, eVar3.O() + eVar3.q(e4.d.b.RIGHT).f());
                            }
                            zA2 = true;
                        }
                        if (iZ5 != iZ4) {
                            eVar3.P0(iZ5);
                            if (z10 && eVar3.t() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar3.t() + eVar3.q(e4.d.b.BOTTOM).f());
                            }
                            zA2 = true;
                        }
                        zJ1 = (!eVar3.b0() || iR == eVar3.r()) ? zA2 : true;
                    }
                    i25++;
                    bVar = this;
                    i24 = i18;
                }
                int i27 = i24;
                if (!zJ1) {
                    break;
                }
                i24 = i27 + 1;
                c(fVar, "intermediate pass", i24, i22, i17);
                i23 = 2;
                zJ1 = false;
                bVar = this;
            }
        } else {
            j6 = 0;
        }
        fVar.b2(iO1);
        return j6;
    }

    public void e(e4.f fVar) {
        this.f11184a.clear();
        int size = fVar.V0.size();
        for (int i6 = 0; i6 < size; i6++) {
            e4.e eVar = fVar.V0.get(i6);
            e4.e.b bVarC = eVar.C();
            e4.e.b bVar = e4.e.b.MATCH_CONSTRAINT;
            if (bVarC == bVar || eVar.V() == bVar) {
                this.f11184a.add(eVar);
            }
        }
        fVar.R1();
    }
}
