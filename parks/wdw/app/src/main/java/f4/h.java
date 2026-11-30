package f4;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b.a f11224a = new b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f11225b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f11226c = 0;

    private static boolean a(int i6, e4.e eVar) {
        e4.e.b bVar;
        e4.e.b bVar2;
        e4.e.b bVarC = eVar.C();
        e4.e.b bVarV = eVar.V();
        e4.f fVar = eVar.M() != null ? (e4.f) eVar.M() : null;
        if (fVar != null) {
            fVar.C();
            e4.e.b bVar3 = e4.e.b.FIXED;
        }
        if (fVar != null) {
            fVar.V();
            e4.e.b bVar4 = e4.e.b.FIXED;
        }
        e4.e.b bVar5 = e4.e.b.FIXED;
        boolean z5 = bVarC == bVar5 || eVar.p0() || bVarC == e4.e.b.WRAP_CONTENT || (bVarC == (bVar2 = e4.e.b.MATCH_CONSTRAINT) && eVar.f11013w == 0 && eVar.f10980f0 == 0.0f && eVar.c0(0)) || (bVarC == bVar2 && eVar.f11013w == 1 && eVar.f0(0, eVar.Y()));
        boolean z6 = bVarV == bVar5 || eVar.q0() || bVarV == e4.e.b.WRAP_CONTENT || (bVarV == (bVar = e4.e.b.MATCH_CONSTRAINT) && eVar.f11015x == 0 && eVar.f10980f0 == 0.0f && eVar.c0(1)) || (bVarV == bVar && eVar.f11015x == 1 && eVar.f0(1, eVar.z()));
        if (eVar.f10980f0 <= 0.0f || !(z5 || z6)) {
            return z5 && z6;
        }
        return true;
    }

    private static void b(int i6, e4.e eVar, b.InterfaceC0152b interfaceC0152b, boolean z5) {
        e4.d dVar;
        e4.d dVar2;
        e4.d dVar3;
        e4.d dVar4;
        if (eVar.i0()) {
            return;
        }
        boolean z6 = true;
        f11225b++;
        if (!(eVar instanceof e4.f) && eVar.o0()) {
            int i7 = i6 + 1;
            if (a(i7, eVar)) {
                e4.f.X1(i7, eVar, interfaceC0152b, new b.a(), b.a.f11187k);
            }
        }
        e4.d dVarQ = eVar.q(e4.d.b.LEFT);
        e4.d dVarQ2 = eVar.q(e4.d.b.RIGHT);
        int iE = dVarQ.e();
        int iE2 = dVarQ2.e();
        if (dVarQ.d() != null && dVarQ.n()) {
            Iterator<e4.d> it = dVarQ.d().iterator();
            while (it.hasNext()) {
                e4.d next = it.next();
                e4.e eVar2 = next.f10962d;
                int i8 = i6 + 1;
                boolean zA = a(i8, eVar2);
                if (eVar2.o0() && zA) {
                    e4.f.X1(i8, eVar2, interfaceC0152b, new b.a(), b.a.f11187k);
                }
                boolean z7 = ((next == eVar2.Q && (dVar4 = eVar2.S.f10964f) != null && dVar4.n()) || (next == eVar2.S && (dVar3 = eVar2.Q.f10964f) != null && dVar3.n())) ? z6 : false;
                e4.e.b bVarC = eVar2.C();
                e4.e.b bVar = e4.e.b.MATCH_CONSTRAINT;
                if (bVarC != bVar || zA) {
                    if (!eVar2.o0()) {
                        e4.d dVar5 = eVar2.Q;
                        if (next == dVar5 && eVar2.S.f10964f == null) {
                            int iF = dVar5.f() + iE;
                            eVar2.J0(iF, eVar2.Y() + iF);
                            b(i8, eVar2, interfaceC0152b, z5);
                        } else {
                            e4.d dVar6 = eVar2.S;
                            if (next == dVar6 && dVar5.f10964f == null) {
                                int iF2 = iE - dVar6.f();
                                eVar2.J0(iF2 - eVar2.Y(), iF2);
                                b(i8, eVar2, interfaceC0152b, z5);
                            } else if (z7 && !eVar2.k0()) {
                                d(i8, interfaceC0152b, eVar2, z5);
                            }
                        }
                    }
                } else if (eVar2.C() == bVar && eVar2.A >= 0 && eVar2.f11019z >= 0 && ((eVar2.X() == 8 || (eVar2.f11013w == 0 && eVar2.x() == 0.0f)) && !eVar2.k0() && !eVar2.n0() && z7 && !eVar2.k0())) {
                    e(i8, eVar, interfaceC0152b, eVar2, z5);
                }
                z6 = z6;
            }
        }
        boolean z8 = z6;
        if (eVar instanceof e4.h) {
            return;
        }
        if (dVarQ2.d() != null && dVarQ2.n()) {
            Iterator<e4.d> it2 = dVarQ2.d().iterator();
            while (it2.hasNext()) {
                e4.d next2 = it2.next();
                e4.e eVar3 = next2.f10962d;
                int i9 = i6 + 1;
                boolean zA2 = a(i9, eVar3);
                if (eVar3.o0() && zA2) {
                    e4.f.X1(i9, eVar3, interfaceC0152b, new b.a(), b.a.f11187k);
                }
                boolean z9 = ((next2 == eVar3.Q && (dVar2 = eVar3.S.f10964f) != null && dVar2.n()) || (next2 == eVar3.S && (dVar = eVar3.Q.f10964f) != null && dVar.n())) ? z8 : false;
                e4.e.b bVarC2 = eVar3.C();
                e4.e.b bVar2 = e4.e.b.MATCH_CONSTRAINT;
                if (bVarC2 != bVar2 || zA2) {
                    if (!eVar3.o0()) {
                        e4.d dVar7 = eVar3.Q;
                        if (next2 == dVar7 && eVar3.S.f10964f == null) {
                            int iF3 = dVar7.f() + iE2;
                            eVar3.J0(iF3, eVar3.Y() + iF3);
                            b(i9, eVar3, interfaceC0152b, z5);
                        } else {
                            e4.d dVar8 = eVar3.S;
                            if (next2 == dVar8 && dVar7.f10964f == null) {
                                int iF4 = iE2 - dVar8.f();
                                eVar3.J0(iF4 - eVar3.Y(), iF4);
                                b(i9, eVar3, interfaceC0152b, z5);
                            } else if (z9 && !eVar3.k0()) {
                                d(i9, interfaceC0152b, eVar3, z5);
                            }
                        }
                    }
                } else if (eVar3.C() == bVar2 && eVar3.A >= 0 && eVar3.f11019z >= 0 && (eVar3.X() == 8 || (eVar3.f11013w == 0 && eVar3.x() == 0.0f))) {
                    if (!eVar3.k0() && !eVar3.n0() && z9 && !eVar3.k0()) {
                        e(i9, eVar, interfaceC0152b, eVar3, z5);
                    }
                }
            }
        }
        eVar.s0();
    }

    private static void c(int i6, e4.a aVar, b.InterfaceC0152b interfaceC0152b, int i7, boolean z5) {
        if (aVar.x1()) {
            if (i7 == 0) {
                b(i6 + 1, aVar, interfaceC0152b, z5);
            } else {
                i(i6 + 1, aVar, interfaceC0152b);
            }
        }
    }

    private static void d(int i6, b.InterfaceC0152b interfaceC0152b, e4.e eVar, boolean z5) {
        float fA = eVar.A();
        int iE = eVar.Q.f10964f.e();
        int iE2 = eVar.S.f10964f.e();
        int iF = eVar.Q.f() + iE;
        int iF2 = iE2 - eVar.S.f();
        if (iE == iE2) {
            fA = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iY = eVar.Y();
        int i7 = (iE2 - iE) - iY;
        if (iE > iE2) {
            i7 = (iE - iE2) - iY;
        }
        int i8 = ((int) (i7 > 0 ? (fA * i7) + 0.5f : fA * i7)) + iE;
        int i9 = i8 + iY;
        if (iE > iE2) {
            i9 = i8 - iY;
        }
        eVar.J0(i8, i9);
        b(i6 + 1, eVar, interfaceC0152b, z5);
    }

    private static void e(int i6, e4.e eVar, b.InterfaceC0152b interfaceC0152b, e4.e eVar2, boolean z5) {
        float fA = eVar2.A();
        int iE = eVar2.Q.f10964f.e() + eVar2.Q.f();
        int iE2 = eVar2.S.f10964f.e() - eVar2.S.f();
        if (iE2 >= iE) {
            int iY = eVar2.Y();
            if (eVar2.X() != 8) {
                int i7 = eVar2.f11013w;
                if (i7 == 2) {
                    iY = (int) (eVar2.A() * 0.5f * (eVar instanceof e4.f ? eVar.Y() : eVar.M().Y()));
                } else if (i7 == 0) {
                    iY = iE2 - iE;
                }
                iY = Math.max(eVar2.f11019z, iY);
                int i8 = eVar2.A;
                if (i8 > 0) {
                    iY = Math.min(i8, iY);
                }
            }
            int i9 = iE + ((int) ((fA * ((iE2 - iE) - iY)) + 0.5f));
            eVar2.J0(i9, iY + i9);
            b(i6 + 1, eVar2, interfaceC0152b, z5);
        }
    }

    private static void f(int i6, b.InterfaceC0152b interfaceC0152b, e4.e eVar) {
        float fT = eVar.T();
        int iE = eVar.R.f10964f.e();
        int iE2 = eVar.T.f10964f.e();
        int iF = eVar.R.f() + iE;
        int iF2 = iE2 - eVar.T.f();
        if (iE == iE2) {
            fT = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iZ = eVar.z();
        int i7 = (iE2 - iE) - iZ;
        if (iE > iE2) {
            i7 = (iE - iE2) - iZ;
        }
        int i8 = (int) (i7 > 0 ? (fT * i7) + 0.5f : fT * i7);
        int i9 = iE + i8;
        int i10 = i9 + iZ;
        if (iE > iE2) {
            i9 = iE - i8;
            i10 = i9 - iZ;
        }
        eVar.M0(i9, i10);
        i(i6 + 1, eVar, interfaceC0152b);
    }

    private static void g(int i6, e4.e eVar, b.InterfaceC0152b interfaceC0152b, e4.e eVar2) {
        float fT = eVar2.T();
        int iE = eVar2.R.f10964f.e() + eVar2.R.f();
        int iE2 = eVar2.T.f10964f.e() - eVar2.T.f();
        if (iE2 >= iE) {
            int iZ = eVar2.z();
            if (eVar2.X() != 8) {
                int i7 = eVar2.f11015x;
                if (i7 == 2) {
                    iZ = (int) (fT * 0.5f * (eVar instanceof e4.f ? eVar.z() : eVar.M().z()));
                } else if (i7 == 0) {
                    iZ = iE2 - iE;
                }
                iZ = Math.max(eVar2.C, iZ);
                int i8 = eVar2.D;
                if (i8 > 0) {
                    iZ = Math.min(i8, iZ);
                }
            }
            int i9 = iE + ((int) ((fT * ((iE2 - iE) - iZ)) + 0.5f));
            eVar2.M0(i9, iZ + i9);
            i(i6 + 1, eVar2, interfaceC0152b);
        }
    }

    public static void h(e4.f fVar, b.InterfaceC0152b interfaceC0152b) {
        e4.e.b bVarC = fVar.C();
        e4.e.b bVarV = fVar.V();
        f11225b = 0;
        f11226c = 0;
        fVar.y0();
        ArrayList<e4.e> arrayListV1 = fVar.v1();
        int size = arrayListV1.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayListV1.get(i6).y0();
        }
        boolean zU1 = fVar.U1();
        if (bVarC == e4.e.b.FIXED) {
            fVar.J0(0, fVar.Y());
        } else {
            fVar.K0(0);
        }
        boolean z5 = false;
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            e4.e eVar = arrayListV1.get(i7);
            if (eVar instanceof e4.h) {
                e4.h hVar = (e4.h) eVar;
                if (hVar.w1() == 1) {
                    if (hVar.x1() != -1) {
                        hVar.A1(hVar.x1());
                    } else if (hVar.y1() != -1 && fVar.p0()) {
                        hVar.A1(fVar.Y() - hVar.y1());
                    } else if (fVar.p0()) {
                        hVar.A1((int) ((hVar.z1() * fVar.Y()) + 0.5f));
                    }
                    z5 = true;
                }
            } else if ((eVar instanceof e4.a) && ((e4.a) eVar).B1() == 0) {
                z6 = true;
            }
        }
        if (z5) {
            for (int i8 = 0; i8 < size; i8++) {
                e4.e eVar2 = arrayListV1.get(i8);
                if (eVar2 instanceof e4.h) {
                    e4.h hVar2 = (e4.h) eVar2;
                    if (hVar2.w1() == 1) {
                        b(0, hVar2, interfaceC0152b, zU1);
                    }
                }
            }
        }
        b(0, fVar, interfaceC0152b, zU1);
        if (z6) {
            for (int i9 = 0; i9 < size; i9++) {
                e4.e eVar3 = arrayListV1.get(i9);
                if (eVar3 instanceof e4.a) {
                    e4.a aVar = (e4.a) eVar3;
                    if (aVar.B1() == 0) {
                        c(0, aVar, interfaceC0152b, 0, zU1);
                    }
                }
            }
        }
        if (bVarV == e4.e.b.FIXED) {
            fVar.M0(0, fVar.z());
        } else {
            fVar.L0(0);
        }
        boolean z7 = false;
        boolean z8 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e4.e eVar4 = arrayListV1.get(i10);
            if (eVar4 instanceof e4.h) {
                e4.h hVar3 = (e4.h) eVar4;
                if (hVar3.w1() == 0) {
                    if (hVar3.x1() != -1) {
                        hVar3.A1(hVar3.x1());
                    } else if (hVar3.y1() != -1 && fVar.q0()) {
                        hVar3.A1(fVar.z() - hVar3.y1());
                    } else if (fVar.q0()) {
                        hVar3.A1((int) ((hVar3.z1() * fVar.z()) + 0.5f));
                    }
                    z7 = true;
                }
            } else if ((eVar4 instanceof e4.a) && ((e4.a) eVar4).B1() == 1) {
                z8 = true;
            }
        }
        if (z7) {
            for (int i11 = 0; i11 < size; i11++) {
                e4.e eVar5 = arrayListV1.get(i11);
                if (eVar5 instanceof e4.h) {
                    e4.h hVar4 = (e4.h) eVar5;
                    if (hVar4.w1() == 0) {
                        i(1, hVar4, interfaceC0152b);
                    }
                }
            }
        }
        i(0, fVar, interfaceC0152b);
        if (z8) {
            for (int i12 = 0; i12 < size; i12++) {
                e4.e eVar6 = arrayListV1.get(i12);
                if (eVar6 instanceof e4.a) {
                    e4.a aVar2 = (e4.a) eVar6;
                    if (aVar2.B1() == 1) {
                        c(0, aVar2, interfaceC0152b, 1, zU1);
                    }
                }
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            e4.e eVar7 = arrayListV1.get(i13);
            if (eVar7.o0() && a(0, eVar7)) {
                e4.f.X1(0, eVar7, interfaceC0152b, f11224a, b.a.f11187k);
                if (!(eVar7 instanceof e4.h)) {
                    b(0, eVar7, interfaceC0152b, zU1);
                    i(0, eVar7, interfaceC0152b);
                } else if (((e4.h) eVar7).w1() == 0) {
                    i(0, eVar7, interfaceC0152b);
                } else {
                    b(0, eVar7, interfaceC0152b, zU1);
                }
            }
        }
    }

    private static void i(int i6, e4.e eVar, b.InterfaceC0152b interfaceC0152b) {
        e4.d dVar;
        e4.d dVar2;
        e4.d dVar3;
        e4.d dVar4;
        if (eVar.r0()) {
            return;
        }
        boolean z5 = true;
        f11226c++;
        if (!(eVar instanceof e4.f) && eVar.o0()) {
            int i7 = i6 + 1;
            if (a(i7, eVar)) {
                e4.f.X1(i7, eVar, interfaceC0152b, new b.a(), b.a.f11187k);
            }
        }
        e4.d dVarQ = eVar.q(e4.d.b.TOP);
        e4.d dVarQ2 = eVar.q(e4.d.b.BOTTOM);
        int iE = dVarQ.e();
        int iE2 = dVarQ2.e();
        if (dVarQ.d() != null && dVarQ.n()) {
            Iterator<e4.d> it = dVarQ.d().iterator();
            while (it.hasNext()) {
                e4.d next = it.next();
                e4.e eVar2 = next.f10962d;
                int i8 = i6 + 1;
                boolean zA = a(i8, eVar2);
                if (eVar2.o0() && zA) {
                    e4.f.X1(i8, eVar2, interfaceC0152b, new b.a(), b.a.f11187k);
                }
                boolean z6 = ((next == eVar2.R && (dVar4 = eVar2.T.f10964f) != null && dVar4.n()) || (next == eVar2.T && (dVar3 = eVar2.R.f10964f) != null && dVar3.n())) ? z5 : false;
                e4.e.b bVarV = eVar2.V();
                boolean z7 = z5;
                e4.e.b bVar = e4.e.b.MATCH_CONSTRAINT;
                if (bVarV != bVar || zA) {
                    if (!eVar2.o0()) {
                        e4.d dVar5 = eVar2.R;
                        if (next == dVar5 && eVar2.T.f10964f == null) {
                            int iF = dVar5.f() + iE;
                            eVar2.M0(iF, eVar2.z() + iF);
                            i(i8, eVar2, interfaceC0152b);
                        } else {
                            e4.d dVar6 = eVar2.T;
                            if (next == dVar6 && dVar5.f10964f == null) {
                                int iF2 = iE - dVar6.f();
                                eVar2.M0(iF2 - eVar2.z(), iF2);
                                i(i8, eVar2, interfaceC0152b);
                            } else if (z6 && !eVar2.m0()) {
                                f(i8, interfaceC0152b, eVar2);
                            }
                        }
                    }
                } else if (eVar2.V() == bVar && eVar2.D >= 0 && eVar2.C >= 0 && ((eVar2.X() == 8 || (eVar2.f11015x == 0 && eVar2.x() == 0.0f)) && !eVar2.m0() && !eVar2.n0() && z6 && !eVar2.m0())) {
                    g(i8, eVar, interfaceC0152b, eVar2);
                }
                z5 = z7;
            }
        }
        boolean z8 = z5;
        if (eVar instanceof e4.h) {
            return;
        }
        if (dVarQ2.d() != null && dVarQ2.n()) {
            Iterator<e4.d> it2 = dVarQ2.d().iterator();
            while (it2.hasNext()) {
                e4.d next2 = it2.next();
                e4.e eVar3 = next2.f10962d;
                int i9 = i6 + 1;
                boolean zA2 = a(i9, eVar3);
                if (eVar3.o0() && zA2) {
                    e4.f.X1(i9, eVar3, interfaceC0152b, new b.a(), b.a.f11187k);
                }
                boolean z9 = ((next2 == eVar3.R && (dVar2 = eVar3.T.f10964f) != null && dVar2.n()) || (next2 == eVar3.T && (dVar = eVar3.R.f10964f) != null && dVar.n())) ? z8 : false;
                e4.e.b bVarV2 = eVar3.V();
                e4.e.b bVar2 = e4.e.b.MATCH_CONSTRAINT;
                if (bVarV2 != bVar2 || zA2) {
                    if (!eVar3.o0()) {
                        e4.d dVar7 = eVar3.R;
                        if (next2 == dVar7 && eVar3.T.f10964f == null) {
                            int iF3 = dVar7.f() + iE2;
                            eVar3.M0(iF3, eVar3.z() + iF3);
                            i(i9, eVar3, interfaceC0152b);
                        } else {
                            e4.d dVar8 = eVar3.T;
                            if (next2 == dVar8 && dVar7.f10964f == null) {
                                int iF4 = iE2 - dVar8.f();
                                eVar3.M0(iF4 - eVar3.z(), iF4);
                                i(i9, eVar3, interfaceC0152b);
                            } else if (z9 && !eVar3.m0()) {
                                f(i9, interfaceC0152b, eVar3);
                            }
                        }
                    }
                } else if (eVar3.V() == bVar2 && eVar3.D >= 0 && eVar3.C >= 0 && (eVar3.X() == 8 || (eVar3.f11015x == 0 && eVar3.x() == 0.0f))) {
                    if (!eVar3.m0() && !eVar3.n0() && z9 && !eVar3.m0()) {
                        g(i9, eVar, interfaceC0152b, eVar3);
                    }
                }
            }
        }
        e4.d dVarQ3 = eVar.q(e4.d.b.BASELINE);
        if (dVarQ3.d() != null && dVarQ3.n()) {
            int iE3 = dVarQ3.e();
            for (e4.d dVar9 : dVarQ3.d()) {
                e4.e eVar4 = dVar9.f10962d;
                int i10 = i6 + 1;
                boolean zA3 = a(i10, eVar4);
                if (eVar4.o0() && zA3) {
                    e4.f.X1(i10, eVar4, interfaceC0152b, new b.a(), b.a.f11187k);
                }
                if (eVar4.V() != e4.e.b.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.o0() && dVar9 == eVar4.U) {
                        eVar4.I0(dVar9.f() + iE3);
                        i(i10, eVar4, interfaceC0152b);
                    }
                }
            }
        }
        eVar.t0();
    }
}
