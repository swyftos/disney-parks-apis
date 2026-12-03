package Y;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Direct.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b.a f5210a = new b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f5211b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f5212c = 0;

    private static boolean a(int i5, X.e eVar) {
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
        boolean z4 = bVarY == bVar5 || eVar.l0() || bVarY == X.e.b.WRAP_CONTENT || (bVarY == (bVar2 = X.e.b.MATCH_CONSTRAINT) && eVar.f4861w == 0 && eVar.f4824d0 == 0.0f && eVar.Y(0)) || (bVarY == bVar2 && eVar.f4861w == 1 && eVar.b0(0, eVar.U()));
        boolean z5 = bVarR == bVar5 || eVar.m0() || bVarR == X.e.b.WRAP_CONTENT || (bVarR == (bVar = X.e.b.MATCH_CONSTRAINT) && eVar.f4863x == 0 && eVar.f4824d0 == 0.0f && eVar.Y(1)) || (bVarR == bVar && eVar.f4863x == 1 && eVar.b0(1, eVar.v()));
        if (eVar.f4824d0 <= 0.0f || !(z4 || z5)) {
            return z4 && z5;
        }
        return true;
    }

    private static void b(int i5, X.e eVar, b.InterfaceC0061b interfaceC0061b, boolean z4) {
        X.d dVar;
        X.d dVar2;
        X.d dVar3;
        X.d dVar4;
        if (eVar.e0()) {
            return;
        }
        boolean z5 = true;
        f5211b++;
        if (!(eVar instanceof X.f) && eVar.k0()) {
            int i6 = i5 + 1;
            if (a(i6, eVar)) {
                X.f.O1(i6, eVar, interfaceC0061b, new b.a(), b.a.f5164k);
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
                X.e eVar2 = next.f4763d;
                int i7 = i5 + 1;
                boolean zA = a(i7, eVar2);
                if (eVar2.k0() && zA) {
                    X.f.O1(i7, eVar2, interfaceC0061b, new b.a(), b.a.f5164k);
                }
                boolean z6 = ((next == eVar2.f4805O && (dVar4 = eVar2.f4807Q.f4765f) != null && dVar4.m()) || (next == eVar2.f4807Q && (dVar3 = eVar2.f4805O.f4765f) != null && dVar3.m())) ? z5 : false;
                X.e.b bVarY = eVar2.y();
                X.e.b bVar = X.e.b.MATCH_CONSTRAINT;
                if (bVarY != bVar || zA) {
                    if (!eVar2.k0()) {
                        X.d dVar5 = eVar2.f4805O;
                        if (next == dVar5 && eVar2.f4807Q.f4765f == null) {
                            int iE = dVar5.e() + iD;
                            eVar2.C0(iE, eVar2.U() + iE);
                            b(i7, eVar2, interfaceC0061b, z4);
                        } else {
                            X.d dVar6 = eVar2.f4807Q;
                            if (next == dVar6 && dVar5.f4765f == null) {
                                int iE2 = iD - dVar6.e();
                                eVar2.C0(iE2 - eVar2.U(), iE2);
                                b(i7, eVar2, interfaceC0061b, z4);
                            } else if (z6 && !eVar2.g0()) {
                                d(i7, interfaceC0061b, eVar2, z4);
                            }
                        }
                    }
                } else if (eVar2.y() == bVar && eVar2.f4781A >= 0 && eVar2.f4867z >= 0 && ((eVar2.T() == 8 || (eVar2.f4861w == 0 && eVar2.t() == 0.0f)) && !eVar2.g0() && !eVar2.j0() && z6 && !eVar2.g0())) {
                    e(i7, eVar, interfaceC0061b, eVar2, z4);
                }
                z5 = z5;
            }
        }
        boolean z7 = z5;
        if (eVar instanceof X.g) {
            return;
        }
        if (dVarM2.c() != null && dVarM2.m()) {
            Iterator<X.d> it2 = dVarM2.c().iterator();
            while (it2.hasNext()) {
                X.d next2 = it2.next();
                X.e eVar3 = next2.f4763d;
                int i8 = i5 + 1;
                boolean zA2 = a(i8, eVar3);
                if (eVar3.k0() && zA2) {
                    X.f.O1(i8, eVar3, interfaceC0061b, new b.a(), b.a.f5164k);
                }
                boolean z8 = ((next2 == eVar3.f4805O && (dVar2 = eVar3.f4807Q.f4765f) != null && dVar2.m()) || (next2 == eVar3.f4807Q && (dVar = eVar3.f4805O.f4765f) != null && dVar.m())) ? z7 : false;
                X.e.b bVarY2 = eVar3.y();
                X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
                if (bVarY2 != bVar2 || zA2) {
                    if (!eVar3.k0()) {
                        X.d dVar7 = eVar3.f4805O;
                        if (next2 == dVar7 && eVar3.f4807Q.f4765f == null) {
                            int iE3 = dVar7.e() + iD2;
                            eVar3.C0(iE3, eVar3.U() + iE3);
                            b(i8, eVar3, interfaceC0061b, z4);
                        } else {
                            X.d dVar8 = eVar3.f4807Q;
                            if (next2 == dVar8 && dVar7.f4765f == null) {
                                int iE4 = iD2 - dVar8.e();
                                eVar3.C0(iE4 - eVar3.U(), iE4);
                                b(i8, eVar3, interfaceC0061b, z4);
                            } else if (z8 && !eVar3.g0()) {
                                d(i8, interfaceC0061b, eVar3, z4);
                            }
                        }
                    }
                } else if (eVar3.y() == bVar2 && eVar3.f4781A >= 0 && eVar3.f4867z >= 0 && (eVar3.T() == 8 || (eVar3.f4861w == 0 && eVar3.t() == 0.0f))) {
                    if (!eVar3.g0() && !eVar3.j0() && z8 && !eVar3.g0()) {
                        e(i8, eVar, interfaceC0061b, eVar3, z4);
                    }
                }
            }
        }
        eVar.o0();
    }

    private static void c(int i5, X.a aVar, b.InterfaceC0061b interfaceC0061b, int i6, boolean z4) {
        if (aVar.q1()) {
            if (i6 == 0) {
                b(i5 + 1, aVar, interfaceC0061b, z4);
            } else {
                i(i5 + 1, aVar, interfaceC0061b);
            }
        }
    }

    private static void d(int i5, b.InterfaceC0061b interfaceC0061b, X.e eVar, boolean z4) {
        float fW = eVar.w();
        int iD = eVar.f4805O.f4765f.d();
        int iD2 = eVar.f4807Q.f4765f.d();
        int iE = eVar.f4805O.e() + iD;
        int iE2 = iD2 - eVar.f4807Q.e();
        if (iD == iD2) {
            fW = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iU = eVar.U();
        int i6 = (iD2 - iD) - iU;
        if (iD > iD2) {
            i6 = (iD - iD2) - iU;
        }
        int i7 = ((int) (i6 > 0 ? (fW * i6) + 0.5f : fW * i6)) + iD;
        int i8 = i7 + iU;
        if (iD > iD2) {
            i8 = i7 - iU;
        }
        eVar.C0(i7, i8);
        b(i5 + 1, eVar, interfaceC0061b, z4);
    }

    private static void e(int i5, X.e eVar, b.InterfaceC0061b interfaceC0061b, X.e eVar2, boolean z4) {
        float fW = eVar2.w();
        int iD = eVar2.f4805O.f4765f.d() + eVar2.f4805O.e();
        int iD2 = eVar2.f4807Q.f4765f.d() - eVar2.f4807Q.e();
        if (iD2 >= iD) {
            int iU = eVar2.U();
            if (eVar2.T() != 8) {
                int i6 = eVar2.f4861w;
                if (i6 == 2) {
                    iU = (int) (eVar2.w() * 0.5f * (eVar instanceof X.f ? eVar.U() : eVar.I().U()));
                } else if (i6 == 0) {
                    iU = iD2 - iD;
                }
                iU = Math.max(eVar2.f4867z, iU);
                int i7 = eVar2.f4781A;
                if (i7 > 0) {
                    iU = Math.min(i7, iU);
                }
            }
            int i8 = iD + ((int) ((fW * ((iD2 - iD) - iU)) + 0.5f));
            eVar2.C0(i8, iU + i8);
            b(i5 + 1, eVar2, interfaceC0061b, z4);
        }
    }

    private static void f(int i5, b.InterfaceC0061b interfaceC0061b, X.e eVar) {
        float fP = eVar.P();
        int iD = eVar.f4806P.f4765f.d();
        int iD2 = eVar.f4808R.f4765f.d();
        int iE = eVar.f4806P.e() + iD;
        int iE2 = iD2 - eVar.f4808R.e();
        if (iD == iD2) {
            fP = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iV = eVar.v();
        int i6 = (iD2 - iD) - iV;
        if (iD > iD2) {
            i6 = (iD - iD2) - iV;
        }
        int i7 = (int) (i6 > 0 ? (fP * i6) + 0.5f : fP * i6);
        int i8 = iD + i7;
        int i9 = i8 + iV;
        if (iD > iD2) {
            i8 = iD - i7;
            i9 = i8 - iV;
        }
        eVar.F0(i8, i9);
        i(i5 + 1, eVar, interfaceC0061b);
    }

    private static void g(int i5, X.e eVar, b.InterfaceC0061b interfaceC0061b, X.e eVar2) {
        float fP = eVar2.P();
        int iD = eVar2.f4806P.f4765f.d() + eVar2.f4806P.e();
        int iD2 = eVar2.f4808R.f4765f.d() - eVar2.f4808R.e();
        if (iD2 >= iD) {
            int iV = eVar2.v();
            if (eVar2.T() != 8) {
                int i6 = eVar2.f4863x;
                if (i6 == 2) {
                    iV = (int) (fP * 0.5f * (eVar instanceof X.f ? eVar.v() : eVar.I().v()));
                } else if (i6 == 0) {
                    iV = iD2 - iD;
                }
                iV = Math.max(eVar2.f4785C, iV);
                int i7 = eVar2.f4787D;
                if (i7 > 0) {
                    iV = Math.min(i7, iV);
                }
            }
            int i8 = iD + ((int) ((fP * ((iD2 - iD) - iV)) + 0.5f));
            eVar2.F0(i8, iV + i8);
            i(i5 + 1, eVar2, interfaceC0061b);
        }
    }

    public static void h(X.f fVar, b.InterfaceC0061b interfaceC0061b) {
        X.e.b bVarY = fVar.y();
        X.e.b bVarR = fVar.R();
        f5211b = 0;
        f5212c = 0;
        fVar.s0();
        ArrayList<X.e> arrayListO1 = fVar.o1();
        int size = arrayListO1.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayListO1.get(i5).s0();
        }
        boolean zL1 = fVar.L1();
        if (bVarY == X.e.b.FIXED) {
            fVar.C0(0, fVar.U());
        } else {
            fVar.D0(0);
        }
        boolean z4 = false;
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            X.e eVar = arrayListO1.get(i6);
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
                    z4 = true;
                }
            } else if ((eVar instanceof X.a) && ((X.a) eVar).u1() == 0) {
                z5 = true;
            }
        }
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                X.e eVar2 = arrayListO1.get(i7);
                if (eVar2 instanceof X.g) {
                    X.g gVar2 = (X.g) eVar2;
                    if (gVar2.p1() == 1) {
                        b(0, gVar2, interfaceC0061b, zL1);
                    }
                }
            }
        }
        b(0, fVar, interfaceC0061b, zL1);
        if (z5) {
            for (int i8 = 0; i8 < size; i8++) {
                X.e eVar3 = arrayListO1.get(i8);
                if (eVar3 instanceof X.a) {
                    X.a aVar = (X.a) eVar3;
                    if (aVar.u1() == 0) {
                        c(0, aVar, interfaceC0061b, 0, zL1);
                    }
                }
            }
        }
        if (bVarR == X.e.b.FIXED) {
            fVar.F0(0, fVar.v());
        } else {
            fVar.E0(0);
        }
        boolean z6 = false;
        boolean z7 = false;
        for (int i9 = 0; i9 < size; i9++) {
            X.e eVar4 = arrayListO1.get(i9);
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
                    z6 = true;
                }
            } else if ((eVar4 instanceof X.a) && ((X.a) eVar4).u1() == 1) {
                z7 = true;
            }
        }
        if (z6) {
            for (int i10 = 0; i10 < size; i10++) {
                X.e eVar5 = arrayListO1.get(i10);
                if (eVar5 instanceof X.g) {
                    X.g gVar4 = (X.g) eVar5;
                    if (gVar4.p1() == 0) {
                        i(1, gVar4, interfaceC0061b);
                    }
                }
            }
        }
        i(0, fVar, interfaceC0061b);
        if (z7) {
            for (int i11 = 0; i11 < size; i11++) {
                X.e eVar6 = arrayListO1.get(i11);
                if (eVar6 instanceof X.a) {
                    X.a aVar2 = (X.a) eVar6;
                    if (aVar2.u1() == 1) {
                        c(0, aVar2, interfaceC0061b, 1, zL1);
                    }
                }
            }
        }
        for (int i12 = 0; i12 < size; i12++) {
            X.e eVar7 = arrayListO1.get(i12);
            if (eVar7.k0() && a(0, eVar7)) {
                X.f.O1(0, eVar7, interfaceC0061b, f5210a, b.a.f5164k);
                if (!(eVar7 instanceof X.g)) {
                    b(0, eVar7, interfaceC0061b, zL1);
                    i(0, eVar7, interfaceC0061b);
                } else if (((X.g) eVar7).p1() == 0) {
                    i(0, eVar7, interfaceC0061b);
                } else {
                    b(0, eVar7, interfaceC0061b, zL1);
                }
            }
        }
    }

    private static void i(int i5, X.e eVar, b.InterfaceC0061b interfaceC0061b) {
        X.d dVar;
        X.d dVar2;
        X.d dVar3;
        X.d dVar4;
        if (eVar.n0()) {
            return;
        }
        boolean z4 = true;
        f5212c++;
        if (!(eVar instanceof X.f) && eVar.k0()) {
            int i6 = i5 + 1;
            if (a(i6, eVar)) {
                X.f.O1(i6, eVar, interfaceC0061b, new b.a(), b.a.f5164k);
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
                X.e eVar2 = next.f4763d;
                int i7 = i5 + 1;
                boolean zA = a(i7, eVar2);
                if (eVar2.k0() && zA) {
                    X.f.O1(i7, eVar2, interfaceC0061b, new b.a(), b.a.f5164k);
                }
                boolean z5 = ((next == eVar2.f4806P && (dVar4 = eVar2.f4808R.f4765f) != null && dVar4.m()) || (next == eVar2.f4808R && (dVar3 = eVar2.f4806P.f4765f) != null && dVar3.m())) ? z4 : false;
                X.e.b bVarR = eVar2.R();
                boolean z6 = z4;
                X.e.b bVar = X.e.b.MATCH_CONSTRAINT;
                if (bVarR != bVar || zA) {
                    if (!eVar2.k0()) {
                        X.d dVar5 = eVar2.f4806P;
                        if (next == dVar5 && eVar2.f4808R.f4765f == null) {
                            int iE = dVar5.e() + iD;
                            eVar2.F0(iE, eVar2.v() + iE);
                            i(i7, eVar2, interfaceC0061b);
                        } else {
                            X.d dVar6 = eVar2.f4808R;
                            if (next == dVar6 && dVar5.f4765f == null) {
                                int iE2 = iD - dVar6.e();
                                eVar2.F0(iE2 - eVar2.v(), iE2);
                                i(i7, eVar2, interfaceC0061b);
                            } else if (z5 && !eVar2.i0()) {
                                f(i7, interfaceC0061b, eVar2);
                            }
                        }
                    }
                } else if (eVar2.R() == bVar && eVar2.f4787D >= 0 && eVar2.f4785C >= 0 && ((eVar2.T() == 8 || (eVar2.f4863x == 0 && eVar2.t() == 0.0f)) && !eVar2.i0() && !eVar2.j0() && z5 && !eVar2.i0())) {
                    g(i7, eVar, interfaceC0061b, eVar2);
                }
                z4 = z6;
            }
        }
        boolean z7 = z4;
        if (eVar instanceof X.g) {
            return;
        }
        if (dVarM2.c() != null && dVarM2.m()) {
            Iterator<X.d> it2 = dVarM2.c().iterator();
            while (it2.hasNext()) {
                X.d next2 = it2.next();
                X.e eVar3 = next2.f4763d;
                int i8 = i5 + 1;
                boolean zA2 = a(i8, eVar3);
                if (eVar3.k0() && zA2) {
                    X.f.O1(i8, eVar3, interfaceC0061b, new b.a(), b.a.f5164k);
                }
                boolean z8 = ((next2 == eVar3.f4806P && (dVar2 = eVar3.f4808R.f4765f) != null && dVar2.m()) || (next2 == eVar3.f4808R && (dVar = eVar3.f4806P.f4765f) != null && dVar.m())) ? z7 : false;
                X.e.b bVarR2 = eVar3.R();
                X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
                if (bVarR2 != bVar2 || zA2) {
                    if (!eVar3.k0()) {
                        X.d dVar7 = eVar3.f4806P;
                        if (next2 == dVar7 && eVar3.f4808R.f4765f == null) {
                            int iE3 = dVar7.e() + iD2;
                            eVar3.F0(iE3, eVar3.v() + iE3);
                            i(i8, eVar3, interfaceC0061b);
                        } else {
                            X.d dVar8 = eVar3.f4808R;
                            if (next2 == dVar8 && dVar7.f4765f == null) {
                                int iE4 = iD2 - dVar8.e();
                                eVar3.F0(iE4 - eVar3.v(), iE4);
                                i(i8, eVar3, interfaceC0061b);
                            } else if (z8 && !eVar3.i0()) {
                                f(i8, interfaceC0061b, eVar3);
                            }
                        }
                    }
                } else if (eVar3.R() == bVar2 && eVar3.f4787D >= 0 && eVar3.f4785C >= 0 && (eVar3.T() == 8 || (eVar3.f4863x == 0 && eVar3.t() == 0.0f))) {
                    if (!eVar3.i0() && !eVar3.j0() && z8 && !eVar3.i0()) {
                        g(i8, eVar, interfaceC0061b, eVar3);
                    }
                }
            }
        }
        X.d dVarM3 = eVar.m(X.d.b.BASELINE);
        if (dVarM3.c() != null && dVarM3.m()) {
            int iD3 = dVarM3.d();
            for (X.d dVar9 : dVarM3.c()) {
                X.e eVar4 = dVar9.f4763d;
                int i9 = i5 + 1;
                boolean zA3 = a(i9, eVar4);
                if (eVar4.k0() && zA3) {
                    X.f.O1(i9, eVar4, interfaceC0061b, new b.a(), b.a.f5164k);
                }
                if (eVar4.R() != X.e.b.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.k0() && dVar9 == eVar4.f4809S) {
                        eVar4.B0(dVar9.e() + iD3);
                        i(i9, eVar4, interfaceC0061b);
                    }
                }
            }
        }
        eVar.p0();
    }
}
