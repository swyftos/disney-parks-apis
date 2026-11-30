package b4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a4.f f9967a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a4.f f9970d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9968b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9969c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<p> f9971e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<m> f9972f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0143b f9973g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f9974h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<m> f9975i = new ArrayList<>();

    public e(a4.f fVar) {
        this.f9967a = fVar;
        this.f9970d = fVar;
    }

    private void a(f fVar, int i6, int i7, f fVar2, ArrayList<m> arrayList, m mVar) {
        e eVar;
        int i8;
        f fVar3;
        ArrayList<m> arrayList2;
        p pVar = fVar.f9979d;
        if (pVar.f10022c == null) {
            a4.f fVar4 = this.f9967a;
            if (pVar == fVar4.f428e || pVar == fVar4.f430f) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i7);
                arrayList.add(mVar);
            }
            m mVar2 = mVar;
            pVar.f10022c = mVar2;
            mVar2.a(pVar);
            for (d dVar : pVar.f10027h.f9986k) {
                if (dVar instanceof f) {
                    eVar = this;
                    i8 = i6;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    eVar.a((f) dVar, i8, 0, fVar3, arrayList2, mVar2);
                } else {
                    eVar = this;
                    i8 = i6;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                this = eVar;
                i6 = i8;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            e eVar2 = this;
            int i9 = i6;
            f fVar5 = fVar2;
            ArrayList<m> arrayList3 = arrayList;
            for (d dVar2 : pVar.f10028i.f9986k) {
                if (dVar2 instanceof f) {
                    eVar2.a((f) dVar2, i9, 1, fVar5, arrayList3, mVar2);
                }
            }
            if (i9 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f10002k.f9986k) {
                    if (dVar3 instanceof f) {
                        eVar2.a((f) dVar3, i9, 2, fVar5, arrayList3, mVar2);
                    }
                }
            }
            for (f fVar6 : pVar.f10027h.f9987l) {
                if (fVar6 == fVar5) {
                    mVar2.f9996b = true;
                }
                eVar2.a(fVar6, i9, 0, fVar5, arrayList3, mVar2);
            }
            for (f fVar7 : pVar.f10028i.f9987l) {
                if (fVar7 == fVar5) {
                    mVar2.f9996b = true;
                }
                eVar2.a(fVar7, i9, 1, fVar5, arrayList3, mVar2);
            }
            if (i9 == 1 && (pVar instanceof n)) {
                Iterator<f> it = ((n) pVar).f10002k.f9987l.iterator();
                while (it.hasNext()) {
                    eVar2.a(it.next(), i9, 2, fVar5, arrayList3, mVar2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private boolean b(a4.f fVar) {
        a4.e.b bVar;
        int i6;
        char c7;
        a4.e.b bVar2;
        a4.e.b bVar3;
        a4.e.b bVar4;
        a4.e.b bVar5;
        for (a4.e eVar : fVar.V0) {
            a4.e.b[] bVarArr = eVar.f423b0;
            a4.e.b bVar6 = bVarArr[0];
            a4.e.b bVar7 = bVarArr[1];
            if (eVar.X() == 8) {
                eVar.f420a = true;
            } else {
                if (eVar.B < 1.0f && bVar6 == a4.e.b.MATCH_CONSTRAINT) {
                    eVar.f464w = 2;
                }
                if (eVar.E < 1.0f && bVar7 == a4.e.b.MATCH_CONSTRAINT) {
                    eVar.f466x = 2;
                }
                if (eVar.x() > 0.0f) {
                    a4.e.b bVar8 = a4.e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == a4.e.b.WRAP_CONTENT || bVar7 == a4.e.b.FIXED)) {
                        eVar.f464w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == a4.e.b.WRAP_CONTENT || bVar6 == a4.e.b.FIXED)) {
                        eVar.f466x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (eVar.f464w == 0) {
                            eVar.f464w = 3;
                        }
                        if (eVar.f466x == 0) {
                            eVar.f466x = 3;
                        }
                    }
                }
                a4.e.b bVar9 = a4.e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar.f464w == 1 && (eVar.Q.f415f == null || eVar.S.f415f == null)) {
                    bVar6 = a4.e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && eVar.f466x == 1 && (eVar.R.f415f == null || eVar.T.f415f == null)) {
                    bVar7 = a4.e.b.WRAP_CONTENT;
                }
                l lVar = eVar.f428e;
                lVar.f10023d = bVar6;
                int i7 = eVar.f464w;
                lVar.f10020a = i7;
                n nVar = eVar.f430f;
                nVar.f10023d = bVar7;
                int i8 = eVar.f466x;
                nVar.f10020a = i8;
                a4.e.b bVar10 = a4.e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == a4.e.b.FIXED || bVar6 == a4.e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == a4.e.b.FIXED || bVar7 == a4.e.b.WRAP_CONTENT)) {
                    a4.e.b bVar11 = bVar7;
                    a4.e.b bVar12 = bVar6;
                    int iY = eVar.Y();
                    if (bVar12 == bVar10) {
                        iY = (fVar.Y() - eVar.Q.f416g) - eVar.S.f416g;
                        bVar12 = a4.e.b.FIXED;
                    }
                    int i9 = iY;
                    int iZ = eVar.z();
                    if (bVar11 == bVar10) {
                        iZ = (fVar.z() - eVar.R.f416g) - eVar.T.f416g;
                        bVar11 = a4.e.b.FIXED;
                    }
                    l(eVar, bVar12, i9, bVar11, iZ);
                    eVar.f428e.f10024e.d(eVar.Y());
                    eVar.f430f.f10024e.d(eVar.z());
                    eVar.f420a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        a4.e.b bVar13 = a4.e.b.WRAP_CONTENT;
                        c7 = 0;
                        if (bVar7 != bVar13 && bVar7 != a4.e.b.FIXED) {
                            bVar = bVar7;
                            i6 = 3;
                        } else if (i7 == 3) {
                            if (bVar7 == bVar13) {
                                l(eVar, bVar13, 0, bVar13, 0);
                            }
                            int iZ2 = eVar.z();
                            int i10 = (int) ((iZ2 * eVar.f431f0) + 0.5f);
                            a4.e.b bVar14 = a4.e.b.FIXED;
                            l(eVar, bVar14, i10, bVar14, iZ2);
                            eVar.f428e.f10024e.d(eVar.Y());
                            eVar.f430f.f10024e.d(eVar.z());
                            eVar.f420a = true;
                        } else if (i7 == 1) {
                            l(eVar, bVar13, 0, bVar7, 0);
                            eVar.f428e.f10024e.f9988m = eVar.Y();
                        } else {
                            bVar = bVar7;
                            i6 = 3;
                            if (i7 == 2) {
                                a4.e.b bVar15 = fVar.f423b0[0];
                                a4.e.b bVar16 = a4.e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    l(eVar, bVar16, (int) ((eVar.B * fVar.Y()) + 0.5f), bVar, eVar.z());
                                    eVar.f428e.f10024e.d(eVar.Y());
                                    eVar.f430f.f10024e.d(eVar.z());
                                    eVar.f420a = true;
                                }
                            } else {
                                a4.d[] dVarArr = eVar.Y;
                                if (dVarArr[0].f415f == null || dVarArr[1].f415f == null) {
                                    l(eVar, bVar13, 0, bVar, 0);
                                    eVar.f428e.f10024e.d(eVar.Y());
                                    eVar.f430f.f10024e.d(eVar.z());
                                    eVar.f420a = true;
                                } else if (bVar == bVar2 || !(bVar6 == (bVar4 = a4.e.b.WRAP_CONTENT) || bVar6 == a4.e.b.FIXED)) {
                                    bVar3 = bVar6;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i7 == 1 || i8 == 1) {
                                            a4.e.b bVar17 = a4.e.b.WRAP_CONTENT;
                                            l(eVar, bVar17, 0, bVar17, 0);
                                            eVar.f428e.f10024e.f9988m = eVar.Y();
                                            eVar.f430f.f10024e.f9988m = eVar.z();
                                        } else if (i8 == 2 && i7 == 2) {
                                            a4.e.b[] bVarArr2 = fVar.f423b0;
                                            a4.e.b bVar18 = bVarArr2[c7];
                                            a4.e.b bVar19 = a4.e.b.FIXED;
                                            if (bVar18 == bVar19 && bVarArr2[1] == bVar19) {
                                                l(eVar, bVar19, (int) ((eVar.B * fVar.Y()) + 0.5f), bVar19, (int) ((eVar.E * fVar.z()) + 0.5f));
                                                eVar.f428e.f10024e.d(eVar.Y());
                                                eVar.f430f.f10024e.d(eVar.z());
                                                eVar.f420a = true;
                                            }
                                        }
                                    }
                                } else if (i8 == i6) {
                                    if (bVar6 == bVar4) {
                                        l(eVar, bVar4, 0, bVar4, 0);
                                    }
                                    int iY2 = eVar.Y();
                                    float f6 = eVar.f431f0;
                                    if (eVar.y() == -1) {
                                        f6 = 1.0f / f6;
                                    }
                                    a4.e.b bVar20 = a4.e.b.FIXED;
                                    l(eVar, bVar20, iY2, bVar20, (int) ((iY2 * f6) + 0.5f));
                                    eVar.f428e.f10024e.d(eVar.Y());
                                    eVar.f430f.f10024e.d(eVar.z());
                                    eVar.f420a = true;
                                } else if (i8 == 1) {
                                    l(eVar, bVar6, 0, bVar4, 0);
                                    eVar.f430f.f10024e.f9988m = eVar.z();
                                } else {
                                    bVar3 = bVar6;
                                    if (i8 == 2) {
                                        a4.e.b bVar21 = fVar.f423b0[1];
                                        bVar5 = bVar;
                                        a4.e.b bVar22 = a4.e.b.FIXED;
                                        if (bVar21 == bVar22 || bVar21 == bVar10) {
                                            l(eVar, bVar3, eVar.Y(), bVar22, (int) ((eVar.E * fVar.z()) + 0.5f));
                                            eVar.f428e.f10024e.d(eVar.Y());
                                            eVar.f430f.f10024e.d(eVar.z());
                                            eVar.f420a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar5 = bVar;
                                        a4.d[] dVarArr2 = eVar.Y;
                                        if (dVarArr2[2].f415f == null || dVarArr2[i6].f415f == null) {
                                            l(eVar, bVar4, 0, bVar5, 0);
                                            eVar.f428e.f10024e.d(eVar.Y());
                                            eVar.f430f.f10024e.d(eVar.z());
                                            eVar.f420a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        bVar = bVar7;
                        i6 = 3;
                        c7 = 0;
                        bVar2 = bVar9;
                    }
                    if (bVar == bVar2) {
                    }
                    bVar3 = bVar6;
                    if (bVar3 != bVar2) {
                    }
                }
            }
        }
        return false;
    }

    private int e(a4.f fVar, int i6) {
        int size = this.f9975i.size();
        long jMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            jMax = Math.max(jMax, this.f9975i.get(i7).b(fVar, i6));
        }
        return (int) jMax;
    }

    private void i(p pVar, int i6, ArrayList<m> arrayList) {
        for (d dVar : pVar.f10027h.f9986k) {
            if (dVar instanceof f) {
                a((f) dVar, i6, 0, pVar.f10028i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f10027h, i6, 0, pVar.f10028i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f10028i.f9986k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i6, 1, pVar.f10027h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f10028i, i6, 1, pVar.f10027h, arrayList, null);
            }
        }
        int i7 = i6;
        if (i7 == 1) {
            for (d dVar3 : ((n) pVar).f10002k.f9986k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i7, 2, null, arrayList, null);
                }
                i7 = i6;
            }
        }
    }

    private void l(a4.e eVar, a4.e.b bVar, int i6, a4.e.b bVar2, int i7) {
        b.a aVar = this.f9974h;
        aVar.f9955a = bVar;
        aVar.f9956b = bVar2;
        aVar.f9957c = i6;
        aVar.f9958d = i7;
        this.f9973g.a(eVar, aVar);
        eVar.o1(this.f9974h.f9959e);
        eVar.P0(this.f9974h.f9960f);
        eVar.O0(this.f9974h.f9962h);
        eVar.E0(this.f9974h.f9961g);
    }

    public void c() {
        d(this.f9971e);
        this.f9975i.clear();
        m.f9994h = 0;
        i(this.f9967a.f428e, 0, this.f9975i);
        i(this.f9967a.f430f, 1, this.f9975i);
        this.f9968b = false;
    }

    public void d(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f9970d.f428e.f();
        this.f9970d.f430f.f();
        arrayList.add(this.f9970d.f428e);
        arrayList.add(this.f9970d.f430f);
        HashSet hashSet = null;
        for (a4.e eVar : this.f9970d.V0) {
            if (eVar instanceof a4.h) {
                arrayList.add(new j(eVar));
            } else {
                if (eVar.k0()) {
                    if (eVar.f424c == null) {
                        eVar.f424c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f424c);
                } else {
                    arrayList.add(eVar.f428e);
                }
                if (eVar.m0()) {
                    if (eVar.f426d == null) {
                        eVar.f426d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f426d);
                } else {
                    arrayList.add(eVar.f430f);
                }
                if (eVar instanceof a4.j) {
                    arrayList.add(new k(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (p pVar : arrayList) {
            if (pVar.f10021b != this.f9970d) {
                pVar.d();
            }
        }
    }

    public boolean f(boolean z6) {
        boolean z7;
        boolean z8 = false;
        if (this.f9968b || this.f9969c) {
            for (a4.e eVar : this.f9967a.V0) {
                eVar.p();
                eVar.f420a = false;
                eVar.f428e.r();
                eVar.f430f.q();
            }
            this.f9967a.p();
            a4.f fVar = this.f9967a;
            fVar.f420a = false;
            fVar.f428e.r();
            this.f9967a.f430f.q();
            this.f9969c = false;
        }
        if (b(this.f9970d)) {
            return false;
        }
        this.f9967a.q1(0);
        this.f9967a.r1(0);
        a4.e.b bVarW = this.f9967a.w(0);
        a4.e.b bVarW2 = this.f9967a.w(1);
        if (this.f9968b) {
            c();
        }
        int iZ = this.f9967a.Z();
        int iA0 = this.f9967a.a0();
        this.f9967a.f428e.f10027h.d(iZ);
        this.f9967a.f430f.f10027h.d(iA0);
        m();
        a4.e.b bVar = a4.e.b.WRAP_CONTENT;
        if (bVarW == bVar || bVarW2 == bVar) {
            if (z6) {
                Iterator<p> it = this.f9971e.iterator();
                while (it.hasNext()) {
                    if (!it.next().m()) {
                        z6 = false;
                        break;
                    }
                }
            }
            if (z6 && bVarW == a4.e.b.WRAP_CONTENT) {
                this.f9967a.T0(a4.e.b.FIXED);
                a4.f fVar2 = this.f9967a;
                fVar2.o1(e(fVar2, 0));
                a4.f fVar3 = this.f9967a;
                fVar3.f428e.f10024e.d(fVar3.Y());
            }
            if (z6 && bVarW2 == a4.e.b.WRAP_CONTENT) {
                this.f9967a.k1(a4.e.b.FIXED);
                a4.f fVar4 = this.f9967a;
                fVar4.P0(e(fVar4, 1));
                a4.f fVar5 = this.f9967a;
                fVar5.f430f.f10024e.d(fVar5.z());
            }
        }
        a4.f fVar6 = this.f9967a;
        a4.e.b bVar2 = fVar6.f423b0[0];
        a4.e.b bVar3 = a4.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == a4.e.b.MATCH_PARENT) {
            int iY = fVar6.Y() + iZ;
            this.f9967a.f428e.f10028i.d(iY);
            this.f9967a.f428e.f10024e.d(iY - iZ);
            m();
            a4.f fVar7 = this.f9967a;
            a4.e.b bVar4 = fVar7.f423b0[1];
            if (bVar4 == bVar3 || bVar4 == a4.e.b.MATCH_PARENT) {
                int iZ2 = fVar7.z() + iA0;
                this.f9967a.f430f.f10028i.d(iZ2);
                this.f9967a.f430f.f10024e.d(iZ2 - iA0);
            }
            m();
            z7 = true;
        } else {
            z7 = false;
        }
        for (p pVar : this.f9971e) {
            if (pVar.f10021b != this.f9967a || pVar.f10026g) {
                pVar.e();
            }
        }
        for (p pVar2 : this.f9971e) {
            if (z7 || pVar2.f10021b != this.f9967a) {
                if (!pVar2.f10027h.f9985j || ((!pVar2.f10028i.f9985j && !(pVar2 instanceof j)) || (!pVar2.f10024e.f9985j && !(pVar2 instanceof c) && !(pVar2 instanceof j)))) {
                    this.f9967a.T0(bVarW);
                    this.f9967a.k1(bVarW2);
                    return z8;
                }
            }
        }
        z8 = true;
        this.f9967a.T0(bVarW);
        this.f9967a.k1(bVarW2);
        return z8;
    }

    public boolean g(boolean z6) {
        if (this.f9968b) {
            for (a4.e eVar : this.f9967a.V0) {
                eVar.p();
                eVar.f420a = false;
                l lVar = eVar.f428e;
                lVar.f10024e.f9985j = false;
                lVar.f10026g = false;
                lVar.r();
                n nVar = eVar.f430f;
                nVar.f10024e.f9985j = false;
                nVar.f10026g = false;
                nVar.q();
            }
            this.f9967a.p();
            a4.f fVar = this.f9967a;
            fVar.f420a = false;
            l lVar2 = fVar.f428e;
            lVar2.f10024e.f9985j = false;
            lVar2.f10026g = false;
            lVar2.r();
            n nVar2 = this.f9967a.f430f;
            nVar2.f10024e.f9985j = false;
            nVar2.f10026g = false;
            nVar2.q();
            c();
        }
        if (b(this.f9970d)) {
            return false;
        }
        this.f9967a.q1(0);
        this.f9967a.r1(0);
        this.f9967a.f428e.f10027h.d(0);
        this.f9967a.f430f.f10027h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z6, int i6) {
        boolean z7;
        a4.e.b bVar;
        boolean z8 = false;
        a4.e.b bVarW = this.f9967a.w(0);
        a4.e.b bVarW2 = this.f9967a.w(1);
        int iZ = this.f9967a.Z();
        int iA0 = this.f9967a.a0();
        if (z6 && (bVarW == (bVar = a4.e.b.WRAP_CONTENT) || bVarW2 == bVar)) {
            for (p pVar : this.f9971e) {
                if (pVar.f10025f == i6 && !pVar.m()) {
                    z6 = false;
                    break;
                }
            }
            if (i6 == 0) {
                if (z6 && bVarW == a4.e.b.WRAP_CONTENT) {
                    this.f9967a.T0(a4.e.b.FIXED);
                    a4.f fVar = this.f9967a;
                    fVar.o1(e(fVar, 0));
                    a4.f fVar2 = this.f9967a;
                    fVar2.f428e.f10024e.d(fVar2.Y());
                }
            } else if (z6 && bVarW2 == a4.e.b.WRAP_CONTENT) {
                this.f9967a.k1(a4.e.b.FIXED);
                a4.f fVar3 = this.f9967a;
                fVar3.P0(e(fVar3, 1));
                a4.f fVar4 = this.f9967a;
                fVar4.f430f.f10024e.d(fVar4.z());
            }
        }
        if (i6 == 0) {
            a4.f fVar5 = this.f9967a;
            a4.e.b bVar2 = fVar5.f423b0[0];
            if (bVar2 == a4.e.b.FIXED || bVar2 == a4.e.b.MATCH_PARENT) {
                int iY = fVar5.Y() + iZ;
                this.f9967a.f428e.f10028i.d(iY);
                this.f9967a.f428e.f10024e.d(iY - iZ);
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            a4.f fVar6 = this.f9967a;
            a4.e.b bVar3 = fVar6.f423b0[1];
            if (bVar3 == a4.e.b.FIXED || bVar3 == a4.e.b.MATCH_PARENT) {
                int iZ2 = fVar6.z() + iA0;
                this.f9967a.f430f.f10028i.d(iZ2);
                this.f9967a.f430f.f10024e.d(iZ2 - iA0);
                z7 = true;
            } else {
                z7 = false;
            }
        }
        m();
        for (p pVar2 : this.f9971e) {
            if (pVar2.f10025f == i6 && (pVar2.f10021b != this.f9967a || pVar2.f10026g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : this.f9971e) {
            if (pVar3.f10025f == i6 && (z7 || pVar3.f10021b != this.f9967a)) {
                if (!pVar3.f10027h.f9985j || !pVar3.f10028i.f9985j || (!(pVar3 instanceof c) && !pVar3.f10024e.f9985j)) {
                    this.f9967a.T0(bVarW);
                    this.f9967a.k1(bVarW2);
                    return z8;
                }
            }
        }
        z8 = true;
        this.f9967a.T0(bVarW);
        this.f9967a.k1(bVarW2);
        return z8;
    }

    public void j() {
        this.f9968b = true;
    }

    public void k() {
        this.f9969c = true;
    }

    public void m() {
        e eVar;
        g gVar;
        for (a4.e eVar2 : this.f9967a.V0) {
            if (!eVar2.f420a) {
                a4.e.b[] bVarArr = eVar2.f423b0;
                boolean z6 = false;
                a4.e.b bVar = bVarArr[0];
                a4.e.b bVar2 = bVarArr[1];
                int i6 = eVar2.f464w;
                int i7 = eVar2.f466x;
                a4.e.b bVar3 = a4.e.b.WRAP_CONTENT;
                boolean z7 = bVar == bVar3 || (bVar == a4.e.b.MATCH_CONSTRAINT && i6 == 1);
                if (bVar2 == bVar3 || (bVar2 == a4.e.b.MATCH_CONSTRAINT && i7 == 1)) {
                    z6 = true;
                }
                g gVar2 = eVar2.f428e.f10024e;
                boolean z8 = gVar2.f9985j;
                g gVar3 = eVar2.f430f.f10024e;
                boolean z9 = gVar3.f9985j;
                if (z8 && z9) {
                    a4.e.b bVar4 = a4.e.b.FIXED;
                    eVar = this;
                    eVar.l(eVar2, bVar4, gVar2.f9982g, bVar4, gVar3.f9982g);
                    eVar2.f420a = true;
                } else if (z8 && z6) {
                    eVar = this;
                    eVar.l(eVar2, a4.e.b.FIXED, gVar2.f9982g, bVar3, gVar3.f9982g);
                    if (bVar2 == a4.e.b.MATCH_CONSTRAINT) {
                        eVar2.f430f.f10024e.f9988m = eVar2.z();
                    } else {
                        eVar2.f430f.f10024e.d(eVar2.z());
                        eVar2.f420a = true;
                    }
                } else {
                    eVar = this;
                    if (z9 && z7) {
                        eVar.l(eVar2, bVar3, gVar2.f9982g, a4.e.b.FIXED, gVar3.f9982g);
                        if (bVar == a4.e.b.MATCH_CONSTRAINT) {
                            eVar2.f428e.f10024e.f9988m = eVar2.Y();
                        } else {
                            eVar2.f428e.f10024e.d(eVar2.Y());
                            eVar2.f420a = true;
                        }
                    }
                }
                if (eVar2.f420a && (gVar = eVar2.f430f.f10003l) != null) {
                    gVar.d(eVar2.r());
                }
                this = eVar;
            }
        }
    }

    public void n(b.InterfaceC0143b interfaceC0143b) {
        this.f9973g = interfaceC0143b;
    }
}
