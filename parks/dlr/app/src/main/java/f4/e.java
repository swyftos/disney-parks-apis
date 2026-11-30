package f4;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e4.f f11440a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e4.f f11443d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11441b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11442c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<p> f11444e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<m> f11445f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0152b f11446g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f11447h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<m> f11448i = new ArrayList<>();

    public e(e4.f fVar) {
        this.f11440a = fVar;
        this.f11443d = fVar;
    }

    private void a(f fVar, int i6, int i7, f fVar2, ArrayList<m> arrayList, m mVar) {
        e eVar;
        int i8;
        f fVar3;
        ArrayList<m> arrayList2;
        p pVar = fVar.f11452d;
        if (pVar.f11495c == null) {
            e4.f fVar4 = this.f11440a;
            if (pVar == fVar4.f11210e || pVar == fVar4.f11212f) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i7);
                arrayList.add(mVar);
            }
            m mVar2 = mVar;
            pVar.f11495c = mVar2;
            mVar2.a(pVar);
            for (d dVar : pVar.f11500h.f11459k) {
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
            for (d dVar2 : pVar.f11501i.f11459k) {
                if (dVar2 instanceof f) {
                    eVar2.a((f) dVar2, i9, 1, fVar5, arrayList3, mVar2);
                }
            }
            if (i9 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f11475k.f11459k) {
                    if (dVar3 instanceof f) {
                        eVar2.a((f) dVar3, i9, 2, fVar5, arrayList3, mVar2);
                    }
                }
            }
            for (f fVar6 : pVar.f11500h.f11460l) {
                if (fVar6 == fVar5) {
                    mVar2.f11469b = true;
                }
                eVar2.a(fVar6, i9, 0, fVar5, arrayList3, mVar2);
            }
            for (f fVar7 : pVar.f11501i.f11460l) {
                if (fVar7 == fVar5) {
                    mVar2.f11469b = true;
                }
                eVar2.a(fVar7, i9, 1, fVar5, arrayList3, mVar2);
            }
            if (i9 == 1 && (pVar instanceof n)) {
                Iterator<f> it = ((n) pVar).f11475k.f11460l.iterator();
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
            e4.e.b[] bVarArr = eVar.f11205b0;
            e4.e.b bVar6 = bVarArr[0];
            e4.e.b bVar7 = bVarArr[1];
            if (eVar.X() == 8) {
                eVar.f11202a = true;
            } else {
                if (eVar.B < 1.0f && bVar6 == e4.e.b.MATCH_CONSTRAINT) {
                    eVar.f11246w = 2;
                }
                if (eVar.E < 1.0f && bVar7 == e4.e.b.MATCH_CONSTRAINT) {
                    eVar.f11248x = 2;
                }
                if (eVar.x() > 0.0f) {
                    e4.e.b bVar8 = e4.e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == e4.e.b.WRAP_CONTENT || bVar7 == e4.e.b.FIXED)) {
                        eVar.f11246w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == e4.e.b.WRAP_CONTENT || bVar6 == e4.e.b.FIXED)) {
                        eVar.f11248x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (eVar.f11246w == 0) {
                            eVar.f11246w = 3;
                        }
                        if (eVar.f11248x == 0) {
                            eVar.f11248x = 3;
                        }
                    }
                }
                e4.e.b bVar9 = e4.e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar.f11246w == 1 && (eVar.Q.f11197f == null || eVar.S.f11197f == null)) {
                    bVar6 = e4.e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && eVar.f11248x == 1 && (eVar.R.f11197f == null || eVar.T.f11197f == null)) {
                    bVar7 = e4.e.b.WRAP_CONTENT;
                }
                l lVar = eVar.f11210e;
                lVar.f11496d = bVar6;
                int i7 = eVar.f11246w;
                lVar.f11493a = i7;
                n nVar = eVar.f11212f;
                nVar.f11496d = bVar7;
                int i8 = eVar.f11248x;
                nVar.f11493a = i8;
                e4.e.b bVar10 = e4.e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == e4.e.b.FIXED || bVar6 == e4.e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == e4.e.b.FIXED || bVar7 == e4.e.b.WRAP_CONTENT)) {
                    e4.e.b bVar11 = bVar7;
                    e4.e.b bVar12 = bVar6;
                    int iY = eVar.Y();
                    if (bVar12 == bVar10) {
                        iY = (fVar.Y() - eVar.Q.f11198g) - eVar.S.f11198g;
                        bVar12 = e4.e.b.FIXED;
                    }
                    int i9 = iY;
                    int iZ = eVar.z();
                    if (bVar11 == bVar10) {
                        iZ = (fVar.z() - eVar.R.f11198g) - eVar.T.f11198g;
                        bVar11 = e4.e.b.FIXED;
                    }
                    l(eVar, bVar12, i9, bVar11, iZ);
                    eVar.f11210e.f11497e.d(eVar.Y());
                    eVar.f11212f.f11497e.d(eVar.z());
                    eVar.f11202a = true;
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
                            int i10 = (int) ((iZ2 * eVar.f11213f0) + 0.5f);
                            e4.e.b bVar14 = e4.e.b.FIXED;
                            l(eVar, bVar14, i10, bVar14, iZ2);
                            eVar.f11210e.f11497e.d(eVar.Y());
                            eVar.f11212f.f11497e.d(eVar.z());
                            eVar.f11202a = true;
                        } else if (i7 == 1) {
                            l(eVar, bVar13, 0, bVar7, 0);
                            eVar.f11210e.f11497e.f11461m = eVar.Y();
                        } else {
                            bVar = bVar7;
                            i6 = 3;
                            if (i7 == 2) {
                                e4.e.b bVar15 = fVar.f11205b0[0];
                                e4.e.b bVar16 = e4.e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    l(eVar, bVar16, (int) ((eVar.B * fVar.Y()) + 0.5f), bVar, eVar.z());
                                    eVar.f11210e.f11497e.d(eVar.Y());
                                    eVar.f11212f.f11497e.d(eVar.z());
                                    eVar.f11202a = true;
                                }
                            } else {
                                e4.d[] dVarArr = eVar.Y;
                                if (dVarArr[0].f11197f == null || dVarArr[1].f11197f == null) {
                                    l(eVar, bVar13, 0, bVar, 0);
                                    eVar.f11210e.f11497e.d(eVar.Y());
                                    eVar.f11212f.f11497e.d(eVar.z());
                                    eVar.f11202a = true;
                                } else if (bVar == bVar2 || !(bVar6 == (bVar4 = e4.e.b.WRAP_CONTENT) || bVar6 == e4.e.b.FIXED)) {
                                    bVar3 = bVar6;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i7 == 1 || i8 == 1) {
                                            e4.e.b bVar17 = e4.e.b.WRAP_CONTENT;
                                            l(eVar, bVar17, 0, bVar17, 0);
                                            eVar.f11210e.f11497e.f11461m = eVar.Y();
                                            eVar.f11212f.f11497e.f11461m = eVar.z();
                                        } else if (i8 == 2 && i7 == 2) {
                                            e4.e.b[] bVarArr2 = fVar.f11205b0;
                                            e4.e.b bVar18 = bVarArr2[c6];
                                            e4.e.b bVar19 = e4.e.b.FIXED;
                                            if (bVar18 == bVar19 && bVarArr2[1] == bVar19) {
                                                l(eVar, bVar19, (int) ((eVar.B * fVar.Y()) + 0.5f), bVar19, (int) ((eVar.E * fVar.z()) + 0.5f));
                                                eVar.f11210e.f11497e.d(eVar.Y());
                                                eVar.f11212f.f11497e.d(eVar.z());
                                                eVar.f11202a = true;
                                            }
                                        }
                                    }
                                } else if (i8 == i6) {
                                    if (bVar6 == bVar4) {
                                        l(eVar, bVar4, 0, bVar4, 0);
                                    }
                                    int iY2 = eVar.Y();
                                    float f6 = eVar.f11213f0;
                                    if (eVar.y() == -1) {
                                        f6 = 1.0f / f6;
                                    }
                                    e4.e.b bVar20 = e4.e.b.FIXED;
                                    l(eVar, bVar20, iY2, bVar20, (int) ((iY2 * f6) + 0.5f));
                                    eVar.f11210e.f11497e.d(eVar.Y());
                                    eVar.f11212f.f11497e.d(eVar.z());
                                    eVar.f11202a = true;
                                } else if (i8 == 1) {
                                    l(eVar, bVar6, 0, bVar4, 0);
                                    eVar.f11212f.f11497e.f11461m = eVar.z();
                                } else {
                                    bVar3 = bVar6;
                                    if (i8 == 2) {
                                        e4.e.b bVar21 = fVar.f11205b0[1];
                                        bVar5 = bVar;
                                        e4.e.b bVar22 = e4.e.b.FIXED;
                                        if (bVar21 == bVar22 || bVar21 == bVar10) {
                                            l(eVar, bVar3, eVar.Y(), bVar22, (int) ((eVar.E * fVar.z()) + 0.5f));
                                            eVar.f11210e.f11497e.d(eVar.Y());
                                            eVar.f11212f.f11497e.d(eVar.z());
                                            eVar.f11202a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar5 = bVar;
                                        e4.d[] dVarArr2 = eVar.Y;
                                        if (dVarArr2[2].f11197f == null || dVarArr2[i6].f11197f == null) {
                                            l(eVar, bVar4, 0, bVar5, 0);
                                            eVar.f11210e.f11497e.d(eVar.Y());
                                            eVar.f11212f.f11497e.d(eVar.z());
                                            eVar.f11202a = true;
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
        int size = this.f11448i.size();
        long jMax = 0;
        for (int i7 = 0; i7 < size; i7++) {
            jMax = Math.max(jMax, this.f11448i.get(i7).b(fVar, i6));
        }
        return (int) jMax;
    }

    private void i(p pVar, int i6, ArrayList<m> arrayList) {
        for (d dVar : pVar.f11500h.f11459k) {
            if (dVar instanceof f) {
                a((f) dVar, i6, 0, pVar.f11501i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f11500h, i6, 0, pVar.f11501i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f11501i.f11459k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i6, 1, pVar.f11500h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f11501i, i6, 1, pVar.f11500h, arrayList, null);
            }
        }
        int i7 = i6;
        if (i7 == 1) {
            for (d dVar3 : ((n) pVar).f11475k.f11459k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i7, 2, null, arrayList, null);
                }
                i7 = i6;
            }
        }
    }

    private void l(e4.e eVar, e4.e.b bVar, int i6, e4.e.b bVar2, int i7) {
        b.a aVar = this.f11447h;
        aVar.f11428a = bVar;
        aVar.f11429b = bVar2;
        aVar.f11430c = i6;
        aVar.f11431d = i7;
        this.f11446g.b(eVar, aVar);
        eVar.o1(this.f11447h.f11432e);
        eVar.P0(this.f11447h.f11433f);
        eVar.O0(this.f11447h.f11435h);
        eVar.E0(this.f11447h.f11434g);
    }

    public void c() {
        d(this.f11444e);
        this.f11448i.clear();
        m.f11467h = 0;
        i(this.f11440a.f11210e, 0, this.f11448i);
        i(this.f11440a.f11212f, 1, this.f11448i);
        this.f11441b = false;
    }

    public void d(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f11443d.f11210e.f();
        this.f11443d.f11212f.f();
        arrayList.add(this.f11443d.f11210e);
        arrayList.add(this.f11443d.f11212f);
        HashSet hashSet = null;
        for (e4.e eVar : this.f11443d.V0) {
            if (eVar instanceof e4.h) {
                arrayList.add(new j(eVar));
            } else {
                if (eVar.k0()) {
                    if (eVar.f11206c == null) {
                        eVar.f11206c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f11206c);
                } else {
                    arrayList.add(eVar.f11210e);
                }
                if (eVar.m0()) {
                    if (eVar.f11208d == null) {
                        eVar.f11208d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f11208d);
                } else {
                    arrayList.add(eVar.f11212f);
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
            if (pVar.f11494b != this.f11443d) {
                pVar.d();
            }
        }
    }

    public boolean f(boolean z5) {
        boolean z6;
        boolean z7 = false;
        if (this.f11441b || this.f11442c) {
            for (e4.e eVar : this.f11440a.V0) {
                eVar.p();
                eVar.f11202a = false;
                eVar.f11210e.r();
                eVar.f11212f.q();
            }
            this.f11440a.p();
            e4.f fVar = this.f11440a;
            fVar.f11202a = false;
            fVar.f11210e.r();
            this.f11440a.f11212f.q();
            this.f11442c = false;
        }
        if (b(this.f11443d)) {
            return false;
        }
        this.f11440a.q1(0);
        this.f11440a.r1(0);
        e4.e.b bVarW = this.f11440a.w(0);
        e4.e.b bVarW2 = this.f11440a.w(1);
        if (this.f11441b) {
            c();
        }
        int iZ = this.f11440a.Z();
        int iA0 = this.f11440a.a0();
        this.f11440a.f11210e.f11500h.d(iZ);
        this.f11440a.f11212f.f11500h.d(iA0);
        m();
        e4.e.b bVar = e4.e.b.WRAP_CONTENT;
        if (bVarW == bVar || bVarW2 == bVar) {
            if (z5) {
                Iterator<p> it = this.f11444e.iterator();
                while (it.hasNext()) {
                    if (!it.next().m()) {
                        z5 = false;
                        break;
                    }
                }
            }
            if (z5 && bVarW == e4.e.b.WRAP_CONTENT) {
                this.f11440a.T0(e4.e.b.FIXED);
                e4.f fVar2 = this.f11440a;
                fVar2.o1(e(fVar2, 0));
                e4.f fVar3 = this.f11440a;
                fVar3.f11210e.f11497e.d(fVar3.Y());
            }
            if (z5 && bVarW2 == e4.e.b.WRAP_CONTENT) {
                this.f11440a.k1(e4.e.b.FIXED);
                e4.f fVar4 = this.f11440a;
                fVar4.P0(e(fVar4, 1));
                e4.f fVar5 = this.f11440a;
                fVar5.f11212f.f11497e.d(fVar5.z());
            }
        }
        e4.f fVar6 = this.f11440a;
        e4.e.b bVar2 = fVar6.f11205b0[0];
        e4.e.b bVar3 = e4.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e4.e.b.MATCH_PARENT) {
            int iY = fVar6.Y() + iZ;
            this.f11440a.f11210e.f11501i.d(iY);
            this.f11440a.f11210e.f11497e.d(iY - iZ);
            m();
            e4.f fVar7 = this.f11440a;
            e4.e.b bVar4 = fVar7.f11205b0[1];
            if (bVar4 == bVar3 || bVar4 == e4.e.b.MATCH_PARENT) {
                int iZ2 = fVar7.z() + iA0;
                this.f11440a.f11212f.f11501i.d(iZ2);
                this.f11440a.f11212f.f11497e.d(iZ2 - iA0);
            }
            m();
            z6 = true;
        } else {
            z6 = false;
        }
        for (p pVar : this.f11444e) {
            if (pVar.f11494b != this.f11440a || pVar.f11499g) {
                pVar.e();
            }
        }
        for (p pVar2 : this.f11444e) {
            if (z6 || pVar2.f11494b != this.f11440a) {
                if (!pVar2.f11500h.f11458j || ((!pVar2.f11501i.f11458j && !(pVar2 instanceof j)) || (!pVar2.f11497e.f11458j && !(pVar2 instanceof c) && !(pVar2 instanceof j)))) {
                    this.f11440a.T0(bVarW);
                    this.f11440a.k1(bVarW2);
                    return z7;
                }
            }
        }
        z7 = true;
        this.f11440a.T0(bVarW);
        this.f11440a.k1(bVarW2);
        return z7;
    }

    public boolean g(boolean z5) {
        if (this.f11441b) {
            for (e4.e eVar : this.f11440a.V0) {
                eVar.p();
                eVar.f11202a = false;
                l lVar = eVar.f11210e;
                lVar.f11497e.f11458j = false;
                lVar.f11499g = false;
                lVar.r();
                n nVar = eVar.f11212f;
                nVar.f11497e.f11458j = false;
                nVar.f11499g = false;
                nVar.q();
            }
            this.f11440a.p();
            e4.f fVar = this.f11440a;
            fVar.f11202a = false;
            l lVar2 = fVar.f11210e;
            lVar2.f11497e.f11458j = false;
            lVar2.f11499g = false;
            lVar2.r();
            n nVar2 = this.f11440a.f11212f;
            nVar2.f11497e.f11458j = false;
            nVar2.f11499g = false;
            nVar2.q();
            c();
        }
        if (b(this.f11443d)) {
            return false;
        }
        this.f11440a.q1(0);
        this.f11440a.r1(0);
        this.f11440a.f11210e.f11500h.d(0);
        this.f11440a.f11212f.f11500h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z5, int i6) {
        boolean z6;
        e4.e.b bVar;
        boolean z7 = false;
        e4.e.b bVarW = this.f11440a.w(0);
        e4.e.b bVarW2 = this.f11440a.w(1);
        int iZ = this.f11440a.Z();
        int iA0 = this.f11440a.a0();
        if (z5 && (bVarW == (bVar = e4.e.b.WRAP_CONTENT) || bVarW2 == bVar)) {
            for (p pVar : this.f11444e) {
                if (pVar.f11498f == i6 && !pVar.m()) {
                    z5 = false;
                    break;
                }
            }
            if (i6 == 0) {
                if (z5 && bVarW == e4.e.b.WRAP_CONTENT) {
                    this.f11440a.T0(e4.e.b.FIXED);
                    e4.f fVar = this.f11440a;
                    fVar.o1(e(fVar, 0));
                    e4.f fVar2 = this.f11440a;
                    fVar2.f11210e.f11497e.d(fVar2.Y());
                }
            } else if (z5 && bVarW2 == e4.e.b.WRAP_CONTENT) {
                this.f11440a.k1(e4.e.b.FIXED);
                e4.f fVar3 = this.f11440a;
                fVar3.P0(e(fVar3, 1));
                e4.f fVar4 = this.f11440a;
                fVar4.f11212f.f11497e.d(fVar4.z());
            }
        }
        if (i6 == 0) {
            e4.f fVar5 = this.f11440a;
            e4.e.b bVar2 = fVar5.f11205b0[0];
            if (bVar2 == e4.e.b.FIXED || bVar2 == e4.e.b.MATCH_PARENT) {
                int iY = fVar5.Y() + iZ;
                this.f11440a.f11210e.f11501i.d(iY);
                this.f11440a.f11210e.f11497e.d(iY - iZ);
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            e4.f fVar6 = this.f11440a;
            e4.e.b bVar3 = fVar6.f11205b0[1];
            if (bVar3 == e4.e.b.FIXED || bVar3 == e4.e.b.MATCH_PARENT) {
                int iZ2 = fVar6.z() + iA0;
                this.f11440a.f11212f.f11501i.d(iZ2);
                this.f11440a.f11212f.f11497e.d(iZ2 - iA0);
                z6 = true;
            } else {
                z6 = false;
            }
        }
        m();
        for (p pVar2 : this.f11444e) {
            if (pVar2.f11498f == i6 && (pVar2.f11494b != this.f11440a || pVar2.f11499g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : this.f11444e) {
            if (pVar3.f11498f == i6 && (z6 || pVar3.f11494b != this.f11440a)) {
                if (!pVar3.f11500h.f11458j || !pVar3.f11501i.f11458j || (!(pVar3 instanceof c) && !pVar3.f11497e.f11458j)) {
                    this.f11440a.T0(bVarW);
                    this.f11440a.k1(bVarW2);
                    return z7;
                }
            }
        }
        z7 = true;
        this.f11440a.T0(bVarW);
        this.f11440a.k1(bVarW2);
        return z7;
    }

    public void j() {
        this.f11441b = true;
    }

    public void k() {
        this.f11442c = true;
    }

    public void m() {
        e eVar;
        g gVar;
        for (e4.e eVar2 : this.f11440a.V0) {
            if (!eVar2.f11202a) {
                e4.e.b[] bVarArr = eVar2.f11205b0;
                boolean z5 = false;
                e4.e.b bVar = bVarArr[0];
                e4.e.b bVar2 = bVarArr[1];
                int i6 = eVar2.f11246w;
                int i7 = eVar2.f11248x;
                e4.e.b bVar3 = e4.e.b.WRAP_CONTENT;
                boolean z6 = bVar == bVar3 || (bVar == e4.e.b.MATCH_CONSTRAINT && i6 == 1);
                if (bVar2 == bVar3 || (bVar2 == e4.e.b.MATCH_CONSTRAINT && i7 == 1)) {
                    z5 = true;
                }
                g gVar2 = eVar2.f11210e.f11497e;
                boolean z7 = gVar2.f11458j;
                g gVar3 = eVar2.f11212f.f11497e;
                boolean z8 = gVar3.f11458j;
                if (z7 && z8) {
                    e4.e.b bVar4 = e4.e.b.FIXED;
                    eVar = this;
                    eVar.l(eVar2, bVar4, gVar2.f11455g, bVar4, gVar3.f11455g);
                    eVar2.f11202a = true;
                } else if (z7 && z5) {
                    eVar = this;
                    eVar.l(eVar2, e4.e.b.FIXED, gVar2.f11455g, bVar3, gVar3.f11455g);
                    if (bVar2 == e4.e.b.MATCH_CONSTRAINT) {
                        eVar2.f11212f.f11497e.f11461m = eVar2.z();
                    } else {
                        eVar2.f11212f.f11497e.d(eVar2.z());
                        eVar2.f11202a = true;
                    }
                } else {
                    eVar = this;
                    if (z8 && z6) {
                        eVar.l(eVar2, bVar3, gVar2.f11455g, e4.e.b.FIXED, gVar3.f11455g);
                        if (bVar == e4.e.b.MATCH_CONSTRAINT) {
                            eVar2.f11210e.f11497e.f11461m = eVar2.Y();
                        } else {
                            eVar2.f11210e.f11497e.d(eVar2.Y());
                            eVar2.f11202a = true;
                        }
                    }
                }
                if (eVar2.f11202a && (gVar = eVar2.f11212f.f11476l) != null) {
                    gVar.d(eVar2.r());
                }
                this = eVar;
            }
        }
    }

    public void n(b.InterfaceC0152b interfaceC0152b) {
        this.f11446g = interfaceC0152b;
    }
}
