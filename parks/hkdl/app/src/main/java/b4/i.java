package b4;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class i {
    public static o a(a4.e eVar, int i6, ArrayList<o> arrayList, o oVar) {
        int iW1;
        int i7 = i6 == 0 ? eVar.S0 : eVar.T0;
        if (i7 != -1 && (oVar == null || i7 != oVar.f10007b)) {
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                o oVar2 = arrayList.get(i8);
                if (oVar2.c() == i7) {
                    if (oVar != null) {
                        oVar.g(i6, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                    break;
                }
            }
        } else if (i7 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if ((eVar instanceof a4.j) && (iW1 = ((a4.j) eVar).w1(i6)) != -1) {
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    o oVar3 = arrayList.get(i9);
                    if (oVar3.c() == iW1) {
                        oVar = oVar3;
                        break;
                    }
                }
            }
            if (oVar == null) {
                oVar = new o(i6);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(eVar)) {
            if (eVar instanceof a4.h) {
                a4.h hVar = (a4.h) eVar;
                hVar.v1().c(hVar.w1() == 0 ? 1 : 0, arrayList, oVar);
            }
            if (i6 == 0) {
                eVar.S0 = oVar.c();
                eVar.Q.c(i6, arrayList, oVar);
                eVar.S.c(i6, arrayList, oVar);
            } else {
                eVar.T0 = oVar.c();
                eVar.R.c(i6, arrayList, oVar);
                eVar.U.c(i6, arrayList, oVar);
                eVar.T.c(i6, arrayList, oVar);
            }
            eVar.X.c(i6, arrayList, oVar);
        }
        return oVar;
    }

    private static o b(ArrayList<o> arrayList, int i6) {
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            o oVar = arrayList.get(i7);
            if (i6 == oVar.f10007b) {
                return oVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0349  */
    public static boolean c(a4.f fVar, b.InterfaceC0143b interfaceC0143b) {
        o oVar;
        boolean z6;
        o oVar2;
        ArrayList<a4.e> arrayListV1 = fVar.v1();
        int size = arrayListV1.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            a4.e eVar = arrayListV1.get(i7);
            if (!d(fVar.C(), fVar.V(), eVar.C(), eVar.V()) || (eVar instanceof a4.g)) {
                return false;
            }
        }
        int i8 = 0;
        ArrayList arrayList = null;
        ArrayList<a4.j> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<a4.j> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i8 < size) {
            a4.e eVar2 = arrayListV1.get(i8);
            if (!d(fVar.C(), fVar.V(), eVar2.C(), eVar2.V())) {
                a4.f.X1(i6, eVar2, interfaceC0143b, fVar.f499z1, b.a.f9952k);
            }
            boolean z7 = eVar2 instanceof a4.h;
            if (z7) {
                a4.h hVar = (a4.h) eVar2;
                if (hVar.w1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(hVar);
                }
                if (hVar.w1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(hVar);
                }
            }
            if (eVar2 instanceof a4.j) {
                if (eVar2 instanceof a4.a) {
                    a4.a aVar = (a4.a) eVar2;
                    if (aVar.B1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(aVar);
                    }
                    if (aVar.B1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(aVar);
                    }
                } else {
                    a4.j jVar = (a4.j) eVar2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(jVar);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(jVar);
                }
            }
            if (eVar2.Q.f415f == null && eVar2.S.f415f == null && !z7 && !(eVar2 instanceof a4.a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(eVar2);
            }
            if (eVar2.R.f415f == null && eVar2.T.f415f == null && eVar2.U.f415f == null && !z7 && !(eVar2 instanceof a4.a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(eVar2);
            }
            i8++;
            i6 = 0;
        }
        ArrayList<o> arrayList7 = new ArrayList<>();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a((a4.h) it.next(), 0, arrayList7, null);
            }
        }
        o oVar3 = null;
        int i9 = 0;
        if (arrayList2 != null) {
            for (a4.j jVar2 : arrayList2) {
                o oVarA = a(jVar2, i9, arrayList7, oVar3);
                jVar2.v1(arrayList7, i9, oVarA);
                oVarA.b(arrayList7);
                oVar3 = null;
                i9 = 0;
            }
        }
        a4.d dVarQ = fVar.q(a4.d.b.LEFT);
        if (dVarQ.d() != null) {
            Iterator<a4.d> it2 = dVarQ.d().iterator();
            while (it2.hasNext()) {
                a(it2.next().f413d, 0, arrayList7, null);
            }
        }
        a4.d dVarQ2 = fVar.q(a4.d.b.RIGHT);
        if (dVarQ2.d() != null) {
            Iterator<a4.d> it3 = dVarQ2.d().iterator();
            while (it3.hasNext()) {
                a(it3.next().f413d, 0, arrayList7, null);
            }
        }
        a4.d dVarQ3 = fVar.q(a4.d.b.CENTER);
        if (dVarQ3.d() != null) {
            Iterator<a4.d> it4 = dVarQ3.d().iterator();
            while (it4.hasNext()) {
                a(it4.next().f413d, 0, arrayList7, null);
            }
        }
        o oVar4 = null;
        if (arrayList5 != null) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                a((a4.e) it5.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                a((a4.h) it6.next(), 1, arrayList7, null);
            }
        }
        int i10 = 1;
        if (arrayList4 != null) {
            for (a4.j jVar3 : arrayList4) {
                o oVarA2 = a(jVar3, i10, arrayList7, oVar4);
                jVar3.v1(arrayList7, i10, oVarA2);
                oVarA2.b(arrayList7);
                oVar4 = null;
                i10 = 1;
            }
        }
        a4.d dVarQ4 = fVar.q(a4.d.b.TOP);
        if (dVarQ4.d() != null) {
            Iterator<a4.d> it7 = dVarQ4.d().iterator();
            while (it7.hasNext()) {
                a(it7.next().f413d, 1, arrayList7, null);
            }
        }
        a4.d dVarQ5 = fVar.q(a4.d.b.BASELINE);
        if (dVarQ5.d() != null) {
            Iterator<a4.d> it8 = dVarQ5.d().iterator();
            while (it8.hasNext()) {
                a(it8.next().f413d, 1, arrayList7, null);
            }
        }
        a4.d dVarQ6 = fVar.q(a4.d.b.BOTTOM);
        if (dVarQ6.d() != null) {
            Iterator<a4.d> it9 = dVarQ6.d().iterator();
            while (it9.hasNext()) {
                a(it9.next().f413d, 1, arrayList7, null);
            }
        }
        a4.d dVarQ7 = fVar.q(a4.d.b.CENTER);
        if (dVarQ7.d() != null) {
            Iterator<a4.d> it10 = dVarQ7.d().iterator();
            while (it10.hasNext()) {
                a(it10.next().f413d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                a((a4.e) it11.next(), 1, arrayList7, null);
            }
        }
        for (int i11 = 0; i11 < size; i11++) {
            a4.e eVar3 = arrayListV1.get(i11);
            if (eVar3.u0()) {
                o oVarB = b(arrayList7, eVar3.S0);
                o oVarB2 = b(arrayList7, eVar3.T0);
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
        if (fVar.C() == a4.e.b.WRAP_CONTENT) {
            oVar = null;
            int i12 = 0;
            for (o oVar5 : arrayList7) {
                if (oVar5.d() != 1) {
                    oVar5.h(false);
                    int iF = oVar5.f(fVar.P1(), 0);
                    if (iF > i12) {
                        oVar = oVar5;
                        i12 = iF;
                    }
                }
            }
            if (oVar != null) {
                fVar.T0(a4.e.b.FIXED);
                fVar.o1(i12);
                oVar.h(true);
            } else {
                oVar = null;
            }
        } else {
            oVar = null;
        }
        if (fVar.V() == a4.e.b.WRAP_CONTENT) {
            o oVar6 = null;
            int i13 = 0;
            for (o oVar7 : arrayList7) {
                if (oVar7.d() != 0) {
                    oVar7.h(false);
                    int iF2 = oVar7.f(fVar.P1(), 1);
                    if (iF2 > i13) {
                        oVar6 = oVar7;
                        i13 = iF2;
                    }
                }
            }
            z6 = true;
            if (oVar6 != null) {
                fVar.k1(a4.e.b.FIXED);
                fVar.P0(i13);
                oVar6.h(true);
                oVar2 = oVar6;
            }
            if (oVar == null || oVar2 != null) {
                return z6;
            }
            return false;
        }
        z6 = true;
        oVar2 = null;
        if (oVar == null) {
        }
        return z6;
    }

    public static boolean d(a4.e.b bVar, a4.e.b bVar2, a4.e.b bVar3, a4.e.b bVar4) {
        a4.e.b bVar5;
        a4.e.b bVar6;
        a4.e.b bVar7 = a4.e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = a4.e.b.WRAP_CONTENT) || (bVar3 == a4.e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = a4.e.b.WRAP_CONTENT) || (bVar4 == a4.e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
