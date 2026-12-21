package Y;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Grouping.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i {
    public static o a(X.e eVar, int i10, ArrayList<o> arrayList, o oVar) {
        int iP1;
        int i11 = i10 == 0 ? eVar.f12880I0 : eVar.f12882J0;
        if (i11 != -1 && (oVar == null || i11 != oVar.f13523b)) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                o oVar2 = arrayList.get(i12);
                if (oVar2.c() == i11) {
                    if (oVar != null) {
                        oVar.g(i10, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if ((eVar instanceof X.i) && (iP1 = ((X.i) eVar).p1(i10)) != -1) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    o oVar3 = arrayList.get(i13);
                    if (oVar3.c() == iP1) {
                        oVar = oVar3;
                        break;
                    }
                }
            }
            if (oVar == null) {
                oVar = new o(i10);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(eVar)) {
            if (eVar instanceof X.g) {
                X.g gVar = (X.g) eVar;
                gVar.o1().b(gVar.p1() == 0 ? 1 : 0, arrayList, oVar);
            }
            if (i10 == 0) {
                eVar.f12880I0 = oVar.c();
                eVar.f12887O.b(i10, arrayList, oVar);
                eVar.f12889Q.b(i10, arrayList, oVar);
            } else {
                eVar.f12882J0 = oVar.c();
                eVar.f12888P.b(i10, arrayList, oVar);
                eVar.f12891S.b(i10, arrayList, oVar);
                eVar.f12890R.b(i10, arrayList, oVar);
            }
            eVar.f12894V.b(i10, arrayList, oVar);
        }
        return oVar;
    }

    private static o b(ArrayList<o> arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            o oVar = arrayList.get(i11);
            if (i10 == oVar.f13523b) {
                return oVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0344  */
    public static boolean c(X.f fVar, b.InterfaceC0151b interfaceC0151b) {
        o oVar;
        boolean z10;
        o oVar2;
        ArrayList<X.e> arrayListO1 = fVar.o1();
        int size = arrayListO1.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            X.e eVar = arrayListO1.get(i11);
            if (!d(fVar.y(), fVar.R(), eVar.y(), eVar.R())) {
                return false;
            }
        }
        int i12 = 0;
        ArrayList arrayList = null;
        ArrayList<X.i> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<X.i> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i12 < size) {
            X.e eVar2 = arrayListO1.get(i12);
            if (!d(fVar.y(), fVar.R(), eVar2.y(), eVar2.R())) {
                X.f.O1(i10, eVar2, interfaceC0151b, fVar.f12987p1, b.a.f13459k);
            }
            boolean z11 = eVar2 instanceof X.g;
            if (z11) {
                X.g gVar = (X.g) eVar2;
                if (gVar.p1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(gVar);
                }
                if (gVar.p1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(gVar);
                }
            }
            if (eVar2 instanceof X.i) {
                if (eVar2 instanceof X.a) {
                    X.a aVar = (X.a) eVar2;
                    if (aVar.u1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(aVar);
                    }
                    if (aVar.u1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(aVar);
                    }
                } else {
                    X.i iVar = (X.i) eVar2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(iVar);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(iVar);
                }
            }
            if (eVar2.f12887O.f12847f == null && eVar2.f12889Q.f12847f == null && !z11 && !(eVar2 instanceof X.a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(eVar2);
            }
            if (eVar2.f12888P.f12847f == null && eVar2.f12890R.f12847f == null && eVar2.f12891S.f12847f == null && !z11 && !(eVar2 instanceof X.a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(eVar2);
            }
            i12++;
            i10 = 0;
        }
        ArrayList<o> arrayList7 = new ArrayList<>();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a((X.g) it.next(), 0, arrayList7, null);
            }
        }
        int i13 = 0;
        o oVar3 = null;
        if (arrayList2 != null) {
            for (X.i iVar2 : arrayList2) {
                o oVarA = a(iVar2, i13, arrayList7, oVar3);
                iVar2.o1(arrayList7, i13, oVarA);
                oVarA.b(arrayList7);
                i13 = 0;
                oVar3 = null;
            }
        }
        X.d dVarM = fVar.m(X.d.b.LEFT);
        if (dVarM.c() != null) {
            Iterator<X.d> it2 = dVarM.c().iterator();
            while (it2.hasNext()) {
                a(it2.next().f12845d, 0, arrayList7, null);
            }
        }
        X.d dVarM2 = fVar.m(X.d.b.RIGHT);
        if (dVarM2.c() != null) {
            Iterator<X.d> it3 = dVarM2.c().iterator();
            while (it3.hasNext()) {
                a(it3.next().f12845d, 0, arrayList7, null);
            }
        }
        X.d dVarM3 = fVar.m(X.d.b.CENTER);
        if (dVarM3.c() != null) {
            Iterator<X.d> it4 = dVarM3.c().iterator();
            while (it4.hasNext()) {
                a(it4.next().f12845d, 0, arrayList7, null);
            }
        }
        o oVar4 = null;
        if (arrayList5 != null) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                a((X.e) it5.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                a((X.g) it6.next(), 1, arrayList7, null);
            }
        }
        int i14 = 1;
        if (arrayList4 != null) {
            for (X.i iVar3 : arrayList4) {
                o oVarA2 = a(iVar3, i14, arrayList7, oVar4);
                iVar3.o1(arrayList7, i14, oVarA2);
                oVarA2.b(arrayList7);
                oVar4 = null;
                i14 = 1;
            }
        }
        X.d dVarM4 = fVar.m(X.d.b.TOP);
        if (dVarM4.c() != null) {
            Iterator<X.d> it7 = dVarM4.c().iterator();
            while (it7.hasNext()) {
                a(it7.next().f12845d, 1, arrayList7, null);
            }
        }
        X.d dVarM5 = fVar.m(X.d.b.BASELINE);
        if (dVarM5.c() != null) {
            Iterator<X.d> it8 = dVarM5.c().iterator();
            while (it8.hasNext()) {
                a(it8.next().f12845d, 1, arrayList7, null);
            }
        }
        X.d dVarM6 = fVar.m(X.d.b.BOTTOM);
        if (dVarM6.c() != null) {
            Iterator<X.d> it9 = dVarM6.c().iterator();
            while (it9.hasNext()) {
                a(it9.next().f12845d, 1, arrayList7, null);
            }
        }
        X.d dVarM7 = fVar.m(X.d.b.CENTER);
        if (dVarM7.c() != null) {
            Iterator<X.d> it10 = dVarM7.c().iterator();
            while (it10.hasNext()) {
                a(it10.next().f12845d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                a((X.e) it11.next(), 1, arrayList7, null);
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            X.e eVar3 = arrayListO1.get(i15);
            if (eVar3.q0()) {
                o oVarB = b(arrayList7, eVar3.f12880I0);
                o oVarB2 = b(arrayList7, eVar3.f12882J0);
                if (oVarB != null && oVarB2 != null) {
                    oVarB.g(0, oVarB2);
                    oVarB2.i(2);
                    arrayList7.remove(oVarB);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (fVar.y() == X.e.b.WRAP_CONTENT) {
            oVar = null;
            int i16 = 0;
            for (o oVar5 : arrayList7) {
                if (oVar5.d() != 1) {
                    oVar5.h(false);
                    int iF = oVar5.f(fVar.H1(), 0);
                    if (iF > i16) {
                        oVar = oVar5;
                        i16 = iF;
                    }
                }
            }
            if (oVar != null) {
                fVar.M0(X.e.b.FIXED);
                fVar.h1(i16);
                oVar.h(true);
            } else {
                oVar = null;
            }
        } else {
            oVar = null;
        }
        if (fVar.R() == X.e.b.WRAP_CONTENT) {
            o oVar6 = null;
            int i17 = 0;
            for (o oVar7 : arrayList7) {
                if (oVar7.d() != 0) {
                    oVar7.h(false);
                    int iF2 = oVar7.f(fVar.H1(), 1);
                    if (iF2 > i17) {
                        oVar6 = oVar7;
                        i17 = iF2;
                    }
                }
            }
            z10 = true;
            if (oVar6 != null) {
                fVar.d1(X.e.b.FIXED);
                fVar.I0(i17);
                oVar6.h(true);
                oVar2 = oVar6;
            }
            if (oVar == null || oVar2 != null) {
                return z10;
            }
            return false;
        }
        z10 = true;
        oVar2 = null;
        if (oVar == null) {
        }
        return z10;
    }

    public static boolean d(X.e.b bVar, X.e.b bVar2, X.e.b bVar3, X.e.b bVar4) {
        X.e.b bVar5;
        X.e.b bVar6;
        X.e.b bVar7 = X.e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = X.e.b.WRAP_CONTENT) || (bVar3 == X.e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = X.e.b.WRAP_CONTENT) || (bVar4 == X.e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
