package Y;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: DependencyGraph.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private X.f f13474a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private X.f f13477d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13475b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13476c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<p> f13478e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<m> f13479f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0151b f13480g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f13481h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<m> f13482i = new ArrayList<>();

    public e(X.f fVar) {
        this.f13474a = fVar;
        this.f13477d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList<m> arrayList, m mVar) {
        e eVar;
        int i12;
        f fVar3;
        ArrayList<m> arrayList2;
        p pVar = fVar.f13486d;
        if (pVar.f13538c == null) {
            X.f fVar4 = this.f13474a;
            if (pVar == fVar4.f12907e || pVar == fVar4.f12909f) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i11);
                arrayList.add(mVar);
            }
            m mVar2 = mVar;
            pVar.f13538c = mVar2;
            mVar2.a(pVar);
            for (d dVar : pVar.f13543h.f13493k) {
                if (dVar instanceof f) {
                    eVar = this;
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    eVar.a((f) dVar, i12, 0, fVar3, arrayList2, mVar2);
                } else {
                    eVar = this;
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                this = eVar;
                i10 = i12;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            e eVar2 = this;
            int i13 = i10;
            f fVar5 = fVar2;
            ArrayList<m> arrayList3 = arrayList;
            for (d dVar2 : pVar.f13544i.f13493k) {
                if (dVar2 instanceof f) {
                    eVar2.a((f) dVar2, i13, 1, fVar5, arrayList3, mVar2);
                }
            }
            if (i13 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f13518k.f13493k) {
                    if (dVar3 instanceof f) {
                        eVar2.a((f) dVar3, i13, 2, fVar5, arrayList3, mVar2);
                    }
                }
            }
            for (f fVar6 : pVar.f13543h.f13494l) {
                if (fVar6 == fVar5) {
                    mVar2.f13512b = true;
                }
                eVar2.a(fVar6, i13, 0, fVar5, arrayList3, mVar2);
            }
            for (f fVar7 : pVar.f13544i.f13494l) {
                if (fVar7 == fVar5) {
                    mVar2.f13512b = true;
                }
                eVar2.a(fVar7, i13, 1, fVar5, arrayList3, mVar2);
            }
            if (i13 == 1 && (pVar instanceof n)) {
                Iterator<f> it = ((n) pVar).f13518k.f13494l.iterator();
                while (it.hasNext()) {
                    eVar2.a(it.next(), i13, 2, fVar5, arrayList3, mVar2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private boolean b(X.f fVar) {
        X.e.b bVar;
        int i10;
        char c10;
        X.e.b bVar2;
        X.e.b bVar3;
        X.e.b bVar4;
        X.e.b bVar5;
        for (X.e eVar : fVar.f13013L0) {
            X.e.b[] bVarArr = eVar.f12898Z;
            X.e.b bVar6 = bVarArr[0];
            X.e.b bVar7 = bVarArr[1];
            if (eVar.T() == 8) {
                eVar.f12899a = true;
            } else {
                if (eVar.f12865B < 1.0f && bVar6 == X.e.b.MATCH_CONSTRAINT) {
                    eVar.f12943w = 2;
                }
                if (eVar.f12871E < 1.0f && bVar7 == X.e.b.MATCH_CONSTRAINT) {
                    eVar.f12945x = 2;
                }
                if (eVar.t() > 0.0f) {
                    X.e.b bVar8 = X.e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == X.e.b.WRAP_CONTENT || bVar7 == X.e.b.FIXED)) {
                        eVar.f12943w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == X.e.b.WRAP_CONTENT || bVar6 == X.e.b.FIXED)) {
                        eVar.f12945x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (eVar.f12943w == 0) {
                            eVar.f12943w = 3;
                        }
                        if (eVar.f12945x == 0) {
                            eVar.f12945x = 3;
                        }
                    }
                }
                X.e.b bVar9 = X.e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar.f12943w == 1 && (eVar.f12887O.f12847f == null || eVar.f12889Q.f12847f == null)) {
                    bVar6 = X.e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && eVar.f12945x == 1 && (eVar.f12888P.f12847f == null || eVar.f12890R.f12847f == null)) {
                    bVar7 = X.e.b.WRAP_CONTENT;
                }
                l lVar = eVar.f12907e;
                lVar.f13539d = bVar6;
                int i11 = eVar.f12943w;
                lVar.f13536a = i11;
                n nVar = eVar.f12909f;
                nVar.f13539d = bVar7;
                int i12 = eVar.f12945x;
                nVar.f13536a = i12;
                X.e.b bVar10 = X.e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == X.e.b.FIXED || bVar6 == X.e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == X.e.b.FIXED || bVar7 == X.e.b.WRAP_CONTENT)) {
                    X.e.b bVar11 = bVar7;
                    X.e.b bVar12 = bVar6;
                    int iU = eVar.U();
                    if (bVar12 == bVar10) {
                        iU = (fVar.U() - eVar.f12887O.f12848g) - eVar.f12889Q.f12848g;
                        bVar12 = X.e.b.FIXED;
                    }
                    int i13 = iU;
                    int iV = eVar.v();
                    if (bVar11 == bVar10) {
                        iV = (fVar.v() - eVar.f12888P.f12848g) - eVar.f12890R.f12848g;
                        bVar11 = X.e.b.FIXED;
                    }
                    l(eVar, bVar12, i13, bVar11, iV);
                    eVar.f12907e.f13540e.d(eVar.U());
                    eVar.f12909f.f13540e.d(eVar.v());
                    eVar.f12899a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        X.e.b bVar13 = X.e.b.WRAP_CONTENT;
                        c10 = 0;
                        if (bVar7 != bVar13 && bVar7 != X.e.b.FIXED) {
                            bVar = bVar7;
                            i10 = 3;
                        } else if (i11 == 3) {
                            if (bVar7 == bVar13) {
                                l(eVar, bVar13, 0, bVar13, 0);
                            }
                            int iV2 = eVar.v();
                            int i14 = (int) ((iV2 * eVar.f12906d0) + 0.5f);
                            X.e.b bVar14 = X.e.b.FIXED;
                            l(eVar, bVar14, i14, bVar14, iV2);
                            eVar.f12907e.f13540e.d(eVar.U());
                            eVar.f12909f.f13540e.d(eVar.v());
                            eVar.f12899a = true;
                        } else if (i11 == 1) {
                            l(eVar, bVar13, 0, bVar7, 0);
                            eVar.f12907e.f13540e.f13504m = eVar.U();
                        } else {
                            bVar = bVar7;
                            i10 = 3;
                            if (i11 == 2) {
                                X.e.b bVar15 = fVar.f12898Z[0];
                                X.e.b bVar16 = X.e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    l(eVar, bVar16, (int) ((eVar.f12865B * fVar.U()) + 0.5f), bVar, eVar.v());
                                    eVar.f12907e.f13540e.d(eVar.U());
                                    eVar.f12909f.f13540e.d(eVar.v());
                                    eVar.f12899a = true;
                                }
                            } else {
                                X.d[] dVarArr = eVar.f12895W;
                                if (dVarArr[0].f12847f == null || dVarArr[1].f12847f == null) {
                                    l(eVar, bVar13, 0, bVar, 0);
                                    eVar.f12907e.f13540e.d(eVar.U());
                                    eVar.f12909f.f13540e.d(eVar.v());
                                    eVar.f12899a = true;
                                } else if (bVar == bVar2 || !(bVar6 == (bVar4 = X.e.b.WRAP_CONTENT) || bVar6 == X.e.b.FIXED)) {
                                    bVar3 = bVar6;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i11 == 1 || i12 == 1) {
                                            X.e.b bVar17 = X.e.b.WRAP_CONTENT;
                                            l(eVar, bVar17, 0, bVar17, 0);
                                            eVar.f12907e.f13540e.f13504m = eVar.U();
                                            eVar.f12909f.f13540e.f13504m = eVar.v();
                                        } else if (i12 == 2 && i11 == 2) {
                                            X.e.b[] bVarArr2 = fVar.f12898Z;
                                            X.e.b bVar18 = bVarArr2[c10];
                                            X.e.b bVar19 = X.e.b.FIXED;
                                            if (bVar18 == bVar19 && bVarArr2[1] == bVar19) {
                                                l(eVar, bVar19, (int) ((eVar.f12865B * fVar.U()) + 0.5f), bVar19, (int) ((eVar.f12871E * fVar.v()) + 0.5f));
                                                eVar.f12907e.f13540e.d(eVar.U());
                                                eVar.f12909f.f13540e.d(eVar.v());
                                                eVar.f12899a = true;
                                            }
                                        }
                                    }
                                } else if (i12 == i10) {
                                    if (bVar6 == bVar4) {
                                        l(eVar, bVar4, 0, bVar4, 0);
                                    }
                                    int iU2 = eVar.U();
                                    float f10 = eVar.f12906d0;
                                    if (eVar.u() == -1) {
                                        f10 = 1.0f / f10;
                                    }
                                    X.e.b bVar20 = X.e.b.FIXED;
                                    l(eVar, bVar20, iU2, bVar20, (int) ((iU2 * f10) + 0.5f));
                                    eVar.f12907e.f13540e.d(eVar.U());
                                    eVar.f12909f.f13540e.d(eVar.v());
                                    eVar.f12899a = true;
                                } else if (i12 == 1) {
                                    l(eVar, bVar6, 0, bVar4, 0);
                                    eVar.f12909f.f13540e.f13504m = eVar.v();
                                } else {
                                    bVar3 = bVar6;
                                    if (i12 == 2) {
                                        X.e.b bVar21 = fVar.f12898Z[1];
                                        bVar5 = bVar;
                                        X.e.b bVar22 = X.e.b.FIXED;
                                        if (bVar21 == bVar22 || bVar21 == bVar10) {
                                            l(eVar, bVar3, eVar.U(), bVar22, (int) ((eVar.f12871E * fVar.v()) + 0.5f));
                                            eVar.f12907e.f13540e.d(eVar.U());
                                            eVar.f12909f.f13540e.d(eVar.v());
                                            eVar.f12899a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar5 = bVar;
                                        X.d[] dVarArr2 = eVar.f12895W;
                                        if (dVarArr2[2].f12847f == null || dVarArr2[i10].f12847f == null) {
                                            l(eVar, bVar4, 0, bVar5, 0);
                                            eVar.f12907e.f13540e.d(eVar.U());
                                            eVar.f12909f.f13540e.d(eVar.v());
                                            eVar.f12899a = true;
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
                        i10 = 3;
                        c10 = 0;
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

    private int e(X.f fVar, int i10) {
        int size = this.f13482i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, this.f13482i.get(i11).b(fVar, i10));
        }
        return (int) jMax;
    }

    private void i(p pVar, int i10, ArrayList<m> arrayList) {
        for (d dVar : pVar.f13543h.f13493k) {
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, pVar.f13544i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f13543h, i10, 0, pVar.f13544i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f13544i.f13493k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, pVar.f13543h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f13544i, i10, 1, pVar.f13543h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (d dVar3 : ((n) pVar).f13518k.f13493k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    private void l(X.e eVar, X.e.b bVar, int i10, X.e.b bVar2, int i11) {
        b.a aVar = this.f13481h;
        aVar.f13462a = bVar;
        aVar.f13463b = bVar2;
        aVar.f13464c = i10;
        aVar.f13465d = i11;
        this.f13480g.b(eVar, aVar);
        eVar.h1(this.f13481h.f13466e);
        eVar.I0(this.f13481h.f13467f);
        eVar.H0(this.f13481h.f13469h);
        eVar.x0(this.f13481h.f13468g);
    }

    public void c() {
        d(this.f13478e);
        this.f13482i.clear();
        m.f13510h = 0;
        i(this.f13474a.f12907e, 0, this.f13482i);
        i(this.f13474a.f12909f, 1, this.f13482i);
        this.f13475b = false;
    }

    public void d(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f13477d.f12907e.f();
        this.f13477d.f12909f.f();
        arrayList.add(this.f13477d.f12907e);
        arrayList.add(this.f13477d.f12909f);
        HashSet hashSet = null;
        for (X.e eVar : this.f13477d.f13013L0) {
            if (eVar instanceof X.g) {
                arrayList.add(new j(eVar));
            } else {
                if (eVar.g0()) {
                    if (eVar.f12903c == null) {
                        eVar.f12903c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f12903c);
                } else {
                    arrayList.add(eVar.f12907e);
                }
                if (eVar.i0()) {
                    if (eVar.f12905d == null) {
                        eVar.f12905d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f12905d);
                } else {
                    arrayList.add(eVar.f12909f);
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
            if (pVar.f13537b != this.f13477d) {
                pVar.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f13475b || this.f13476c) {
            for (X.e eVar : this.f13474a.f13013L0) {
                eVar.l();
                eVar.f12899a = false;
                eVar.f12907e.r();
                eVar.f12909f.q();
            }
            this.f13474a.l();
            X.f fVar = this.f13474a;
            fVar.f12899a = false;
            fVar.f12907e.r();
            this.f13474a.f12909f.q();
            this.f13476c = false;
        }
        if (b(this.f13477d)) {
            return false;
        }
        this.f13474a.j1(0);
        this.f13474a.k1(0);
        X.e.b bVarS = this.f13474a.s(0);
        X.e.b bVarS2 = this.f13474a.s(1);
        if (this.f13475b) {
            c();
        }
        int iV = this.f13474a.V();
        int iW = this.f13474a.W();
        this.f13474a.f12907e.f13543h.d(iV);
        this.f13474a.f12909f.f13543h.d(iW);
        m();
        X.e.b bVar = X.e.b.WRAP_CONTENT;
        if (bVarS == bVar || bVarS2 == bVar) {
            if (z10) {
                Iterator<p> it = this.f13478e.iterator();
                while (it.hasNext()) {
                    if (!it.next().m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarS == X.e.b.WRAP_CONTENT) {
                this.f13474a.M0(X.e.b.FIXED);
                X.f fVar2 = this.f13474a;
                fVar2.h1(e(fVar2, 0));
                X.f fVar3 = this.f13474a;
                fVar3.f12907e.f13540e.d(fVar3.U());
            }
            if (z10 && bVarS2 == X.e.b.WRAP_CONTENT) {
                this.f13474a.d1(X.e.b.FIXED);
                X.f fVar4 = this.f13474a;
                fVar4.I0(e(fVar4, 1));
                X.f fVar5 = this.f13474a;
                fVar5.f12909f.f13540e.d(fVar5.v());
            }
        }
        X.f fVar6 = this.f13474a;
        X.e.b bVar2 = fVar6.f12898Z[0];
        X.e.b bVar3 = X.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == X.e.b.MATCH_PARENT) {
            int iU = fVar6.U() + iV;
            this.f13474a.f12907e.f13544i.d(iU);
            this.f13474a.f12907e.f13540e.d(iU - iV);
            m();
            X.f fVar7 = this.f13474a;
            X.e.b bVar4 = fVar7.f12898Z[1];
            if (bVar4 == bVar3 || bVar4 == X.e.b.MATCH_PARENT) {
                int iV2 = fVar7.v() + iW;
                this.f13474a.f12909f.f13544i.d(iV2);
                this.f13474a.f12909f.f13540e.d(iV2 - iW);
            }
            m();
            z11 = true;
        } else {
            z11 = false;
        }
        for (p pVar : this.f13478e) {
            if (pVar.f13537b != this.f13474a || pVar.f13542g) {
                pVar.e();
            }
        }
        for (p pVar2 : this.f13478e) {
            if (z11 || pVar2.f13537b != this.f13474a) {
                if (!pVar2.f13543h.f13492j || ((!pVar2.f13544i.f13492j && !(pVar2 instanceof j)) || (!pVar2.f13540e.f13492j && !(pVar2 instanceof c) && !(pVar2 instanceof j)))) {
                    this.f13474a.M0(bVarS);
                    this.f13474a.d1(bVarS2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f13474a.M0(bVarS);
        this.f13474a.d1(bVarS2);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f13475b) {
            for (X.e eVar : this.f13474a.f13013L0) {
                eVar.l();
                eVar.f12899a = false;
                l lVar = eVar.f12907e;
                lVar.f13540e.f13492j = false;
                lVar.f13542g = false;
                lVar.r();
                n nVar = eVar.f12909f;
                nVar.f13540e.f13492j = false;
                nVar.f13542g = false;
                nVar.q();
            }
            this.f13474a.l();
            X.f fVar = this.f13474a;
            fVar.f12899a = false;
            l lVar2 = fVar.f12907e;
            lVar2.f13540e.f13492j = false;
            lVar2.f13542g = false;
            lVar2.r();
            n nVar2 = this.f13474a.f12909f;
            nVar2.f13540e.f13492j = false;
            nVar2.f13542g = false;
            nVar2.q();
            c();
        }
        if (b(this.f13477d)) {
            return false;
        }
        this.f13474a.j1(0);
        this.f13474a.k1(0);
        this.f13474a.f12907e.f13543h.d(0);
        this.f13474a.f12909f.f13543h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z10, int i10) {
        boolean z11;
        X.e.b bVar;
        boolean z12 = false;
        X.e.b bVarS = this.f13474a.s(0);
        X.e.b bVarS2 = this.f13474a.s(1);
        int iV = this.f13474a.V();
        int iW = this.f13474a.W();
        if (z10 && (bVarS == (bVar = X.e.b.WRAP_CONTENT) || bVarS2 == bVar)) {
            for (p pVar : this.f13478e) {
                if (pVar.f13541f == i10 && !pVar.m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarS == X.e.b.WRAP_CONTENT) {
                    this.f13474a.M0(X.e.b.FIXED);
                    X.f fVar = this.f13474a;
                    fVar.h1(e(fVar, 0));
                    X.f fVar2 = this.f13474a;
                    fVar2.f12907e.f13540e.d(fVar2.U());
                }
            } else if (z10 && bVarS2 == X.e.b.WRAP_CONTENT) {
                this.f13474a.d1(X.e.b.FIXED);
                X.f fVar3 = this.f13474a;
                fVar3.I0(e(fVar3, 1));
                X.f fVar4 = this.f13474a;
                fVar4.f12909f.f13540e.d(fVar4.v());
            }
        }
        if (i10 == 0) {
            X.f fVar5 = this.f13474a;
            X.e.b bVar2 = fVar5.f12898Z[0];
            if (bVar2 == X.e.b.FIXED || bVar2 == X.e.b.MATCH_PARENT) {
                int iU = fVar5.U() + iV;
                this.f13474a.f12907e.f13544i.d(iU);
                this.f13474a.f12907e.f13540e.d(iU - iV);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            X.f fVar6 = this.f13474a;
            X.e.b bVar3 = fVar6.f12898Z[1];
            if (bVar3 == X.e.b.FIXED || bVar3 == X.e.b.MATCH_PARENT) {
                int iV2 = fVar6.v() + iW;
                this.f13474a.f12909f.f13544i.d(iV2);
                this.f13474a.f12909f.f13540e.d(iV2 - iW);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m();
        for (p pVar2 : this.f13478e) {
            if (pVar2.f13541f == i10 && (pVar2.f13537b != this.f13474a || pVar2.f13542g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : this.f13478e) {
            if (pVar3.f13541f == i10 && (z11 || pVar3.f13537b != this.f13474a)) {
                if (!pVar3.f13543h.f13492j || !pVar3.f13544i.f13492j || (!(pVar3 instanceof c) && !pVar3.f13540e.f13492j)) {
                    this.f13474a.M0(bVarS);
                    this.f13474a.d1(bVarS2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f13474a.M0(bVarS);
        this.f13474a.d1(bVarS2);
        return z12;
    }

    public void j() {
        this.f13475b = true;
    }

    public void k() {
        this.f13476c = true;
    }

    public void m() {
        e eVar;
        g gVar;
        for (X.e eVar2 : this.f13474a.f13013L0) {
            if (!eVar2.f12899a) {
                X.e.b[] bVarArr = eVar2.f12898Z;
                boolean z10 = false;
                X.e.b bVar = bVarArr[0];
                X.e.b bVar2 = bVarArr[1];
                int i10 = eVar2.f12943w;
                int i11 = eVar2.f12945x;
                X.e.b bVar3 = X.e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == X.e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == X.e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                g gVar2 = eVar2.f12907e.f13540e;
                boolean z12 = gVar2.f13492j;
                g gVar3 = eVar2.f12909f.f13540e;
                boolean z13 = gVar3.f13492j;
                if (z12 && z13) {
                    X.e.b bVar4 = X.e.b.FIXED;
                    eVar = this;
                    eVar.l(eVar2, bVar4, gVar2.f13489g, bVar4, gVar3.f13489g);
                    eVar2.f12899a = true;
                } else if (z12 && z10) {
                    eVar = this;
                    eVar.l(eVar2, X.e.b.FIXED, gVar2.f13489g, bVar3, gVar3.f13489g);
                    if (bVar2 == X.e.b.MATCH_CONSTRAINT) {
                        eVar2.f12909f.f13540e.f13504m = eVar2.v();
                    } else {
                        eVar2.f12909f.f13540e.d(eVar2.v());
                        eVar2.f12899a = true;
                    }
                } else {
                    eVar = this;
                    if (z13 && z11) {
                        eVar.l(eVar2, bVar3, gVar2.f13489g, X.e.b.FIXED, gVar3.f13489g);
                        if (bVar == X.e.b.MATCH_CONSTRAINT) {
                            eVar2.f12907e.f13540e.f13504m = eVar2.U();
                        } else {
                            eVar2.f12907e.f13540e.d(eVar2.U());
                            eVar2.f12899a = true;
                        }
                    }
                }
                if (eVar2.f12899a && (gVar = eVar2.f12909f.f13519l) != null) {
                    gVar.d(eVar2.n());
                }
                this = eVar;
            }
        }
    }

    public void n(b.InterfaceC0151b interfaceC0151b) {
        this.f13480g = interfaceC0151b;
    }
}
