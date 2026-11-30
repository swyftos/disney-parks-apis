package f4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e4.f f11202a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e4.f f11205d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11203b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11204c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<p> f11206e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<m> f11207f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0152b f11208g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f11209h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<m> f11210i = new ArrayList<>();

    public e(e4.f fVar) {
        this.f11202a = fVar;
        this.f11205d = fVar;
    }

    private void a(f fVar, int i6, int i7, f fVar2, ArrayList<m> arrayList, m mVar) {
        e eVar;
        int i8;
        f fVar3;
        ArrayList<m> arrayList2;
        p pVar = fVar.f11214d;
        if (pVar.f11257c == null) {
            e4.f fVar4 = this.f11202a;
            if (pVar == fVar4.f10977e || pVar == fVar4.f10979f) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i7);
                arrayList.add(mVar);
            }
            m mVar2 = mVar;
            pVar.f11257c = mVar2;
            mVar2.a(pVar);
            for (d dVar : pVar.f11262h.f11221k) {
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
            for (d dVar2 : pVar.f11263i.f11221k) {
                if (dVar2 instanceof f) {
                    eVar2.a((f) dVar2, i9, 1, fVar5, arrayList3, mVar2);
                }
            }
            if (i9 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f11237k.f11221k) {
                    if (dVar3 instanceof f) {
                        eVar2.a((f) dVar3, i9, 2, fVar5, arrayList3, mVar2);
                    }
                }
            }
            for (f fVar6 : pVar.f11262h.f11222l) {
                if (fVar6 == fVar5) {
                    mVar2.f11231b = true;
                }
                eVar2.a(fVar6, i9, 0, fVar5, arrayList3, mVar2);
            }
            for (f fVar7 : pVar.f11263i.f11222l) {
                if (fVar7 == fVar5) {
                    mVar2.f11231b = true;
                }
                eVar2.a(fVar7, i9, 1, fVar5, arrayList3, mVar2);
            }
            if (i9 == 1 && (pVar instanceof n)) {
                Iterator<f> it = ((n) pVar).f11237k.f11222l.iterator();
                while (it.hasNext()) {
                    eVar2.a(it.next(), i9, 2, fVar5, arrayList3, mVar2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private boolean b(e4.f fVar) {
        e4.e.b bVar;
        int i6;
        char c6;
        e4.e.b bVar2;
        e4.e.b bVar3;
        e4.e.b bVar4;
        e4.e.b bVar5;
        for (e4.e eVar : fVar.V0) {
            e4.e.b[] bVarArr = eVar.f10972b0;
            e4.e.b bVar6 = bVarArr[0];
            e4.e.b bVar7 = bVarArr[1];
            if (eVar.X() == 8) {
                eVar.f10969a = true;
            } else {
                if (eVar.B < 1.0f && bVar6 == e4.e.b.MATCH_CONSTRAINT) {
                    eVar.f11013w = 2;
                }
                if (eVar.E < 1.0f && bVar7 == e4.e.b.MATCH_CONSTRAINT) {
                    eVar.f11015x = 2;
                }
                if (eVar.x() > 0.0f) {
                    e4.e.b bVar8 = e4.e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == e4.e.b.WRAP_CONTENT || bVar7 == e4.e.b.FIXED)) {
                        eVar.f11013w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == e4.e.b.WRAP_CONTENT || bVar6 == e4.e.b.FIXED)) {
                        eVar.f11015x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (eVar.f11013w == 0) {
                            eVar.f11013w = 3;
                        }
                        if (eVar.f11015x == 0) {
                            eVar.f11015x = 3;
                        }
                    }
                }
                e4.e.b bVar9 = e4.e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar.f11013w == 1 && (eVar.Q.f10964f == null || eVar.S.f10964f == null)) {
                    bVar6 = e4.e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && eVar.f11015x == 1 && (eVar.R.f10964f == null || eVar.T.f10964f == null)) {
                    bVar7 = e4.e.b.WRAP_CONTENT;
                }
                l lVar = eVar.f10977e;
                lVar.f11258d = bVar6;
                int i7 = eVar.f11013w;
                lVar.f11255a = i7;
                n nVar = eVar.f10979f;
                nVar.f11258d = bVar7;
                int i8 = eVar.f11015x;
                nVar.f11255a = i8;
                e4.e.b bVar10 = e4.e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == e4.e.b.FIXED || bVar6 == e4.e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == e4.e.b.FIXED || bVar7 == e4.e.b.WRAP_CONTENT)) {
                    e4.e.b bVar11 = bVar7;
                    e4.e.b bVar12 = bVar6;
                    int iY = eVar.Y();
                    if (bVar12 == bVar10) {
                        iY = (fVar.Y() - eVar.Q.f10965g) - eVar.S.f10965g;
                        bVar12 = e4.e.b.FIXED;
                    }
                    int i9 = iY;
                    int iZ = eVar.z();
                    if (bVar11 == bVar10) {
                        iZ = (fVar.z() - eVar.R.f10965g) - eVar.T.f10965g;
                        bVar11 = e4.e.b.FIXED;
                    }
                    l(eVar, bVar12, i9, bVar11, iZ);
                    eVar.f10977e.f11259e.d(eVar.Y());
                    eVar.f10979f.f11259e.d(eVar.z());
                    eVar.f10969a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        e4.e.b bVar13 = e4.e.b.WRAP_CONTENT;
                        c6 = 0;
                        if (bVar7 != bVar13 && bVar7 != e4.e.b.FIXED) {
                            bVar = bVar7;
                            i6 = 3;
                        } else if (i7 == 3) {
                            if (bVar7 == bVar13) {
                                l(eVar, bVar13, 0, bVar13, 0);
                            }
                            int iZ2 = eVar.z();
                            int i10 = (int) ((iZ2 * eVar.f10980f0) + 0.5f);
                            e4.e.b bVar14 = e4.e.b.FIXED;
                            l(eVar, bVar14, i10, bVar14, iZ2);
                            eVar.f10977e.f11259e.d(eVar.Y());
                            eVar.f10979f.f11259e.d(eVar.z());
                            eVar.f10969a = true;
                        } else if (i7 == 1) {
                            l(eVar, bVar13, 0, bVar7, 0);
                            eVar.f10977e.f11259e.f11223m = eVar.Y();
                        } else {
                            bVar = bVar7;
                            i6 = 3;
                            if (i7 == 2) {
                                e4.e.b bVar15 = fVar.f10972b0[0];
                                e4.e.b bVar16 = e4.e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    l(eVar, bVar16, (int) ((eVar.B * fVar.Y()) + 0.5f), bVar, eVar.z());
                                    eVar.f10977e.f11259e.d(eVar.Y());
                                    eVar.f10979f.f11259e.d(eVar.z());
                                    eVar.f10969a = true;
                                }
                            } else {
                                e4.d[] dVarArr = eVar.Y;
                                if (dVarArr[0].f10964f == null || dVarArr[1].f10964f == null) {
                                    l(eVar, bVar13, 0, bVar, 0);
                                    eVar.f10977e.f11259e.d(eVar.Y());
                                    eVar.f10979f.f11259e.d(eVar.z());
                                    eVar.f10969a = true;
                                } else if (bVar == bVar2 || !(bVar6 == (bVar4 = e4.e.b.WRAP_CONTENT) || bVar6 == e4.e.b.FIXED)) {
                                    bVar3 = bVar6;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i7 == 1 || i8 == 1) {
                                            e4.e.b bVar17 = e4.e.b.WRAP_CONTENT;
                                            l(eVar, bVar17, 0, bVar17, 0);
                                            eVar.f10977e.f11259e.f11223m = eVar.Y();
                                            eVar.f10979f.f11259e.f11223m = eVar.z();
                                        } else if (i8 == 2 && i7 == 2) {
                                            e4.e.b[] bVarArr2 = fVar.f10972b0;
                                            e4.e.b bVar18 = bVarArr2[c6];
                                            e4.e.b bVar19 = e4.e.b.FIXED;
                                            if (bVar18 == bVar19 && bVarArr2[1] == bVar19) {
                                                l(eVar, bVar19, (int) ((eVar.B * fVar.Y()) + 0.5f), bVar19, (int) ((eVar.E * fVar.z()) + 0.5f));
                                                eVar.f10977e.f11259e.d(eVar.Y());
                                                eVar.f10979f.f11259e.d(eVar.z());
                                                eVar.f10969a = true;
                                            }
                                        }
                                    }
                                } else if (i8 == i6) {
                                    if (bVar6 == bVar4) {
                                        l(eVar, bVar4, 0, bVar4, 0);
                                    }
                                    int iY2 = eVar.Y();
                                    float f6 = eVar.f10980f0;
                                    if (eVar.y() == -1) {
                                        f6 = 1.0f / f6;
                                    }
                                    e4.e.b bVar20 = e4.e.b.FIXED;
                                    l(eVar, bVar20, iY2, bVar20, (int) ((iY2 * f6) + 0.5f));
                                    eVar.f10977e.f11259e.d(eVar.Y());
                                    eVar.f10979f.f11259e.d(eVar.z());
                                    eVar.f10969a = true;
                                } else if (i8 == 1) {
                                    l(eVar, bVar6, 0, bVar4, 0);
                                    eVar.f10979f.f11259e.f11223m = eVar.z();
                                } else {
                                    bVar3 = bVar6;
                                    if (i8 == 2) {
                                        e4.e.b bVar21 = fVar.f10972b0[1];
                                        bVar5 = bVar;
                                        e4.e.b bVar22 = e4.e.b.FIXED;
                                        if (bVar21 == bVar22 || bVar21 == bVar10) {
                                            l(eVar, bVar3, eVar.Y(), bVar22, (int) ((eVar.E * fVar.z()) + 0.5f));
                                            eVar.f10977e.f11259e.d(eVar.Y());
                                            eVar.f10979f.f11259e.d(eVar.z());
                                            eVar.f10969a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar5 = bVar;
                                        e4.d[] dVarArr2 = eVar.Y;
                                        if (dVarArr2[2].f10964f == null || dVarArr2[i6].f10964f == null) {
                                            l(eVar, bVar4, 0, bVar5, 0);
                                            eVar.f10977e.f11259e.d(eVar.Y());
                                            eVar.f10979f.f11259e.d(eVar.z());
                                            eVar.f10969a = true;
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
                        c6 = 0;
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

    private int e(e4.f fVar, int i6) {
        int size = this.f11210i.size();
        long jMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            jMax = Math.max(jMax, this.f11210i.get(i7).b(fVar, i6));
        }
        return (int) jMax;
    }

    private void i(p pVar, int i6, ArrayList<m> arrayList) {
        for (d dVar : pVar.f11262h.f11221k) {
            if (dVar instanceof f) {
                a((f) dVar, i6, 0, pVar.f11263i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f11262h, i6, 0, pVar.f11263i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f11263i.f11221k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i6, 1, pVar.f11262h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f11263i, i6, 1, pVar.f11262h, arrayList, null);
            }
        }
        int i7 = i6;
        if (i7 == 1) {
            for (d dVar3 : ((n) pVar).f11237k.f11221k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i7, 2, null, arrayList, null);
                }
                i7 = i6;
            }
        }
    }

    private void l(e4.e eVar, e4.e.b bVar, int i6, e4.e.b bVar2, int i7) {
        b.a aVar = this.f11209h;
        aVar.f11190a = bVar;
        aVar.f11191b = bVar2;
        aVar.f11192c = i6;
        aVar.f11193d = i7;
        this.f11208g.b(eVar, aVar);
        eVar.o1(this.f11209h.f11194e);
        eVar.P0(this.f11209h.f11195f);
        eVar.O0(this.f11209h.f11197h);
        eVar.E0(this.f11209h.f11196g);
    }

    public void c() {
        d(this.f11206e);
        this.f11210i.clear();
        m.f11229h = 0;
        i(this.f11202a.f10977e, 0, this.f11210i);
        i(this.f11202a.f10979f, 1, this.f11210i);
        this.f11203b = false;
    }

    public void d(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f11205d.f10977e.f();
        this.f11205d.f10979f.f();
        arrayList.add(this.f11205d.f10977e);
        arrayList.add(this.f11205d.f10979f);
        HashSet hashSet = null;
        for (e4.e eVar : this.f11205d.V0) {
            if (eVar instanceof e4.h) {
                arrayList.add(new j(eVar));
            } else {
                if (eVar.k0()) {
                    if (eVar.f10973c == null) {
                        eVar.f10973c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f10973c);
                } else {
                    arrayList.add(eVar.f10977e);
                }
                if (eVar.m0()) {
                    if (eVar.f10975d == null) {
                        eVar.f10975d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f10975d);
                } else {
                    arrayList.add(eVar.f10979f);
                }
                if (eVar instanceof e4.j) {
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
            if (pVar.f11256b != this.f11205d) {
                pVar.d();
            }
        }
    }

    public boolean f(boolean z5) {
        boolean z6;
        boolean z7 = false;
        if (this.f11203b || this.f11204c) {
            for (e4.e eVar : this.f11202a.V0) {
                eVar.p();
                eVar.f10969a = false;
                eVar.f10977e.r();
                eVar.f10979f.q();
            }
            this.f11202a.p();
            e4.f fVar = this.f11202a;
            fVar.f10969a = false;
            fVar.f10977e.r();
            this.f11202a.f10979f.q();
            this.f11204c = false;
        }
        if (b(this.f11205d)) {
            return false;
        }
        this.f11202a.q1(0);
        this.f11202a.r1(0);
        e4.e.b bVarW = this.f11202a.w(0);
        e4.e.b bVarW2 = this.f11202a.w(1);
        if (this.f11203b) {
            c();
        }
        int iZ = this.f11202a.Z();
        int iA0 = this.f11202a.a0();
        this.f11202a.f10977e.f11262h.d(iZ);
        this.f11202a.f10979f.f11262h.d(iA0);
        m();
        e4.e.b bVar = e4.e.b.WRAP_CONTENT;
        if (bVarW == bVar || bVarW2 == bVar) {
            if (z5) {
                Iterator<p> it = this.f11206e.iterator();
                while (it.hasNext()) {
                    if (!it.next().m()) {
                        z5 = false;
                        break;
                    }
                }
            }
            if (z5 && bVarW == e4.e.b.WRAP_CONTENT) {
                this.f11202a.T0(e4.e.b.FIXED);
                e4.f fVar2 = this.f11202a;
                fVar2.o1(e(fVar2, 0));
                e4.f fVar3 = this.f11202a;
                fVar3.f10977e.f11259e.d(fVar3.Y());
            }
            if (z5 && bVarW2 == e4.e.b.WRAP_CONTENT) {
                this.f11202a.k1(e4.e.b.FIXED);
                e4.f fVar4 = this.f11202a;
                fVar4.P0(e(fVar4, 1));
                e4.f fVar5 = this.f11202a;
                fVar5.f10979f.f11259e.d(fVar5.z());
            }
        }
        e4.f fVar6 = this.f11202a;
        e4.e.b bVar2 = fVar6.f10972b0[0];
        e4.e.b bVar3 = e4.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e4.e.b.MATCH_PARENT) {
            int iY = fVar6.Y() + iZ;
            this.f11202a.f10977e.f11263i.d(iY);
            this.f11202a.f10977e.f11259e.d(iY - iZ);
            m();
            e4.f fVar7 = this.f11202a;
            e4.e.b bVar4 = fVar7.f10972b0[1];
            if (bVar4 == bVar3 || bVar4 == e4.e.b.MATCH_PARENT) {
                int iZ2 = fVar7.z() + iA0;
                this.f11202a.f10979f.f11263i.d(iZ2);
                this.f11202a.f10979f.f11259e.d(iZ2 - iA0);
            }
            m();
            z6 = true;
        } else {
            z6 = false;
        }
        for (p pVar : this.f11206e) {
            if (pVar.f11256b != this.f11202a || pVar.f11261g) {
                pVar.e();
            }
        }
        for (p pVar2 : this.f11206e) {
            if (z6 || pVar2.f11256b != this.f11202a) {
                if (!pVar2.f11262h.f11220j || ((!pVar2.f11263i.f11220j && !(pVar2 instanceof j)) || (!pVar2.f11259e.f11220j && !(pVar2 instanceof c) && !(pVar2 instanceof j)))) {
                    this.f11202a.T0(bVarW);
                    this.f11202a.k1(bVarW2);
                    return z7;
                }
            }
        }
        z7 = true;
        this.f11202a.T0(bVarW);
        this.f11202a.k1(bVarW2);
        return z7;
    }

    public boolean g(boolean z5) {
        if (this.f11203b) {
            for (e4.e eVar : this.f11202a.V0) {
                eVar.p();
                eVar.f10969a = false;
                l lVar = eVar.f10977e;
                lVar.f11259e.f11220j = false;
                lVar.f11261g = false;
                lVar.r();
                n nVar = eVar.f10979f;
                nVar.f11259e.f11220j = false;
                nVar.f11261g = false;
                nVar.q();
            }
            this.f11202a.p();
            e4.f fVar = this.f11202a;
            fVar.f10969a = false;
            l lVar2 = fVar.f10977e;
            lVar2.f11259e.f11220j = false;
            lVar2.f11261g = false;
            lVar2.r();
            n nVar2 = this.f11202a.f10979f;
            nVar2.f11259e.f11220j = false;
            nVar2.f11261g = false;
            nVar2.q();
            c();
        }
        if (b(this.f11205d)) {
            return false;
        }
        this.f11202a.q1(0);
        this.f11202a.r1(0);
        this.f11202a.f10977e.f11262h.d(0);
        this.f11202a.f10979f.f11262h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z5, int i6) {
        boolean z6;
        e4.e.b bVar;
        boolean z7 = false;
        e4.e.b bVarW = this.f11202a.w(0);
        e4.e.b bVarW2 = this.f11202a.w(1);
        int iZ = this.f11202a.Z();
        int iA0 = this.f11202a.a0();
        if (z5 && (bVarW == (bVar = e4.e.b.WRAP_CONTENT) || bVarW2 == bVar)) {
            for (p pVar : this.f11206e) {
                if (pVar.f11260f == i6 && !pVar.m()) {
                    z5 = false;
                    break;
                }
            }
            if (i6 == 0) {
                if (z5 && bVarW == e4.e.b.WRAP_CONTENT) {
                    this.f11202a.T0(e4.e.b.FIXED);
                    e4.f fVar = this.f11202a;
                    fVar.o1(e(fVar, 0));
                    e4.f fVar2 = this.f11202a;
                    fVar2.f10977e.f11259e.d(fVar2.Y());
                }
            } else if (z5 && bVarW2 == e4.e.b.WRAP_CONTENT) {
                this.f11202a.k1(e4.e.b.FIXED);
                e4.f fVar3 = this.f11202a;
                fVar3.P0(e(fVar3, 1));
                e4.f fVar4 = this.f11202a;
                fVar4.f10979f.f11259e.d(fVar4.z());
            }
        }
        if (i6 == 0) {
            e4.f fVar5 = this.f11202a;
            e4.e.b bVar2 = fVar5.f10972b0[0];
            if (bVar2 == e4.e.b.FIXED || bVar2 == e4.e.b.MATCH_PARENT) {
                int iY = fVar5.Y() + iZ;
                this.f11202a.f10977e.f11263i.d(iY);
                this.f11202a.f10977e.f11259e.d(iY - iZ);
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            e4.f fVar6 = this.f11202a;
            e4.e.b bVar3 = fVar6.f10972b0[1];
            if (bVar3 == e4.e.b.FIXED || bVar3 == e4.e.b.MATCH_PARENT) {
                int iZ2 = fVar6.z() + iA0;
                this.f11202a.f10979f.f11263i.d(iZ2);
                this.f11202a.f10979f.f11259e.d(iZ2 - iA0);
                z6 = true;
            } else {
                z6 = false;
            }
        }
        m();
        for (p pVar2 : this.f11206e) {
            if (pVar2.f11260f == i6 && (pVar2.f11256b != this.f11202a || pVar2.f11261g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : this.f11206e) {
            if (pVar3.f11260f == i6 && (z6 || pVar3.f11256b != this.f11202a)) {
                if (!pVar3.f11262h.f11220j || !pVar3.f11263i.f11220j || (!(pVar3 instanceof c) && !pVar3.f11259e.f11220j)) {
                    this.f11202a.T0(bVarW);
                    this.f11202a.k1(bVarW2);
                    return z7;
                }
            }
        }
        z7 = true;
        this.f11202a.T0(bVarW);
        this.f11202a.k1(bVarW2);
        return z7;
    }

    public void j() {
        this.f11203b = true;
    }

    public void k() {
        this.f11204c = true;
    }

    public void m() {
        e eVar;
        g gVar;
        for (e4.e eVar2 : this.f11202a.V0) {
            if (!eVar2.f10969a) {
                e4.e.b[] bVarArr = eVar2.f10972b0;
                boolean z5 = false;
                e4.e.b bVar = bVarArr[0];
                e4.e.b bVar2 = bVarArr[1];
                int i6 = eVar2.f11013w;
                int i7 = eVar2.f11015x;
                e4.e.b bVar3 = e4.e.b.WRAP_CONTENT;
                boolean z6 = bVar == bVar3 || (bVar == e4.e.b.MATCH_CONSTRAINT && i6 == 1);
                if (bVar2 == bVar3 || (bVar2 == e4.e.b.MATCH_CONSTRAINT && i7 == 1)) {
                    z5 = true;
                }
                g gVar2 = eVar2.f10977e.f11259e;
                boolean z7 = gVar2.f11220j;
                g gVar3 = eVar2.f10979f.f11259e;
                boolean z8 = gVar3.f11220j;
                if (z7 && z8) {
                    e4.e.b bVar4 = e4.e.b.FIXED;
                    eVar = this;
                    eVar.l(eVar2, bVar4, gVar2.f11217g, bVar4, gVar3.f11217g);
                    eVar2.f10969a = true;
                } else if (z7 && z5) {
                    eVar = this;
                    eVar.l(eVar2, e4.e.b.FIXED, gVar2.f11217g, bVar3, gVar3.f11217g);
                    if (bVar2 == e4.e.b.MATCH_CONSTRAINT) {
                        eVar2.f10979f.f11259e.f11223m = eVar2.z();
                    } else {
                        eVar2.f10979f.f11259e.d(eVar2.z());
                        eVar2.f10969a = true;
                    }
                } else {
                    eVar = this;
                    if (z8 && z6) {
                        eVar.l(eVar2, bVar3, gVar2.f11217g, e4.e.b.FIXED, gVar3.f11217g);
                        if (bVar == e4.e.b.MATCH_CONSTRAINT) {
                            eVar2.f10977e.f11259e.f11223m = eVar2.Y();
                        } else {
                            eVar2.f10977e.f11259e.d(eVar2.Y());
                            eVar2.f10969a = true;
                        }
                    }
                }
                if (eVar2.f10969a && (gVar = eVar2.f10979f.f11238l) != null) {
                    gVar.d(eVar2.r());
                }
                this = eVar;
            }
        }
    }

    public void n(b.InterfaceC0152b interfaceC0152b) {
        this.f11208g = interfaceC0152b;
    }
}
