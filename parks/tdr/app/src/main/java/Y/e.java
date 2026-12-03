package Y;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: DependencyGraph.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private X.f f5179a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private X.f f5182d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5180b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5181c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<p> f5183e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<m> f5184f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0061b f5185g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f5186h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<m> f5187i = new ArrayList<>();

    public e(X.f fVar) {
        this.f5179a = fVar;
        this.f5182d = fVar;
    }

    private void a(f fVar, int i5, int i6, f fVar2, ArrayList<m> arrayList, m mVar) {
        e eVar;
        int i7;
        f fVar3;
        ArrayList<m> arrayList2;
        p pVar = fVar.f5191d;
        if (pVar.f5243c == null) {
            X.f fVar4 = this.f5179a;
            if (pVar == fVar4.f4825e || pVar == fVar4.f4827f) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i6);
                arrayList.add(mVar);
            }
            m mVar2 = mVar;
            pVar.f5243c = mVar2;
            mVar2.a(pVar);
            for (d dVar : pVar.f5248h.f5198k) {
                if (dVar instanceof f) {
                    eVar = this;
                    i7 = i5;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    eVar.a((f) dVar, i7, 0, fVar3, arrayList2, mVar2);
                } else {
                    eVar = this;
                    i7 = i5;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                this = eVar;
                i5 = i7;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            e eVar2 = this;
            int i8 = i5;
            f fVar5 = fVar2;
            ArrayList<m> arrayList3 = arrayList;
            for (d dVar2 : pVar.f5249i.f5198k) {
                if (dVar2 instanceof f) {
                    eVar2.a((f) dVar2, i8, 1, fVar5, arrayList3, mVar2);
                }
            }
            if (i8 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f5223k.f5198k) {
                    if (dVar3 instanceof f) {
                        eVar2.a((f) dVar3, i8, 2, fVar5, arrayList3, mVar2);
                    }
                }
            }
            for (f fVar6 : pVar.f5248h.f5199l) {
                if (fVar6 == fVar5) {
                    mVar2.f5217b = true;
                }
                eVar2.a(fVar6, i8, 0, fVar5, arrayList3, mVar2);
            }
            for (f fVar7 : pVar.f5249i.f5199l) {
                if (fVar7 == fVar5) {
                    mVar2.f5217b = true;
                }
                eVar2.a(fVar7, i8, 1, fVar5, arrayList3, mVar2);
            }
            if (i8 == 1 && (pVar instanceof n)) {
                Iterator<f> it = ((n) pVar).f5223k.f5199l.iterator();
                while (it.hasNext()) {
                    eVar2.a(it.next(), i8, 2, fVar5, arrayList3, mVar2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private boolean b(X.f fVar) {
        X.e.b bVar;
        int i5;
        char c5;
        X.e.b bVar2;
        X.e.b bVar3;
        X.e.b bVar4;
        X.e.b bVar5;
        for (X.e eVar : fVar.f4931L0) {
            X.e.b[] bVarArr = eVar.f4816Z;
            X.e.b bVar6 = bVarArr[0];
            X.e.b bVar7 = bVarArr[1];
            if (eVar.T() == 8) {
                eVar.f4817a = true;
            } else {
                if (eVar.f4783B < 1.0f && bVar6 == X.e.b.MATCH_CONSTRAINT) {
                    eVar.f4861w = 2;
                }
                if (eVar.f4789E < 1.0f && bVar7 == X.e.b.MATCH_CONSTRAINT) {
                    eVar.f4863x = 2;
                }
                if (eVar.t() > 0.0f) {
                    X.e.b bVar8 = X.e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == X.e.b.WRAP_CONTENT || bVar7 == X.e.b.FIXED)) {
                        eVar.f4861w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == X.e.b.WRAP_CONTENT || bVar6 == X.e.b.FIXED)) {
                        eVar.f4863x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (eVar.f4861w == 0) {
                            eVar.f4861w = 3;
                        }
                        if (eVar.f4863x == 0) {
                            eVar.f4863x = 3;
                        }
                    }
                }
                X.e.b bVar9 = X.e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar.f4861w == 1 && (eVar.f4805O.f4765f == null || eVar.f4807Q.f4765f == null)) {
                    bVar6 = X.e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && eVar.f4863x == 1 && (eVar.f4806P.f4765f == null || eVar.f4808R.f4765f == null)) {
                    bVar7 = X.e.b.WRAP_CONTENT;
                }
                l lVar = eVar.f4825e;
                lVar.f5244d = bVar6;
                int i6 = eVar.f4861w;
                lVar.f5241a = i6;
                n nVar = eVar.f4827f;
                nVar.f5244d = bVar7;
                int i7 = eVar.f4863x;
                nVar.f5241a = i7;
                X.e.b bVar10 = X.e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == X.e.b.FIXED || bVar6 == X.e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == X.e.b.FIXED || bVar7 == X.e.b.WRAP_CONTENT)) {
                    X.e.b bVar11 = bVar7;
                    X.e.b bVar12 = bVar6;
                    int iU = eVar.U();
                    if (bVar12 == bVar10) {
                        iU = (fVar.U() - eVar.f4805O.f4766g) - eVar.f4807Q.f4766g;
                        bVar12 = X.e.b.FIXED;
                    }
                    int i8 = iU;
                    int iV = eVar.v();
                    if (bVar11 == bVar10) {
                        iV = (fVar.v() - eVar.f4806P.f4766g) - eVar.f4808R.f4766g;
                        bVar11 = X.e.b.FIXED;
                    }
                    l(eVar, bVar12, i8, bVar11, iV);
                    eVar.f4825e.f5245e.d(eVar.U());
                    eVar.f4827f.f5245e.d(eVar.v());
                    eVar.f4817a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        X.e.b bVar13 = X.e.b.WRAP_CONTENT;
                        c5 = 0;
                        if (bVar7 != bVar13 && bVar7 != X.e.b.FIXED) {
                            bVar = bVar7;
                            i5 = 3;
                        } else if (i6 == 3) {
                            if (bVar7 == bVar13) {
                                l(eVar, bVar13, 0, bVar13, 0);
                            }
                            int iV2 = eVar.v();
                            int i9 = (int) ((iV2 * eVar.f4824d0) + 0.5f);
                            X.e.b bVar14 = X.e.b.FIXED;
                            l(eVar, bVar14, i9, bVar14, iV2);
                            eVar.f4825e.f5245e.d(eVar.U());
                            eVar.f4827f.f5245e.d(eVar.v());
                            eVar.f4817a = true;
                        } else if (i6 == 1) {
                            l(eVar, bVar13, 0, bVar7, 0);
                            eVar.f4825e.f5245e.f5209m = eVar.U();
                        } else {
                            bVar = bVar7;
                            i5 = 3;
                            if (i6 == 2) {
                                X.e.b bVar15 = fVar.f4816Z[0];
                                X.e.b bVar16 = X.e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    l(eVar, bVar16, (int) ((eVar.f4783B * fVar.U()) + 0.5f), bVar, eVar.v());
                                    eVar.f4825e.f5245e.d(eVar.U());
                                    eVar.f4827f.f5245e.d(eVar.v());
                                    eVar.f4817a = true;
                                }
                            } else {
                                X.d[] dVarArr = eVar.f4813W;
                                if (dVarArr[0].f4765f == null || dVarArr[1].f4765f == null) {
                                    l(eVar, bVar13, 0, bVar, 0);
                                    eVar.f4825e.f5245e.d(eVar.U());
                                    eVar.f4827f.f5245e.d(eVar.v());
                                    eVar.f4817a = true;
                                } else if (bVar == bVar2 || !(bVar6 == (bVar4 = X.e.b.WRAP_CONTENT) || bVar6 == X.e.b.FIXED)) {
                                    bVar3 = bVar6;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i6 == 1 || i7 == 1) {
                                            X.e.b bVar17 = X.e.b.WRAP_CONTENT;
                                            l(eVar, bVar17, 0, bVar17, 0);
                                            eVar.f4825e.f5245e.f5209m = eVar.U();
                                            eVar.f4827f.f5245e.f5209m = eVar.v();
                                        } else if (i7 == 2 && i6 == 2) {
                                            X.e.b[] bVarArr2 = fVar.f4816Z;
                                            X.e.b bVar18 = bVarArr2[c5];
                                            X.e.b bVar19 = X.e.b.FIXED;
                                            if (bVar18 == bVar19 && bVarArr2[1] == bVar19) {
                                                l(eVar, bVar19, (int) ((eVar.f4783B * fVar.U()) + 0.5f), bVar19, (int) ((eVar.f4789E * fVar.v()) + 0.5f));
                                                eVar.f4825e.f5245e.d(eVar.U());
                                                eVar.f4827f.f5245e.d(eVar.v());
                                                eVar.f4817a = true;
                                            }
                                        }
                                    }
                                } else if (i7 == i5) {
                                    if (bVar6 == bVar4) {
                                        l(eVar, bVar4, 0, bVar4, 0);
                                    }
                                    int iU2 = eVar.U();
                                    float f5 = eVar.f4824d0;
                                    if (eVar.u() == -1) {
                                        f5 = 1.0f / f5;
                                    }
                                    X.e.b bVar20 = X.e.b.FIXED;
                                    l(eVar, bVar20, iU2, bVar20, (int) ((iU2 * f5) + 0.5f));
                                    eVar.f4825e.f5245e.d(eVar.U());
                                    eVar.f4827f.f5245e.d(eVar.v());
                                    eVar.f4817a = true;
                                } else if (i7 == 1) {
                                    l(eVar, bVar6, 0, bVar4, 0);
                                    eVar.f4827f.f5245e.f5209m = eVar.v();
                                } else {
                                    bVar3 = bVar6;
                                    if (i7 == 2) {
                                        X.e.b bVar21 = fVar.f4816Z[1];
                                        bVar5 = bVar;
                                        X.e.b bVar22 = X.e.b.FIXED;
                                        if (bVar21 == bVar22 || bVar21 == bVar10) {
                                            l(eVar, bVar3, eVar.U(), bVar22, (int) ((eVar.f4789E * fVar.v()) + 0.5f));
                                            eVar.f4825e.f5245e.d(eVar.U());
                                            eVar.f4827f.f5245e.d(eVar.v());
                                            eVar.f4817a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar5 = bVar;
                                        X.d[] dVarArr2 = eVar.f4813W;
                                        if (dVarArr2[2].f4765f == null || dVarArr2[i5].f4765f == null) {
                                            l(eVar, bVar4, 0, bVar5, 0);
                                            eVar.f4825e.f5245e.d(eVar.U());
                                            eVar.f4827f.f5245e.d(eVar.v());
                                            eVar.f4817a = true;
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
                        i5 = 3;
                        c5 = 0;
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

    private int e(X.f fVar, int i5) {
        int size = this.f5187i.size();
        long jMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            jMax = Math.max(jMax, this.f5187i.get(i6).b(fVar, i5));
        }
        return (int) jMax;
    }

    private void i(p pVar, int i5, ArrayList<m> arrayList) {
        for (d dVar : pVar.f5248h.f5198k) {
            if (dVar instanceof f) {
                a((f) dVar, i5, 0, pVar.f5249i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f5248h, i5, 0, pVar.f5249i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f5249i.f5198k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i5, 1, pVar.f5248h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f5249i, i5, 1, pVar.f5248h, arrayList, null);
            }
        }
        int i6 = i5;
        if (i6 == 1) {
            for (d dVar3 : ((n) pVar).f5223k.f5198k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i6, 2, null, arrayList, null);
                }
                i6 = i5;
            }
        }
    }

    private void l(X.e eVar, X.e.b bVar, int i5, X.e.b bVar2, int i6) {
        b.a aVar = this.f5186h;
        aVar.f5167a = bVar;
        aVar.f5168b = bVar2;
        aVar.f5169c = i5;
        aVar.f5170d = i6;
        this.f5185g.b(eVar, aVar);
        eVar.h1(this.f5186h.f5171e);
        eVar.I0(this.f5186h.f5172f);
        eVar.H0(this.f5186h.f5174h);
        eVar.x0(this.f5186h.f5173g);
    }

    public void c() {
        d(this.f5183e);
        this.f5187i.clear();
        m.f5215h = 0;
        i(this.f5179a.f4825e, 0, this.f5187i);
        i(this.f5179a.f4827f, 1, this.f5187i);
        this.f5180b = false;
    }

    public void d(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f5182d.f4825e.f();
        this.f5182d.f4827f.f();
        arrayList.add(this.f5182d.f4825e);
        arrayList.add(this.f5182d.f4827f);
        HashSet hashSet = null;
        for (X.e eVar : this.f5182d.f4931L0) {
            if (eVar instanceof X.g) {
                arrayList.add(new j(eVar));
            } else {
                if (eVar.g0()) {
                    if (eVar.f4821c == null) {
                        eVar.f4821c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f4821c);
                } else {
                    arrayList.add(eVar.f4825e);
                }
                if (eVar.i0()) {
                    if (eVar.f4823d == null) {
                        eVar.f4823d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f4823d);
                } else {
                    arrayList.add(eVar.f4827f);
                }
                if (eVar instanceof X.i) {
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
            if (pVar.f5242b != this.f5182d) {
                pVar.d();
            }
        }
    }

    public boolean f(boolean z4) {
        boolean z5;
        boolean z6 = false;
        if (this.f5180b || this.f5181c) {
            for (X.e eVar : this.f5179a.f4931L0) {
                eVar.l();
                eVar.f4817a = false;
                eVar.f4825e.r();
                eVar.f4827f.q();
            }
            this.f5179a.l();
            X.f fVar = this.f5179a;
            fVar.f4817a = false;
            fVar.f4825e.r();
            this.f5179a.f4827f.q();
            this.f5181c = false;
        }
        if (b(this.f5182d)) {
            return false;
        }
        this.f5179a.j1(0);
        this.f5179a.k1(0);
        X.e.b bVarS = this.f5179a.s(0);
        X.e.b bVarS2 = this.f5179a.s(1);
        if (this.f5180b) {
            c();
        }
        int iV = this.f5179a.V();
        int iW = this.f5179a.W();
        this.f5179a.f4825e.f5248h.d(iV);
        this.f5179a.f4827f.f5248h.d(iW);
        m();
        X.e.b bVar = X.e.b.WRAP_CONTENT;
        if (bVarS == bVar || bVarS2 == bVar) {
            if (z4) {
                Iterator<p> it = this.f5183e.iterator();
                while (it.hasNext()) {
                    if (!it.next().m()) {
                        z4 = false;
                        break;
                    }
                }
            }
            if (z4 && bVarS == X.e.b.WRAP_CONTENT) {
                this.f5179a.M0(X.e.b.FIXED);
                X.f fVar2 = this.f5179a;
                fVar2.h1(e(fVar2, 0));
                X.f fVar3 = this.f5179a;
                fVar3.f4825e.f5245e.d(fVar3.U());
            }
            if (z4 && bVarS2 == X.e.b.WRAP_CONTENT) {
                this.f5179a.d1(X.e.b.FIXED);
                X.f fVar4 = this.f5179a;
                fVar4.I0(e(fVar4, 1));
                X.f fVar5 = this.f5179a;
                fVar5.f4827f.f5245e.d(fVar5.v());
            }
        }
        X.f fVar6 = this.f5179a;
        X.e.b bVar2 = fVar6.f4816Z[0];
        X.e.b bVar3 = X.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == X.e.b.MATCH_PARENT) {
            int iU = fVar6.U() + iV;
            this.f5179a.f4825e.f5249i.d(iU);
            this.f5179a.f4825e.f5245e.d(iU - iV);
            m();
            X.f fVar7 = this.f5179a;
            X.e.b bVar4 = fVar7.f4816Z[1];
            if (bVar4 == bVar3 || bVar4 == X.e.b.MATCH_PARENT) {
                int iV2 = fVar7.v() + iW;
                this.f5179a.f4827f.f5249i.d(iV2);
                this.f5179a.f4827f.f5245e.d(iV2 - iW);
            }
            m();
            z5 = true;
        } else {
            z5 = false;
        }
        for (p pVar : this.f5183e) {
            if (pVar.f5242b != this.f5179a || pVar.f5247g) {
                pVar.e();
            }
        }
        for (p pVar2 : this.f5183e) {
            if (z5 || pVar2.f5242b != this.f5179a) {
                if (!pVar2.f5248h.f5197j || ((!pVar2.f5249i.f5197j && !(pVar2 instanceof j)) || (!pVar2.f5245e.f5197j && !(pVar2 instanceof c) && !(pVar2 instanceof j)))) {
                    this.f5179a.M0(bVarS);
                    this.f5179a.d1(bVarS2);
                    return z6;
                }
            }
        }
        z6 = true;
        this.f5179a.M0(bVarS);
        this.f5179a.d1(bVarS2);
        return z6;
    }

    public boolean g(boolean z4) {
        if (this.f5180b) {
            for (X.e eVar : this.f5179a.f4931L0) {
                eVar.l();
                eVar.f4817a = false;
                l lVar = eVar.f4825e;
                lVar.f5245e.f5197j = false;
                lVar.f5247g = false;
                lVar.r();
                n nVar = eVar.f4827f;
                nVar.f5245e.f5197j = false;
                nVar.f5247g = false;
                nVar.q();
            }
            this.f5179a.l();
            X.f fVar = this.f5179a;
            fVar.f4817a = false;
            l lVar2 = fVar.f4825e;
            lVar2.f5245e.f5197j = false;
            lVar2.f5247g = false;
            lVar2.r();
            n nVar2 = this.f5179a.f4827f;
            nVar2.f5245e.f5197j = false;
            nVar2.f5247g = false;
            nVar2.q();
            c();
        }
        if (b(this.f5182d)) {
            return false;
        }
        this.f5179a.j1(0);
        this.f5179a.k1(0);
        this.f5179a.f4825e.f5248h.d(0);
        this.f5179a.f4827f.f5248h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z4, int i5) {
        boolean z5;
        X.e.b bVar;
        boolean z6 = false;
        X.e.b bVarS = this.f5179a.s(0);
        X.e.b bVarS2 = this.f5179a.s(1);
        int iV = this.f5179a.V();
        int iW = this.f5179a.W();
        if (z4 && (bVarS == (bVar = X.e.b.WRAP_CONTENT) || bVarS2 == bVar)) {
            for (p pVar : this.f5183e) {
                if (pVar.f5246f == i5 && !pVar.m()) {
                    z4 = false;
                    break;
                }
            }
            if (i5 == 0) {
                if (z4 && bVarS == X.e.b.WRAP_CONTENT) {
                    this.f5179a.M0(X.e.b.FIXED);
                    X.f fVar = this.f5179a;
                    fVar.h1(e(fVar, 0));
                    X.f fVar2 = this.f5179a;
                    fVar2.f4825e.f5245e.d(fVar2.U());
                }
            } else if (z4 && bVarS2 == X.e.b.WRAP_CONTENT) {
                this.f5179a.d1(X.e.b.FIXED);
                X.f fVar3 = this.f5179a;
                fVar3.I0(e(fVar3, 1));
                X.f fVar4 = this.f5179a;
                fVar4.f4827f.f5245e.d(fVar4.v());
            }
        }
        if (i5 == 0) {
            X.f fVar5 = this.f5179a;
            X.e.b bVar2 = fVar5.f4816Z[0];
            if (bVar2 == X.e.b.FIXED || bVar2 == X.e.b.MATCH_PARENT) {
                int iU = fVar5.U() + iV;
                this.f5179a.f4825e.f5249i.d(iU);
                this.f5179a.f4825e.f5245e.d(iU - iV);
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            X.f fVar6 = this.f5179a;
            X.e.b bVar3 = fVar6.f4816Z[1];
            if (bVar3 == X.e.b.FIXED || bVar3 == X.e.b.MATCH_PARENT) {
                int iV2 = fVar6.v() + iW;
                this.f5179a.f4827f.f5249i.d(iV2);
                this.f5179a.f4827f.f5245e.d(iV2 - iW);
                z5 = true;
            } else {
                z5 = false;
            }
        }
        m();
        for (p pVar2 : this.f5183e) {
            if (pVar2.f5246f == i5 && (pVar2.f5242b != this.f5179a || pVar2.f5247g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : this.f5183e) {
            if (pVar3.f5246f == i5 && (z5 || pVar3.f5242b != this.f5179a)) {
                if (!pVar3.f5248h.f5197j || !pVar3.f5249i.f5197j || (!(pVar3 instanceof c) && !pVar3.f5245e.f5197j)) {
                    this.f5179a.M0(bVarS);
                    this.f5179a.d1(bVarS2);
                    return z6;
                }
            }
        }
        z6 = true;
        this.f5179a.M0(bVarS);
        this.f5179a.d1(bVarS2);
        return z6;
    }

    public void j() {
        this.f5180b = true;
    }

    public void k() {
        this.f5181c = true;
    }

    public void m() {
        e eVar;
        g gVar;
        for (X.e eVar2 : this.f5179a.f4931L0) {
            if (!eVar2.f4817a) {
                X.e.b[] bVarArr = eVar2.f4816Z;
                boolean z4 = false;
                X.e.b bVar = bVarArr[0];
                X.e.b bVar2 = bVarArr[1];
                int i5 = eVar2.f4861w;
                int i6 = eVar2.f4863x;
                X.e.b bVar3 = X.e.b.WRAP_CONTENT;
                boolean z5 = bVar == bVar3 || (bVar == X.e.b.MATCH_CONSTRAINT && i5 == 1);
                if (bVar2 == bVar3 || (bVar2 == X.e.b.MATCH_CONSTRAINT && i6 == 1)) {
                    z4 = true;
                }
                g gVar2 = eVar2.f4825e.f5245e;
                boolean z6 = gVar2.f5197j;
                g gVar3 = eVar2.f4827f.f5245e;
                boolean z7 = gVar3.f5197j;
                if (z6 && z7) {
                    X.e.b bVar4 = X.e.b.FIXED;
                    eVar = this;
                    eVar.l(eVar2, bVar4, gVar2.f5194g, bVar4, gVar3.f5194g);
                    eVar2.f4817a = true;
                } else if (z6 && z4) {
                    eVar = this;
                    eVar.l(eVar2, X.e.b.FIXED, gVar2.f5194g, bVar3, gVar3.f5194g);
                    if (bVar2 == X.e.b.MATCH_CONSTRAINT) {
                        eVar2.f4827f.f5245e.f5209m = eVar2.v();
                    } else {
                        eVar2.f4827f.f5245e.d(eVar2.v());
                        eVar2.f4817a = true;
                    }
                } else {
                    eVar = this;
                    if (z7 && z5) {
                        eVar.l(eVar2, bVar3, gVar2.f5194g, X.e.b.FIXED, gVar3.f5194g);
                        if (bVar == X.e.b.MATCH_CONSTRAINT) {
                            eVar2.f4825e.f5245e.f5209m = eVar2.U();
                        } else {
                            eVar2.f4825e.f5245e.d(eVar2.U());
                            eVar2.f4817a = true;
                        }
                    }
                }
                if (eVar2.f4817a && (gVar = eVar2.f4827f.f5224l) != null) {
                    gVar.d(eVar2.n());
                }
                this = eVar;
            }
        }
    }

    public void n(b.InterfaceC0061b interfaceC0061b) {
        this.f5185g = interfaceC0061b;
    }
}
