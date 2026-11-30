package a4;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class g extends m {
    private e[] H1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private int f500k1 = -1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private int f501l1 = -1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private int f502m1 = -1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private int f503n1 = -1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private int f504o1 = -1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f505p1 = -1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private float f506q1 = 0.5f;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private float f507r1 = 0.5f;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private float f508s1 = 0.5f;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private float f509t1 = 0.5f;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private float f510u1 = 0.5f;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private float f511v1 = 0.5f;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private int f512w1 = 0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f513x1 = 0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f514y1 = 2;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private int f515z1 = 2;
    private int A1 = 0;
    private int B1 = -1;
    private int C1 = 0;
    private ArrayList<a> D1 = new ArrayList<>();
    private e[] E1 = null;
    private e[] F1 = null;
    private int[] G1 = null;
    private int I1 = 0;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f516a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f521f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f522g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f523h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f524i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f525j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f526k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f532q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f517b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f518c = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f527l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f528m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f529n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f530o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f531p = 0;

        public a(int i6, d dVar, d dVar2, d dVar3, d dVar4, int i7) {
            this.f523h = 0;
            this.f524i = 0;
            this.f525j = 0;
            this.f526k = 0;
            this.f532q = 0;
            this.f516a = i6;
            this.f519d = dVar;
            this.f520e = dVar2;
            this.f521f = dVar3;
            this.f522g = dVar4;
            this.f523h = g.this.D1();
            this.f524i = g.this.F1();
            this.f525j = g.this.E1();
            this.f526k = g.this.C1();
            this.f532q = i7;
        }

        private void h() {
            this.f527l = 0;
            this.f528m = 0;
            this.f517b = null;
            this.f518c = 0;
            int i6 = this.f530o;
            for (int i7 = 0; i7 < i6 && this.f529n + i7 < g.this.I1; i7++) {
                e eVar = g.this.H1[this.f529n + i7];
                if (this.f516a == 0) {
                    int iY = eVar.Y();
                    int i8 = g.this.f512w1;
                    if (eVar.X() == 8) {
                        i8 = 0;
                    }
                    this.f527l += iY + i8;
                    int iO2 = g.this.o2(eVar, this.f532q);
                    if (this.f517b == null || this.f518c < iO2) {
                        this.f517b = eVar;
                        this.f518c = iO2;
                        this.f528m = iO2;
                    }
                } else {
                    int iP2 = g.this.p2(eVar, this.f532q);
                    int iO3 = g.this.o2(eVar, this.f532q);
                    int i9 = g.this.f513x1;
                    if (eVar.X() == 8) {
                        i9 = 0;
                    }
                    this.f528m += iO3 + i9;
                    if (this.f517b == null || this.f518c < iP2) {
                        this.f517b = eVar;
                        this.f518c = iP2;
                        this.f527l = iP2;
                    }
                }
            }
        }

        public void b(e eVar) {
            if (this.f516a == 0) {
                int iP2 = g.this.p2(eVar, this.f532q);
                if (eVar.C() == e.b.MATCH_CONSTRAINT) {
                    this.f531p++;
                    iP2 = 0;
                }
                this.f527l += iP2 + (eVar.X() != 8 ? g.this.f512w1 : 0);
                int iO2 = g.this.o2(eVar, this.f532q);
                if (this.f517b == null || this.f518c < iO2) {
                    this.f517b = eVar;
                    this.f518c = iO2;
                    this.f528m = iO2;
                }
            } else {
                int iP3 = g.this.p2(eVar, this.f532q);
                int iO3 = g.this.o2(eVar, this.f532q);
                if (eVar.V() == e.b.MATCH_CONSTRAINT) {
                    this.f531p++;
                    iO3 = 0;
                }
                this.f528m += iO3 + (eVar.X() != 8 ? g.this.f513x1 : 0);
                if (this.f517b == null || this.f518c < iP3) {
                    this.f517b = eVar;
                    this.f518c = iP3;
                    this.f527l = iP3;
                }
            }
            this.f530o++;
        }

        public void c() {
            this.f518c = 0;
            this.f517b = null;
            this.f527l = 0;
            this.f528m = 0;
            this.f529n = 0;
            this.f530o = 0;
            this.f531p = 0;
        }

        public void d(boolean z6, int i6, boolean z7) {
            e eVar;
            int i7;
            char c7;
            float f6;
            float f7;
            int i8 = this.f530o;
            for (int i9 = 0; i9 < i8 && this.f529n + i9 < g.this.I1; i9++) {
                e eVar2 = g.this.H1[this.f529n + i9];
                if (eVar2 != null) {
                    eVar2.x0();
                }
            }
            if (i8 == 0 || this.f517b == null) {
                return;
            }
            boolean z8 = z7 && i6 == 0;
            int i10 = -1;
            int i11 = -1;
            for (int i12 = 0; i12 < i8; i12++) {
                int i13 = z6 ? (i8 - 1) - i12 : i12;
                if (this.f529n + i13 >= g.this.I1) {
                    break;
                }
                e eVar3 = g.this.H1[this.f529n + i13];
                if (eVar3 != null && eVar3.X() == 0) {
                    if (i10 == -1) {
                        i10 = i12;
                    }
                    i11 = i12;
                }
            }
            e eVar4 = null;
            if (this.f516a != 0) {
                e eVar5 = this.f517b;
                eVar5.R0(g.this.f500k1);
                int i14 = this.f523h;
                if (i6 > 0) {
                    i14 += g.this.f512w1;
                }
                if (z6) {
                    eVar5.S.a(this.f521f, i14);
                    if (z7) {
                        eVar5.Q.a(this.f519d, this.f525j);
                    }
                    if (i6 > 0) {
                        this.f521f.f413d.Q.a(eVar5.S, 0);
                    }
                } else {
                    eVar5.Q.a(this.f519d, i14);
                    if (z7) {
                        eVar5.S.a(this.f521f, this.f525j);
                    }
                    if (i6 > 0) {
                        this.f519d.f413d.S.a(eVar5.Q, 0);
                    }
                }
                for (int i15 = 0; i15 < i8 && this.f529n + i15 < g.this.I1; i15++) {
                    e eVar6 = g.this.H1[this.f529n + i15];
                    if (eVar6 != null) {
                        if (i15 == 0) {
                            eVar6.l(eVar6.R, this.f520e, this.f524i);
                            int i16 = g.this.f501l1;
                            float f8 = g.this.f507r1;
                            if (this.f529n == 0 && g.this.f503n1 != -1) {
                                i16 = g.this.f503n1;
                                f8 = g.this.f509t1;
                            } else if (z7 && g.this.f505p1 != -1) {
                                i16 = g.this.f505p1;
                                f8 = g.this.f511v1;
                            }
                            eVar6.i1(i16);
                            eVar6.h1(f8);
                        }
                        if (i15 == i8 - 1) {
                            eVar6.l(eVar6.T, this.f522g, this.f526k);
                        }
                        if (eVar4 != null) {
                            eVar6.R.a(eVar4.T, g.this.f513x1);
                            if (i15 == i10) {
                                eVar6.R.u(this.f524i);
                            }
                            eVar4.T.a(eVar6.R, 0);
                            if (i15 == i11 + 1) {
                                eVar4.T.u(this.f526k);
                            }
                        }
                        if (eVar6 != eVar5) {
                            if (z6) {
                                int i17 = g.this.f514y1;
                                if (i17 == 0) {
                                    eVar6.S.a(eVar5.S, 0);
                                } else if (i17 == 1) {
                                    eVar6.Q.a(eVar5.Q, 0);
                                } else if (i17 == 2) {
                                    eVar6.Q.a(eVar5.Q, 0);
                                    eVar6.S.a(eVar5.S, 0);
                                }
                            } else {
                                int i18 = g.this.f514y1;
                                if (i18 == 0) {
                                    eVar6.Q.a(eVar5.Q, 0);
                                } else if (i18 == 1) {
                                    eVar6.S.a(eVar5.S, 0);
                                } else if (i18 == 2) {
                                    if (z8) {
                                        eVar6.Q.a(this.f519d, this.f523h);
                                        eVar6.S.a(this.f521f, this.f525j);
                                    } else {
                                        eVar6.Q.a(eVar5.Q, 0);
                                        eVar6.S.a(eVar5.S, 0);
                                    }
                                }
                            }
                        }
                        eVar4 = eVar6;
                    }
                }
                return;
            }
            e eVar7 = this.f517b;
            eVar7.i1(g.this.f501l1);
            int i19 = this.f524i;
            if (i6 > 0) {
                i19 += g.this.f513x1;
            }
            eVar7.R.a(this.f520e, i19);
            if (z7) {
                eVar7.T.a(this.f522g, this.f526k);
            }
            if (i6 > 0) {
                this.f520e.f413d.T.a(eVar7.R, 0);
            }
            char c8 = 3;
            if (g.this.f515z1 != 3 || eVar7.b0()) {
                eVar = eVar7;
                break;
            }
            int i20 = 0;
            while (true) {
                if (i20 < i8) {
                    int i21 = z6 ? (i8 - 1) - i20 : i20;
                    if (this.f529n + i21 < g.this.I1) {
                        eVar = g.this.H1[this.f529n + i21];
                        if (eVar.b0()) {
                            break;
                        } else {
                            i20++;
                        }
                    }
                }
                eVar = eVar7;
                break;
            }
            int i22 = 0;
            while (i22 < i8) {
                int i23 = z6 ? (i8 - 1) - i22 : i22;
                if (this.f529n + i23 >= g.this.I1) {
                    return;
                }
                e eVar8 = g.this.H1[this.f529n + i23];
                if (eVar8 == null) {
                    eVar8 = eVar4;
                    c7 = c8;
                } else {
                    if (i22 == 0) {
                        i7 = 1;
                        eVar8.l(eVar8.Q, this.f519d, this.f523h);
                    } else {
                        i7 = 1;
                    }
                    if (i23 == 0) {
                        int i24 = g.this.f500k1;
                        float f9 = g.this.f506q1;
                        if (z6) {
                            f9 = 1.0f - f9;
                        }
                        if (this.f529n == 0 && g.this.f502m1 != -1) {
                            i24 = g.this.f502m1;
                            if (z6) {
                                f7 = g.this.f508s1;
                                f6 = 1.0f - f7;
                            } else {
                                f6 = g.this.f508s1;
                            }
                            f9 = f6;
                        } else if (z7 && g.this.f504o1 != -1) {
                            i24 = g.this.f504o1;
                            if (z6) {
                                f7 = g.this.f510u1;
                                f6 = 1.0f - f7;
                            } else {
                                f6 = g.this.f510u1;
                            }
                            f9 = f6;
                        }
                        eVar8.R0(i24);
                        eVar8.Q0(f9);
                    }
                    if (i22 == i8 - 1) {
                        eVar8.l(eVar8.S, this.f521f, this.f525j);
                    }
                    if (eVar4 != null) {
                        eVar8.Q.a(eVar4.S, g.this.f512w1);
                        if (i22 == i10) {
                            eVar8.Q.u(this.f523h);
                        }
                        eVar4.S.a(eVar8.Q, 0);
                        if (i22 == i11 + 1) {
                            eVar4.S.u(this.f525j);
                        }
                    }
                    if (eVar8 != eVar7) {
                        c7 = 3;
                        if (g.this.f515z1 == 3 && eVar.b0() && eVar8 != eVar && eVar8.b0()) {
                            eVar8.U.a(eVar.U, 0);
                        } else {
                            int i25 = g.this.f515z1;
                            if (i25 == 0) {
                                eVar8.R.a(eVar7.R, 0);
                            } else if (i25 == i7) {
                                eVar8.T.a(eVar7.T, 0);
                            } else if (z8) {
                                eVar8.R.a(this.f520e, this.f524i);
                                eVar8.T.a(this.f522g, this.f526k);
                            } else {
                                eVar8.R.a(eVar7.R, 0);
                                eVar8.T.a(eVar7.T, 0);
                            }
                        }
                    } else {
                        c7 = 3;
                    }
                }
                i22++;
                c8 = c7;
                eVar4 = eVar8;
            }
        }

        public int e() {
            return this.f516a == 1 ? this.f528m - g.this.f513x1 : this.f528m;
        }

        public int f() {
            return this.f516a == 0 ? this.f527l - g.this.f512w1 : this.f527l;
        }

        public void g(int i6) {
            int i7 = this.f531p;
            if (i7 == 0) {
                return;
            }
            int i8 = this.f530o;
            int i9 = i6 / i7;
            for (int i10 = 0; i10 < i8 && this.f529n + i10 < g.this.I1; i10++) {
                e eVar = g.this.H1[this.f529n + i10];
                if (this.f516a == 0) {
                    if (eVar != null && eVar.C() == e.b.MATCH_CONSTRAINT && eVar.f464w == 0) {
                        g.this.H1(eVar, e.b.FIXED, i9, eVar.V(), eVar.z());
                    }
                } else if (eVar != null && eVar.V() == e.b.MATCH_CONSTRAINT && eVar.f466x == 0) {
                    int i11 = i9;
                    g.this.H1(eVar, eVar.C(), eVar.Y(), e.b.FIXED, i11);
                    i9 = i11;
                }
            }
            h();
        }

        public void i(int i6) {
            this.f529n = i6;
        }

        public void j(int i6, d dVar, d dVar2, d dVar3, d dVar4, int i7, int i8, int i9, int i10, int i11) {
            this.f516a = i6;
            this.f519d = dVar;
            this.f520e = dVar2;
            this.f521f = dVar3;
            this.f522g = dVar4;
            this.f523h = i7;
            this.f524i = i8;
            this.f525j = i9;
            this.f526k = i10;
            this.f532q = i11;
        }
    }

    private void n2(boolean z6) {
        e eVar;
        float f6;
        int i6;
        if (this.G1 == null || this.F1 == null || this.E1 == null) {
            return;
        }
        for (int i7 = 0; i7 < this.I1; i7++) {
            this.H1[i7].x0();
        }
        int[] iArr = this.G1;
        int i8 = iArr[0];
        int i9 = iArr[1];
        float f7 = this.f506q1;
        e eVar2 = null;
        int i10 = 0;
        while (i10 < i8) {
            if (z6) {
                i6 = (i8 - i10) - 1;
                f6 = 1.0f - this.f506q1;
            } else {
                f6 = f7;
                i6 = i10;
            }
            e eVar3 = this.F1[i6];
            if (eVar3 != null && eVar3.X() != 8) {
                if (i10 == 0) {
                    eVar3.l(eVar3.Q, this.Q, D1());
                    eVar3.R0(this.f500k1);
                    eVar3.Q0(f6);
                }
                if (i10 == i8 - 1) {
                    eVar3.l(eVar3.S, this.S, E1());
                }
                if (i10 > 0 && eVar2 != null) {
                    eVar3.l(eVar3.Q, eVar2.S, this.f512w1);
                    eVar2.l(eVar2.S, eVar3.Q, 0);
                }
                eVar2 = eVar3;
            }
            i10++;
            f7 = f6;
        }
        for (int i11 = 0; i11 < i9; i11++) {
            e eVar4 = this.E1[i11];
            if (eVar4 != null && eVar4.X() != 8) {
                if (i11 == 0) {
                    eVar4.l(eVar4.R, this.R, F1());
                    eVar4.i1(this.f501l1);
                    eVar4.h1(this.f507r1);
                }
                if (i11 == i9 - 1) {
                    eVar4.l(eVar4.T, this.T, C1());
                }
                if (i11 > 0 && eVar2 != null) {
                    eVar4.l(eVar4.R, eVar2.T, this.f513x1);
                    eVar2.l(eVar2.T, eVar4.R, 0);
                }
                eVar2 = eVar4;
            }
        }
        for (int i12 = 0; i12 < i8; i12++) {
            for (int i13 = 0; i13 < i9; i13++) {
                int i14 = (i13 * i8) + i12;
                if (this.C1 == 1) {
                    i14 = (i12 * i9) + i13;
                }
                e[] eVarArr = this.H1;
                if (i14 < eVarArr.length && (eVar = eVarArr[i14]) != null && eVar.X() != 8) {
                    e eVar5 = this.F1[i12];
                    e eVar6 = this.E1[i13];
                    if (eVar != eVar5) {
                        eVar.l(eVar.Q, eVar5.Q, 0);
                        eVar.l(eVar.S, eVar5.S, 0);
                    }
                    if (eVar != eVar6) {
                        eVar.l(eVar.R, eVar6.R, 0);
                        eVar.l(eVar.T, eVar6.T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int o2(e eVar, int i6) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.V() == e.b.MATCH_CONSTRAINT) {
            int i7 = eVar.f466x;
            if (i7 == 0) {
                return 0;
            }
            if (i7 == 2) {
                int i8 = (int) (eVar.E * i6);
                if (i8 != eVar.z()) {
                    eVar.c1(true);
                    H1(eVar, eVar.C(), eVar.Y(), e.b.FIXED, i8);
                }
                return i8;
            }
            eVar2 = eVar;
            if (i7 == 1) {
                return eVar2.z();
            }
            if (i7 == 3) {
                return (int) ((eVar2.Y() * eVar2.f431f0) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int p2(e eVar, int i6) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.C() == e.b.MATCH_CONSTRAINT) {
            int i7 = eVar.f464w;
            if (i7 == 0) {
                return 0;
            }
            if (i7 == 2) {
                int i8 = (int) (eVar.B * i6);
                if (i8 != eVar.Y()) {
                    eVar.c1(true);
                    H1(eVar, e.b.FIXED, i8, eVar.V(), eVar.z());
                }
                return i8;
            }
            eVar2 = eVar;
            if (i7 == 1) {
                return eVar2.Y();
            }
            if (i7 == 3) {
                return (int) ((eVar2.z() * eVar2.f431f0) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.Y();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void q2(a4.e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.g.q2(a4.e[], int, int, int, int[]):void");
    }

    private void r2(e[] eVarArr, int i6, int i7, int i8, int[] iArr) {
        int i9;
        g gVar;
        int i10;
        d dVar;
        int i11;
        g gVar2 = this;
        if (i6 == 0) {
            return;
        }
        gVar2.D1.clear();
        int i12 = i8;
        a aVar = gVar2.new a(i7, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i12);
        gVar2.D1.add(aVar);
        if (i7 == 0) {
            i9 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i14 < i6) {
                e eVar = eVarArr[i14];
                int iP2 = gVar2.p2(eVar, i12);
                if (eVar.C() == e.b.MATCH_CONSTRAINT) {
                    i9++;
                }
                int i15 = i9;
                boolean z6 = (i13 == i12 || (gVar2.f512w1 + i13) + iP2 > i12) && aVar.f517b != null;
                if (!z6 && i14 > 0 && (i11 = gVar2.B1) > 0 && i14 % i11 == 0) {
                    z6 = true;
                }
                if (z6) {
                    aVar = gVar2.new a(i7, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i12);
                    aVar.i(i14);
                    gVar2.D1.add(aVar);
                } else {
                    if (i14 > 0) {
                        i13 += gVar2.f512w1 + iP2;
                    }
                    aVar.b(eVar);
                    i14++;
                    i9 = i15;
                }
                i13 = iP2;
                aVar.b(eVar);
                i14++;
                i9 = i15;
            }
        } else {
            i9 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i17 < i6) {
                e eVar2 = eVarArr[i17];
                int iO2 = gVar2.o2(eVar2, i12);
                if (eVar2.V() == e.b.MATCH_CONSTRAINT) {
                    i9++;
                }
                int i18 = i9;
                boolean z7 = (i16 == i12 || (gVar2.f513x1 + i16) + iO2 > i12) && aVar.f517b != null;
                if (!z7 && i17 > 0 && (i10 = gVar2.B1) > 0 && i17 % i10 == 0) {
                    z7 = true;
                }
                if (z7) {
                    aVar = gVar2.new a(i7, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i12);
                    gVar = gVar2;
                    aVar.i(i17);
                    gVar.D1.add(aVar);
                } else {
                    gVar = gVar2;
                    if (i17 > 0) {
                        i16 += gVar.f513x1 + iO2;
                    }
                    aVar.b(eVar2);
                    i17++;
                    i12 = i8;
                    i9 = i18;
                    gVar2 = gVar;
                }
                i16 = iO2;
                aVar.b(eVar2);
                i17++;
                i12 = i8;
                i9 = i18;
                gVar2 = gVar;
            }
        }
        g gVar3 = gVar2;
        int size = gVar3.D1.size();
        d dVar2 = gVar3.Q;
        d dVar3 = gVar3.R;
        d dVar4 = gVar3.S;
        d dVar5 = gVar3.T;
        int iD1 = gVar3.D1();
        int iF1 = gVar3.F1();
        int iE1 = gVar3.E1();
        int iC1 = gVar3.C1();
        e.b bVarC = gVar3.C();
        e.b bVar = e.b.WRAP_CONTENT;
        boolean z8 = bVarC == bVar || gVar3.V() == bVar;
        if (i9 > 0 && z8) {
            for (int i19 = 0; i19 < size; i19++) {
                a aVar2 = gVar3.D1.get(i19);
                if (i7 == 0) {
                    aVar2.g(i8 - aVar2.f());
                } else {
                    aVar2.g(i8 - aVar2.e());
                }
            }
        }
        d dVar6 = dVar2;
        int iC2 = iC1;
        int i20 = 0;
        int iE2 = iE1;
        int i21 = iF1;
        int i22 = iD1;
        d dVar7 = dVar5;
        d dVar8 = dVar4;
        d dVar9 = dVar3;
        int i23 = 0;
        for (int i24 = 0; i24 < size; i24++) {
            a aVar3 = gVar3.D1.get(i24);
            if (i7 == 0) {
                if (i24 < size - 1) {
                    dVar7 = gVar3.D1.get(i24 + 1).f517b.R;
                    iC2 = 0;
                } else {
                    dVar7 = gVar3.T;
                    iC2 = gVar3.C1();
                }
                d dVar10 = aVar3.f517b.T;
                int i25 = i23;
                aVar3.j(i7, dVar6, dVar9, dVar8, dVar7, i22, i21, iE2, iC2, i8);
                int iMax = Math.max(i20, aVar3.f());
                int iE = aVar3.e() + i25;
                if (i24 > 0) {
                    iE += gVar3.f513x1;
                }
                i23 = iE;
                i20 = iMax;
                dVar9 = dVar10;
                i21 = 0;
            } else {
                int i26 = i20;
                int i27 = i23;
                if (i24 < size - 1) {
                    dVar = gVar3.D1.get(i24 + 1).f517b.Q;
                    iE2 = 0;
                } else {
                    dVar = gVar3.S;
                    iE2 = gVar3.E1();
                }
                dVar8 = dVar;
                d dVar11 = aVar3.f517b.S;
                aVar3.j(i7, dVar6, dVar9, dVar8, dVar7, i22, i21, iE2, iC2, i8);
                int iF = aVar3.f() + i26;
                int iMax2 = Math.max(i27, aVar3.e());
                if (i24 > 0) {
                    iF += gVar3.f512w1;
                }
                int i28 = iF;
                i23 = iMax2;
                i20 = i28;
                i22 = 0;
                dVar6 = dVar11;
            }
        }
        iArr[0] = i20;
        iArr[1] = i23;
    }

    private void s2(e[] eVarArr, int i6, int i7, int i8, int[] iArr) {
        int i9;
        g gVar;
        int i10;
        d dVar;
        int i11;
        g gVar2 = this;
        if (i6 == 0) {
            return;
        }
        gVar2.D1.clear();
        int i12 = i8;
        a aVar = gVar2.new a(i7, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i12);
        gVar2.D1.add(aVar);
        boolean z6 = true;
        if (i7 == 0) {
            int i13 = 0;
            i9 = 0;
            int i14 = 0;
            int i15 = 0;
            while (i15 < i6) {
                int i16 = i13 + 1;
                e eVar = eVarArr[i15];
                int iP2 = gVar2.p2(eVar, i12);
                if (eVar.C() == e.b.MATCH_CONSTRAINT) {
                    i9++;
                }
                int i17 = i9;
                boolean z7 = (i14 == i12 || (gVar2.f512w1 + i14) + iP2 > i12) && aVar.f517b != null;
                if (!z7 && i15 > 0 && (i11 = gVar2.B1) > 0 && i16 > i11) {
                    z7 = true;
                }
                if (z7) {
                    aVar = gVar2.new a(i7, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i12);
                    aVar.i(i15);
                    gVar2.D1.add(aVar);
                    i13 = i16;
                    i14 = iP2;
                } else {
                    i14 = i15 > 0 ? i14 + gVar2.f512w1 + iP2 : iP2;
                    i13 = 0;
                }
                aVar.b(eVar);
                i15++;
                i9 = i17;
            }
        } else {
            int i18 = 0;
            i9 = 0;
            int i19 = 0;
            while (i19 < i6) {
                e eVar2 = eVarArr[i19];
                int iO2 = gVar2.o2(eVar2, i12);
                if (eVar2.V() == e.b.MATCH_CONSTRAINT) {
                    i9++;
                }
                int i20 = i9;
                boolean z8 = (i18 == i12 || (gVar2.f513x1 + i18) + iO2 > i12) && aVar.f517b != null;
                if (!z8 && i19 > 0 && (i10 = gVar2.B1) > 0 && i10 < 0) {
                    z8 = true;
                }
                if (z8) {
                    aVar = gVar2.new a(i7, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i12);
                    gVar = gVar2;
                    aVar.i(i19);
                    gVar.D1.add(aVar);
                } else {
                    gVar = gVar2;
                    if (i19 > 0) {
                        i18 += gVar.f513x1 + iO2;
                    }
                    aVar.b(eVar2);
                    i19++;
                    i12 = i8;
                    i9 = i20;
                    gVar2 = gVar;
                }
                i18 = iO2;
                aVar.b(eVar2);
                i19++;
                i12 = i8;
                i9 = i20;
                gVar2 = gVar;
            }
        }
        g gVar3 = gVar2;
        int size = gVar3.D1.size();
        d dVar2 = gVar3.Q;
        d dVar3 = gVar3.R;
        d dVar4 = gVar3.S;
        d dVar5 = gVar3.T;
        int iD1 = gVar3.D1();
        int iF1 = gVar3.F1();
        int iE1 = gVar3.E1();
        int iC1 = gVar3.C1();
        e.b bVarC = gVar3.C();
        e.b bVar = e.b.WRAP_CONTENT;
        boolean z9 = bVarC == bVar || gVar3.V() == bVar;
        if (i9 > 0 && z9) {
            for (int i21 = 0; i21 < size; i21++) {
                a aVar2 = gVar3.D1.get(i21);
                if (i7 == 0) {
                    aVar2.g(i8 - aVar2.f());
                } else {
                    aVar2.g(i8 - aVar2.e());
                }
            }
        }
        d dVar6 = dVar3;
        int iC2 = iC1;
        int i22 = 0;
        int i23 = 0;
        int iE2 = iE1;
        int i24 = iF1;
        int i25 = iD1;
        d dVar7 = dVar5;
        d dVar8 = dVar4;
        d dVar9 = dVar2;
        int i26 = 0;
        while (i23 < size) {
            a aVar3 = gVar3.D1.get(i23);
            if (i7 == 0) {
                if (i23 < size - 1) {
                    dVar7 = gVar3.D1.get(i23 + 1).f517b.R;
                    iC2 = 0;
                } else {
                    dVar7 = gVar3.T;
                    iC2 = gVar3.C1();
                }
                d dVar10 = aVar3.f517b.T;
                int i27 = i22;
                aVar3.j(i7, dVar9, dVar6, dVar8, dVar7, i25, i24, iE2, iC2, i8);
                int iMax = Math.max(i26, aVar3.f());
                int iE = aVar3.e() + i27;
                if (i23 > 0) {
                    iE += gVar3.f513x1;
                }
                i22 = iE;
                i26 = iMax;
                dVar6 = dVar10;
                i24 = 0;
            } else {
                int i28 = i26;
                int i29 = i22;
                if (i23 < size - 1) {
                    dVar = gVar3.D1.get(i23 + 1).f517b.Q;
                    iE2 = 0;
                } else {
                    dVar = gVar3.S;
                    iE2 = gVar3.E1();
                }
                dVar8 = dVar;
                d dVar11 = aVar3.f517b.S;
                aVar3.j(i7, dVar9, dVar6, dVar8, dVar7, i25, i24, iE2, iC2, i8);
                int iF = aVar3.f() + i28;
                int iMax2 = Math.max(i29, aVar3.e());
                if (i23 > 0) {
                    iF += gVar3.f512w1;
                }
                int i30 = iF;
                i22 = iMax2;
                i26 = i30;
                i25 = 0;
                dVar9 = dVar11;
            }
            i23++;
            z6 = z6;
        }
        iArr[0] = i26;
        iArr[z6 ? 1 : 0] = i22;
    }

    private void t2(e[] eVarArr, int i6, int i7, int i8, int[] iArr) {
        a aVar;
        if (i6 == 0) {
            return;
        }
        if (this.D1.size() == 0) {
            aVar = new a(i7, this.Q, this.R, this.S, this.T, i8);
            this.D1.add(aVar);
        } else {
            a aVar2 = this.D1.get(0);
            aVar2.c();
            aVar2.j(i7, this.Q, this.R, this.S, this.T, D1(), F1(), E1(), C1(), i8);
            aVar = aVar2;
        }
        for (int i9 = 0; i9 < i6; i9++) {
            aVar.b(eVarArr[i9]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void A2(int i6) {
        this.f512w1 = i6;
    }

    public void B2(int i6) {
        this.f500k1 = i6;
    }

    public void C2(float f6) {
        this.f510u1 = f6;
    }

    public void D2(int i6) {
        this.f504o1 = i6;
    }

    public void E2(float f6) {
        this.f511v1 = f6;
    }

    public void F2(int i6) {
        this.f505p1 = i6;
    }

    @Override // a4.m
    public void G1(int i6, int i7, int i8, int i9) {
        int i10;
        e[] eVarArr;
        if (this.W0 > 0 && !I1()) {
            L1(0, 0);
            K1(false);
            return;
        }
        int iD1 = D1();
        int iE1 = E1();
        int iF1 = F1();
        int iC1 = C1();
        int[] iArr = new int[2];
        int i11 = (i7 - iD1) - iE1;
        int i12 = this.C1;
        if (i12 == 1) {
            i11 = (i9 - iF1) - iC1;
        }
        int i13 = i11;
        if (i12 == 0) {
            if (this.f500k1 == -1) {
                this.f500k1 = 0;
            }
            if (this.f501l1 == -1) {
                this.f501l1 = 0;
            }
        } else {
            if (this.f500k1 == -1) {
                this.f500k1 = 0;
            }
            if (this.f501l1 == -1) {
                this.f501l1 = 0;
            }
        }
        e[] eVarArr2 = this.V0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = this.W0;
            if (i14 >= i10) {
                break;
            }
            if (this.V0[i14].X() == 8) {
                i15++;
            }
            i14++;
        }
        if (i15 > 0) {
            e[] eVarArr3 = new e[i10 - i15];
            int i16 = 0;
            i10 = 0;
            while (i16 < this.W0) {
                e eVar = this.V0[i16];
                e[] eVarArr4 = eVarArr3;
                if (eVar.X() != 8) {
                    eVarArr4[i10] = eVar;
                    i10++;
                }
                i16++;
                eVarArr3 = eVarArr4;
            }
            eVarArr = eVarArr3;
        } else {
            eVarArr = eVarArr2;
        }
        int i17 = i10;
        this.H1 = eVarArr;
        this.I1 = i17;
        int i18 = this.A1;
        if (i18 == 0) {
            t2(eVarArr, i17, this.C1, i13, iArr);
        } else if (i18 == 1) {
            r2(eVarArr, i17, this.C1, i13, iArr);
        } else if (i18 == 2) {
            q2(eVarArr, i17, this.C1, i13, iArr);
        } else if (i18 == 3) {
            s2(eVarArr, i17, this.C1, i13, iArr);
        }
        int iMin = iArr[0] + iD1 + iE1;
        int iMin2 = iArr[1] + iF1 + iC1;
        if (i6 == 1073741824) {
            iMin = i7;
        } else if (i6 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i7);
        } else if (i6 != 0) {
            iMin = 0;
        }
        if (i8 == 1073741824) {
            iMin2 = i9;
        } else if (i8 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i9);
        } else if (i8 != 0) {
            iMin2 = 0;
        }
        L1(iMin, iMin2);
        o1(iMin);
        P0(iMin2);
        K1(this.W0 > 0);
    }

    public void G2(int i6) {
        this.B1 = i6;
    }

    public void H2(int i6) {
        this.C1 = i6;
    }

    public void I2(int i6) {
        this.f515z1 = i6;
    }

    public void J2(float f6) {
        this.f507r1 = f6;
    }

    public void K2(int i6) {
        this.f513x1 = i6;
    }

    public void L2(int i6) {
        this.f501l1 = i6;
    }

    public void M2(int i6) {
        this.A1 = i6;
    }

    @Override // a4.e
    public void g(x3.d dVar, boolean z6) {
        super.g(dVar, z6);
        boolean z7 = M() != null && ((f) M()).U1();
        int i6 = this.A1;
        if (i6 != 0) {
            if (i6 == 1) {
                int size = this.D1.size();
                int i7 = 0;
                while (i7 < size) {
                    this.D1.get(i7).d(z7, i7, i7 == size + (-1));
                    i7++;
                }
            } else if (i6 == 2) {
                n2(z7);
            } else if (i6 == 3) {
                int size2 = this.D1.size();
                int i8 = 0;
                while (i8 < size2) {
                    this.D1.get(i8).d(z7, i8, i8 == size2 + (-1));
                    i8++;
                }
            }
        } else if (this.D1.size() > 0) {
            this.D1.get(0).d(z7, 0, true);
        }
        K1(false);
    }

    @Override // a4.j, a4.e
    public void n(e eVar, HashMap<e, e> map) {
        super.n(eVar, map);
        g gVar = (g) eVar;
        this.f500k1 = gVar.f500k1;
        this.f501l1 = gVar.f501l1;
        this.f502m1 = gVar.f502m1;
        this.f503n1 = gVar.f503n1;
        this.f504o1 = gVar.f504o1;
        this.f505p1 = gVar.f505p1;
        this.f506q1 = gVar.f506q1;
        this.f507r1 = gVar.f507r1;
        this.f508s1 = gVar.f508s1;
        this.f509t1 = gVar.f509t1;
        this.f510u1 = gVar.f510u1;
        this.f511v1 = gVar.f511v1;
        this.f512w1 = gVar.f512w1;
        this.f513x1 = gVar.f513x1;
        this.f514y1 = gVar.f514y1;
        this.f515z1 = gVar.f515z1;
        this.A1 = gVar.A1;
        this.B1 = gVar.B1;
        this.C1 = gVar.C1;
    }

    public void u2(float f6) {
        this.f508s1 = f6;
    }

    public void v2(int i6) {
        this.f502m1 = i6;
    }

    public void w2(float f6) {
        this.f509t1 = f6;
    }

    public void x2(int i6) {
        this.f503n1 = i6;
    }

    public void y2(int i6) {
        this.f514y1 = i6;
    }

    public void z2(float f6) {
        this.f506q1 = f6;
    }
}
