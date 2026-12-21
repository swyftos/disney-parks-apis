package Y;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Direct.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b.a f13505a = new b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f13506b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f13507c = 0;

    private static boolean a(int i10, X.e eVar) {
        X.e.b bVar;
        X.e.b bVar2;
        X.e.b bVarY = eVar.y();
        X.e.b bVarR = eVar.R();
        X.f fVar = eVar.I() != null ? (X.f) eVar.I() : null;
        if (fVar != null) {
            fVar.y();
            X.e.b bVar3 = X.e.b.FIXED;
        }
        if (fVar != null) {
            fVar.R();
            X.e.b bVar4 = X.e.b.FIXED;
        }
        X.e.b bVar5 = X.e.b.FIXED;
        boolean z10 = bVarY == bVar5 || eVar.l0() || bVarY == X.e.b.WRAP_CONTENT || (bVarY == (bVar2 = X.e.b.MATCH_CONSTRAINT) && eVar.f12943w == 0 && eVar.f12906d0 == 0.0f && eVar.Y(0)) || (bVarY == bVar2 && eVar.f12943w == 1 && eVar.b0(0, eVar.U()));
        boolean z11 = bVarR == bVar5 || eVar.m0() || bVarR == X.e.b.WRAP_CONTENT || (bVarR == (bVar = X.e.b.MATCH_CONSTRAINT) && eVar.f12945x == 0 && eVar.f12906d0 == 0.0f && eVar.Y(1)) || (bVarR == bVar && eVar.f12945x == 1 && eVar.b0(1, eVar.v()));
        if (eVar.f12906d0 <= 0.0f || !(z10 || z11)) {
            return z10 && z11;
        }
        return true;
    }

    private static void b(int i10, X.e eVar, b.InterfaceC0151b interfaceC0151b, boolean z10) {
        X.d dVar;
        X.d dVar2;
        X.d dVar3;
        X.d dVar4;
        if (eVar.e0()) {
            return;
        }
        boolean z11 = true;
        f13506b++;
        if (!(eVar instanceof X.f) && eVar.k0()) {
            int i11 = i10 + 1;
            if (a(i11, eVar)) {
                X.f.O1(i11, eVar, interfaceC0151b, new b.a(), b.a.f13459k);
            }
        }
        X.d dVarM = eVar.m(X.d.b.LEFT);
        X.d dVarM2 = eVar.m(X.d.b.RIGHT);
        int iD = dVarM.d();
        int iD2 = dVarM2.d();
        if (dVarM.c() != null && dVarM.m()) {
            Iterator<X.d> it = dVarM.c().iterator();
            while (it.hasNext()) {
                X.d next = it.next();
                X.e eVar2 = next.f12845d;
                int i12 = i10 + 1;
                boolean zA = a(i12, eVar2);
                if (eVar2.k0() && zA) {
                    X.f.O1(i12, eVar2, interfaceC0151b, new b.a(), b.a.f13459k);
                }
                boolean z12 = ((next == eVar2.f12887O && (dVar4 = eVar2.f12889Q.f12847f) != null && dVar4.m()) || (next == eVar2.f12889Q && (dVar3 = eVar2.f12887O.f12847f) != null && dVar3.m())) ? z11 : false;
                X.e.b bVarY = eVar2.y();
                X.e.b bVar = X.e.b.MATCH_CONSTRAINT;
                if (bVarY != bVar || zA) {
                    if (!eVar2.k0()) {
                        X.d dVar5 = eVar2.f12887O;
                        if (next == dVar5 && eVar2.f12889Q.f12847f == null) {
                            int iE = dVar5.e() + iD;
                            eVar2.C0(iE, eVar2.U() + iE);
                            b(i12, eVar2, interfaceC0151b, z10);
                        } else {
                            X.d dVar6 = eVar2.f12889Q;
                            if (next == dVar6 && dVar5.f12847f == null) {
                                int iE2 = iD - dVar6.e();
                                eVar2.C0(iE2 - eVar2.U(), iE2);
                                b(i12, eVar2, interfaceC0151b, z10);
                            } else if (z12 && !eVar2.g0()) {
                                d(i12, interfaceC0151b, eVar2, z10);
                            }
                        }
                    }
                } else if (eVar2.y() == bVar && eVar2.f12863A >= 0 && eVar2.f12949z >= 0 && ((eVar2.T() == 8 || (eVar2.f12943w == 0 && eVar2.t() == 0.0f)) && !eVar2.g0() && !eVar2.j0() && z12 && !eVar2.g0())) {
                    e(i12, eVar, interfaceC0151b, eVar2, z10);
                }
                z11 = z11;
            }
        }
        boolean z13 = z11;
        if (eVar instanceof X.g) {
            return;
        }
        if (dVarM2.c() != null && dVarM2.m()) {
            Iterator<X.d> it2 = dVarM2.c().iterator();
            while (it2.hasNext()) {
                X.d next2 = it2.next();
                X.e eVar3 = next2.f12845d;
                int i13 = i10 + 1;
                boolean zA2 = a(i13, eVar3);
                if (eVar3.k0() && zA2) {
                    X.f.O1(i13, eVar3, interfaceC0151b, new b.a(), b.a.f13459k);
                }
                boolean z14 = ((next2 == eVar3.f12887O && (dVar2 = eVar3.f12889Q.f12847f) != null && dVar2.m()) || (next2 == eVar3.f12889Q && (dVar = eVar3.f12887O.f12847f) != null && dVar.m())) ? z13 : false;
                X.e.b bVarY2 = eVar3.y();
                X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
                if (bVarY2 != bVar2 || zA2) {
                    if (!eVar3.k0()) {
                        X.d dVar7 = eVar3.f12887O;
                        if (next2 == dVar7 && eVar3.f12889Q.f12847f == null) {
                            int iE3 = dVar7.e() + iD2;
                            eVar3.C0(iE3, eVar3.U() + iE3);
                            b(i13, eVar3, interfaceC0151b, z10);
                        } else {
                            X.d dVar8 = eVar3.f12889Q;
                            if (next2 == dVar8 && dVar7.f12847f == null) {
                                int iE4 = iD2 - dVar8.e();
                                eVar3.C0(iE4 - eVar3.U(), iE4);
                                b(i13, eVar3, interfaceC0151b, z10);
                            } else if (z14 && !eVar3.g0()) {
                                d(i13, interfaceC0151b, eVar3, z10);
                            }
                        }
                    }
                } else if (eVar3.y() == bVar2 && eVar3.f12863A >= 0 && eVar3.f12949z >= 0 && (eVar3.T() == 8 || (eVar3.f12943w == 0 && eVar3.t() == 0.0f))) {
                    if (!eVar3.g0() && !eVar3.j0() && z14 && !eVar3.g0()) {
                        e(i13, eVar, interfaceC0151b, eVar3, z10);
                    }
                }
            }
        }
        eVar.o0();
    }

    private static void c(int i10, X.a aVar, b.InterfaceC0151b interfaceC0151b, int i11, boolean z10) {
        if (aVar.q1()) {
            if (i11 == 0) {
                b(i10 + 1, aVar, interfaceC0151b, z10);
            } else {
                i(i10 + 1, aVar, interfaceC0151b);
            }
        }
    }

    private static void d(int i10, b.InterfaceC0151b interfaceC0151b, X.e eVar, boolean z10) {
        float fW = eVar.w();
        int iD = eVar.f12887O.f12847f.d();
        int iD2 = eVar.f12889Q.f12847f.d();
        int iE = eVar.f12887O.e() + iD;
        int iE2 = iD2 - eVar.f12889Q.e();
        if (iD == iD2) {
            fW = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iU = eVar.U();
        int i11 = (iD2 - iD) - iU;
        if (iD > iD2) {
            i11 = (iD - iD2) - iU;
        }
        int i12 = ((int) (i11 > 0 ? (fW * i11) + 0.5f : fW * i11)) + iD;
        int i13 = i12 + iU;
        if (iD > iD2) {
            i13 = i12 - iU;
        }
        eVar.C0(i12, i13);
        b(i10 + 1, eVar, interfaceC0151b, z10);
    }

    private static void e(int i10, X.e eVar, b.InterfaceC0151b interfaceC0151b, X.e eVar2, boolean z10) {
        float fW = eVar2.w();
        int iD = eVar2.f12887O.f12847f.d() + eVar2.f12887O.e();
        int iD2 = eVar2.f12889Q.f12847f.d() - eVar2.f12889Q.e();
        if (iD2 >= iD) {
            int iU = eVar2.U();
            if (eVar2.T() != 8) {
                int i11 = eVar2.f12943w;
                if (i11 == 2) {
                    iU = (int) (eVar2.w() * 0.5f * (eVar instanceof X.f ? eVar.U() : eVar.I().U()));
                } else if (i11 == 0) {
                    iU = iD2 - iD;
                }
                iU = Math.max(eVar2.f12949z, iU);
                int i12 = eVar2.f12863A;
                if (i12 > 0) {
                    iU = Math.min(i12, iU);
                }
            }
            int i13 = iD + ((int) ((fW * ((iD2 - iD) - iU)) + 0.5f));
            eVar2.C0(i13, iU + i13);
            b(i10 + 1, eVar2, interfaceC0151b, z10);
        }
    }

    private static void f(int i10, b.InterfaceC0151b interfaceC0151b, X.e eVar) {
        float fP = eVar.P();
        int iD = eVar.f12888P.f12847f.d();
        int iD2 = eVar.f12890R.f12847f.d();
        int iE = eVar.f12888P.e() + iD;
        int iE2 = iD2 - eVar.f12890R.e();
        if (iD == iD2) {
            fP = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iV = eVar.v();
        int i11 = (iD2 - iD) - iV;
        if (iD > iD2) {
            i11 = (iD - iD2) - iV;
        }
        int i12 = (int) (i11 > 0 ? (fP * i11) + 0.5f : fP * i11);
        int i13 = iD + i12;
        int i14 = i13 + iV;
        if (iD > iD2) {
            i13 = iD - i12;
            i14 = i13 - iV;
        }
        eVar.F0(i13, i14);
        i(i10 + 1, eVar, interfaceC0151b);
    }

    private static void g(int i10, X.e eVar, b.InterfaceC0151b interfaceC0151b, X.e eVar2) {
        float fP = eVar2.P();
        int iD = eVar2.f12888P.f12847f.d() + eVar2.f12888P.e();
        int iD2 = eVar2.f12890R.f12847f.d() - eVar2.f12890R.e();
        if (iD2 >= iD) {
            int iV = eVar2.v();
            if (eVar2.T() != 8) {
                int i11 = eVar2.f12945x;
                if (i11 == 2) {
                    iV = (int) (fP * 0.5f * (eVar instanceof X.f ? eVar.v() : eVar.I().v()));
                } else if (i11 == 0) {
                    iV = iD2 - iD;
                }
                iV = Math.max(eVar2.f12867C, iV);
                int i12 = eVar2.f12869D;
                if (i12 > 0) {
                    iV = Math.min(i12, iV);
                }
            }
            int i13 = iD + ((int) ((fP * ((iD2 - iD) - iV)) + 0.5f));
            eVar2.F0(i13, iV + i13);
            i(i10 + 1, eVar2, interfaceC0151b);
        }
    }

    public static void h(X.f fVar, b.InterfaceC0151b interfaceC0151b) {
        X.e.b bVarY = fVar.y();
        X.e.b bVarR = fVar.R();
        f13506b = 0;
        f13507c = 0;
        fVar.s0();
        ArrayList<X.e> arrayListO1 = fVar.o1();
        int size = arrayListO1.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayListO1.get(i10).s0();
        }
        boolean zL1 = fVar.L1();
        if (bVarY == X.e.b.FIXED) {
            fVar.C0(0, fVar.U());
        } else {
            fVar.D0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            X.e eVar = arrayListO1.get(i11);
            if (eVar instanceof X.g) {
                X.g gVar = (X.g) eVar;
                if (gVar.p1() == 1) {
                    if (gVar.q1() != -1) {
                        gVar.t1(gVar.q1());
                    } else if (gVar.r1() != -1 && fVar.l0()) {
                        gVar.t1(fVar.U() - gVar.r1());
                    } else if (fVar.l0()) {
                        gVar.t1((int) ((gVar.s1() * fVar.U()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((eVar instanceof X.a) && ((X.a) eVar).u1() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                X.e eVar2 = arrayListO1.get(i12);
                if (eVar2 instanceof X.g) {
                    X.g gVar2 = (X.g) eVar2;
                    if (gVar2.p1() == 1) {
                        b(0, gVar2, interfaceC0151b, zL1);
                    }
                }
            }
        }
        b(0, fVar, interfaceC0151b, zL1);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                X.e eVar3 = arrayListO1.get(i13);
                if (eVar3 instanceof X.a) {
                    X.a aVar = (X.a) eVar3;
                    if (aVar.u1() == 0) {
                        c(0, aVar, interfaceC0151b, 0, zL1);
                    }
                }
            }
        }
        if (bVarR == X.e.b.FIXED) {
            fVar.F0(0, fVar.v());
        } else {
            fVar.E0(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            X.e eVar4 = arrayListO1.get(i14);
            if (eVar4 instanceof X.g) {
                X.g gVar3 = (X.g) eVar4;
                if (gVar3.p1() == 0) {
                    if (gVar3.q1() != -1) {
                        gVar3.t1(gVar3.q1());
                    } else if (gVar3.r1() != -1 && fVar.m0()) {
                        gVar3.t1(fVar.v() - gVar3.r1());
                    } else if (fVar.m0()) {
                        gVar3.t1((int) ((gVar3.s1() * fVar.v()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((eVar4 instanceof X.a) && ((X.a) eVar4).u1() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                X.e eVar5 = arrayListO1.get(i15);
                if (eVar5 instanceof X.g) {
                    X.g gVar4 = (X.g) eVar5;
                    if (gVar4.p1() == 0) {
                        i(1, gVar4, interfaceC0151b);
                    }
                }
            }
        }
        i(0, fVar, interfaceC0151b);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                X.e eVar6 = arrayListO1.get(i16);
                if (eVar6 instanceof X.a) {
                    X.a aVar2 = (X.a) eVar6;
                    if (aVar2.u1() == 1) {
                        c(0, aVar2, interfaceC0151b, 1, zL1);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            X.e eVar7 = arrayListO1.get(i17);
            if (eVar7.k0() && a(0, eVar7)) {
                X.f.O1(0, eVar7, interfaceC0151b, f13505a, b.a.f13459k);
                if (!(eVar7 instanceof X.g)) {
                    b(0, eVar7, interfaceC0151b, zL1);
                    i(0, eVar7, interfaceC0151b);
                } else if (((X.g) eVar7).p1() == 0) {
                    i(0, eVar7, interfaceC0151b);
                } else {
                    b(0, eVar7, interfaceC0151b, zL1);
                }
            }
        }
    }

    private static void i(int i10, X.e eVar, b.InterfaceC0151b interfaceC0151b) {
        X.d dVar;
        X.d dVar2;
        X.d dVar3;
        X.d dVar4;
        if (eVar.n0()) {
            return;
        }
        boolean z10 = true;
        f13507c++;
        if (!(eVar instanceof X.f) && eVar.k0()) {
            int i11 = i10 + 1;
            if (a(i11, eVar)) {
                X.f.O1(i11, eVar, interfaceC0151b, new b.a(), b.a.f13459k);
            }
        }
        X.d dVarM = eVar.m(X.d.b.TOP);
        X.d dVarM2 = eVar.m(X.d.b.BOTTOM);
        int iD = dVarM.d();
        int iD2 = dVarM2.d();
        if (dVarM.c() != null && dVarM.m()) {
            Iterator<X.d> it = dVarM.c().iterator();
            while (it.hasNext()) {
                X.d next = it.next();
                X.e eVar2 = next.f12845d;
                int i12 = i10 + 1;
                boolean zA = a(i12, eVar2);
                if (eVar2.k0() && zA) {
                    X.f.O1(i12, eVar2, interfaceC0151b, new b.a(), b.a.f13459k);
                }
                boolean z11 = ((next == eVar2.f12888P && (dVar4 = eVar2.f12890R.f12847f) != null && dVar4.m()) || (next == eVar2.f12890R && (dVar3 = eVar2.f12888P.f12847f) != null && dVar3.m())) ? z10 : false;
                X.e.b bVarR = eVar2.R();
                boolean z12 = z10;
                X.e.b bVar = X.e.b.MATCH_CONSTRAINT;
                if (bVarR != bVar || zA) {
                    if (!eVar2.k0()) {
                        X.d dVar5 = eVar2.f12888P;
                        if (next == dVar5 && eVar2.f12890R.f12847f == null) {
                            int iE = dVar5.e() + iD;
                            eVar2.F0(iE, eVar2.v() + iE);
                            i(i12, eVar2, interfaceC0151b);
                        } else {
                            X.d dVar6 = eVar2.f12890R;
                            if (next == dVar6 && dVar5.f12847f == null) {
                                int iE2 = iD - dVar6.e();
                                eVar2.F0(iE2 - eVar2.v(), iE2);
                                i(i12, eVar2, interfaceC0151b);
                            } else if (z11 && !eVar2.i0()) {
                                f(i12, interfaceC0151b, eVar2);
                            }
                        }
                    }
                } else if (eVar2.R() == bVar && eVar2.f12869D >= 0 && eVar2.f12867C >= 0 && ((eVar2.T() == 8 || (eVar2.f12945x == 0 && eVar2.t() == 0.0f)) && !eVar2.i0() && !eVar2.j0() && z11 && !eVar2.i0())) {
                    g(i12, eVar, interfaceC0151b, eVar2);
                }
                z10 = z12;
            }
        }
        boolean z13 = z10;
        if (eVar instanceof X.g) {
            return;
        }
        if (dVarM2.c() != null && dVarM2.m()) {
            Iterator<X.d> it2 = dVarM2.c().iterator();
            while (it2.hasNext()) {
                X.d next2 = it2.next();
                X.e eVar3 = next2.f12845d;
                int i13 = i10 + 1;
                boolean zA2 = a(i13, eVar3);
                if (eVar3.k0() && zA2) {
                    X.f.O1(i13, eVar3, interfaceC0151b, new b.a(), b.a.f13459k);
                }
                boolean z14 = ((next2 == eVar3.f12888P && (dVar2 = eVar3.f12890R.f12847f) != null && dVar2.m()) || (next2 == eVar3.f12890R && (dVar = eVar3.f12888P.f12847f) != null && dVar.m())) ? z13 : false;
                X.e.b bVarR2 = eVar3.R();
                X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
                if (bVarR2 != bVar2 || zA2) {
                    if (!eVar3.k0()) {
                        X.d dVar7 = eVar3.f12888P;
                        if (next2 == dVar7 && eVar3.f12890R.f12847f == null) {
                            int iE3 = dVar7.e() + iD2;
                            eVar3.F0(iE3, eVar3.v() + iE3);
                            i(i13, eVar3, interfaceC0151b);
                        } else {
                            X.d dVar8 = eVar3.f12890R;
                            if (next2 == dVar8 && dVar7.f12847f == null) {
                                int iE4 = iD2 - dVar8.e();
                                eVar3.F0(iE4 - eVar3.v(), iE4);
                                i(i13, eVar3, interfaceC0151b);
                            } else if (z14 && !eVar3.i0()) {
                                f(i13, interfaceC0151b, eVar3);
                            }
                        }
                    }
                } else if (eVar3.R() == bVar2 && eVar3.f12869D >= 0 && eVar3.f12867C >= 0 && (eVar3.T() == 8 || (eVar3.f12945x == 0 && eVar3.t() == 0.0f))) {
                    if (!eVar3.i0() && !eVar3.j0() && z14 && !eVar3.i0()) {
                        g(i13, eVar, interfaceC0151b, eVar3);
                    }
                }
            }
        }
        X.d dVarM3 = eVar.m(X.d.b.BASELINE);
        if (dVarM3.c() != null && dVarM3.m()) {
            int iD3 = dVarM3.d();
            for (X.d dVar9 : dVarM3.c()) {
                X.e eVar4 = dVar9.f12845d;
                int i14 = i10 + 1;
                boolean zA3 = a(i14, eVar4);
                if (eVar4.k0() && zA3) {
                    X.f.O1(i14, eVar4, interfaceC0151b, new b.a(), b.a.f13459k);
                }
                if (eVar4.R() != X.e.b.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.k0() && dVar9 == eVar4.f12891S) {
                        eVar4.B0(dVar9.e() + iD3);
                        i(i14, eVar4, interfaceC0151b);
                    }
                }
            }
        }
        eVar.p0();
    }
}
