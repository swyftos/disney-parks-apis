package Y;

/* JADX INFO: compiled from: VerticalWidgetRun.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f13518k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f13519l;

    /* JADX INFO: compiled from: VerticalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13520a;

        static {
            int[] iArr = new int[p.b.values().length];
            f13520a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13520a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13520a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(X.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f13518k = fVar;
        this.f13519l = null;
        this.f13543h.f13487e = f.a.TOP;
        this.f13544i.f13487e = f.a.BOTTOM;
        fVar.f13487e = f.a.BASELINE;
        this.f13541f = 1;
    }

    @Override // Y.p, Y.d
    public void a(d dVar) {
        float f10;
        float fT;
        float fT2;
        int i10;
        int i11 = a.f13520a[this.f13545j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            X.e eVar = this.f13537b;
            n(dVar, eVar.f12888P, eVar.f12890R, 1);
            return;
        }
        g gVar = this.f13540e;
        if (gVar.f13485c && !gVar.f13492j && this.f13539d == X.e.b.MATCH_CONSTRAINT) {
            X.e eVar2 = this.f13537b;
            int i12 = eVar2.f12945x;
            if (i12 == 2) {
                X.e eVarI = eVar2.I();
                if (eVarI != null) {
                    g gVar2 = eVarI.f12909f.f13540e;
                    if (gVar2.f13492j) {
                        this.f13540e.d((int) ((gVar2.f13489g * this.f13537b.f12871E) + 0.5f));
                    }
                }
            } else if (i12 == 3 && eVar2.f12907e.f13540e.f13492j) {
                int iU = eVar2.u();
                if (iU != -1) {
                    if (iU == 0) {
                        X.e eVar3 = this.f13537b;
                        fT2 = eVar3.f12907e.f13540e.f13489g * eVar3.t();
                        i10 = (int) (fT2 + 0.5f);
                    } else if (iU != 1) {
                        i10 = 0;
                    } else {
                        X.e eVar4 = this.f13537b;
                        f10 = eVar4.f12907e.f13540e.f13489g;
                        fT = eVar4.t();
                    }
                    this.f13540e.d(i10);
                } else {
                    X.e eVar5 = this.f13537b;
                    f10 = eVar5.f12907e.f13540e.f13489g;
                    fT = eVar5.t();
                }
                fT2 = f10 / fT;
                i10 = (int) (fT2 + 0.5f);
                this.f13540e.d(i10);
            }
        }
        f fVar = this.f13543h;
        if (fVar.f13485c) {
            f fVar2 = this.f13544i;
            if (fVar2.f13485c) {
                if (fVar.f13492j && fVar2.f13492j && this.f13540e.f13492j) {
                    return;
                }
                if (!this.f13540e.f13492j && this.f13539d == X.e.b.MATCH_CONSTRAINT) {
                    X.e eVar6 = this.f13537b;
                    if (eVar6.f12943w == 0 && !eVar6.i0()) {
                        f fVar3 = this.f13543h.f13494l.get(0);
                        f fVar4 = this.f13544i.f13494l.get(0);
                        int i13 = fVar3.f13489g;
                        f fVar5 = this.f13543h;
                        int i14 = i13 + fVar5.f13488f;
                        int i15 = fVar4.f13489g + this.f13544i.f13488f;
                        fVar5.d(i14);
                        this.f13544i.d(i15);
                        this.f13540e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f13540e.f13492j && this.f13539d == X.e.b.MATCH_CONSTRAINT && this.f13536a == 1 && this.f13543h.f13494l.size() > 0 && this.f13544i.f13494l.size() > 0) {
                    f fVar6 = this.f13543h.f13494l.get(0);
                    int i16 = (this.f13544i.f13494l.get(0).f13489g + this.f13544i.f13488f) - (fVar6.f13489g + this.f13543h.f13488f);
                    g gVar3 = this.f13540e;
                    int i17 = gVar3.f13504m;
                    if (i16 < i17) {
                        gVar3.d(i16);
                    } else {
                        gVar3.d(i17);
                    }
                }
                if (this.f13540e.f13492j && this.f13543h.f13494l.size() > 0 && this.f13544i.f13494l.size() > 0) {
                    f fVar7 = this.f13543h.f13494l.get(0);
                    f fVar8 = this.f13544i.f13494l.get(0);
                    int i18 = fVar7.f13489g + this.f13543h.f13488f;
                    int i19 = fVar8.f13489g + this.f13544i.f13488f;
                    float fP = this.f13537b.P();
                    if (fVar7 == fVar8) {
                        i18 = fVar7.f13489g;
                        i19 = fVar8.f13489g;
                        fP = 0.5f;
                    }
                    this.f13543h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f13540e.f13489g) * fP)));
                    this.f13544i.d(this.f13543h.f13489g + this.f13540e.f13489g);
                }
            }
        }
    }

    @Override // Y.p
    void d() {
        X.e eVarI;
        X.e eVarI2;
        X.e eVar = this.f13537b;
        if (eVar.f12899a) {
            this.f13540e.d(eVar.v());
        }
        if (!this.f13540e.f13492j) {
            this.f13539d = this.f13537b.R();
            if (this.f13537b.X()) {
                this.f13519l = new Y.a(this);
            }
            X.e.b bVar = this.f13539d;
            if (bVar != X.e.b.MATCH_CONSTRAINT) {
                if (bVar == X.e.b.MATCH_PARENT && (eVarI2 = this.f13537b.I()) != null && eVarI2.R() == X.e.b.FIXED) {
                    int iV = (eVarI2.v() - this.f13537b.f12888P.e()) - this.f13537b.f12890R.e();
                    b(this.f13543h, eVarI2.f12909f.f13543h, this.f13537b.f12888P.e());
                    b(this.f13544i, eVarI2.f12909f.f13544i, -this.f13537b.f12890R.e());
                    this.f13540e.d(iV);
                    return;
                }
                if (this.f13539d == X.e.b.FIXED) {
                    this.f13540e.d(this.f13537b.v());
                }
            }
        } else if (this.f13539d == X.e.b.MATCH_PARENT && (eVarI = this.f13537b.I()) != null && eVarI.R() == X.e.b.FIXED) {
            b(this.f13543h, eVarI.f12909f.f13543h, this.f13537b.f12888P.e());
            b(this.f13544i, eVarI.f12909f.f13544i, -this.f13537b.f12890R.e());
            return;
        }
        g gVar = this.f13540e;
        boolean z10 = gVar.f13492j;
        if (z10) {
            X.e eVar2 = this.f13537b;
            if (eVar2.f12899a) {
                X.d[] dVarArr = eVar2.f12895W;
                X.d dVar = dVarArr[2];
                X.d dVar2 = dVar.f12847f;
                if (dVar2 != null && dVarArr[3].f12847f != null) {
                    if (eVar2.i0()) {
                        this.f13543h.f13488f = this.f13537b.f12895W[2].e();
                        this.f13544i.f13488f = -this.f13537b.f12895W[3].e();
                    } else {
                        f fVarH = h(this.f13537b.f12895W[2]);
                        if (fVarH != null) {
                            b(this.f13543h, fVarH, this.f13537b.f12895W[2].e());
                        }
                        f fVarH2 = h(this.f13537b.f12895W[3]);
                        if (fVarH2 != null) {
                            b(this.f13544i, fVarH2, -this.f13537b.f12895W[3].e());
                        }
                        this.f13543h.f13484b = true;
                        this.f13544i.f13484b = true;
                    }
                    if (this.f13537b.X()) {
                        b(this.f13518k, this.f13543h, this.f13537b.n());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f13543h, fVarH3, this.f13537b.f12895W[2].e());
                        b(this.f13544i, this.f13543h, this.f13540e.f13489g);
                        if (this.f13537b.X()) {
                            b(this.f13518k, this.f13543h, this.f13537b.n());
                            return;
                        }
                        return;
                    }
                    return;
                }
                X.d dVar3 = dVarArr[3];
                if (dVar3.f12847f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f13544i, fVarH4, -this.f13537b.f12895W[3].e());
                        b(this.f13543h, this.f13544i, -this.f13540e.f13489g);
                    }
                    if (this.f13537b.X()) {
                        b(this.f13518k, this.f13543h, this.f13537b.n());
                        return;
                    }
                    return;
                }
                X.d dVar4 = dVarArr[4];
                if (dVar4.f12847f != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f13518k, fVarH5, 0);
                        b(this.f13543h, this.f13518k, -this.f13537b.n());
                        b(this.f13544i, this.f13543h, this.f13540e.f13489g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof X.h) || eVar2.I() == null || this.f13537b.m(X.d.b.CENTER).f12847f != null) {
                    return;
                }
                b(this.f13543h, this.f13537b.I().f12909f.f13543h, this.f13537b.W());
                b(this.f13544i, this.f13543h, this.f13540e.f13489g);
                if (this.f13537b.X()) {
                    b(this.f13518k, this.f13543h, this.f13537b.n());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f13539d != X.e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            X.e eVar3 = this.f13537b;
            int i10 = eVar3.f12945x;
            if (i10 == 2) {
                X.e eVarI3 = eVar3.I();
                if (eVarI3 != null) {
                    g gVar2 = eVarI3.f12909f.f13540e;
                    this.f13540e.f13494l.add(gVar2);
                    gVar2.f13493k.add(this.f13540e);
                    g gVar3 = this.f13540e;
                    gVar3.f13484b = true;
                    gVar3.f13493k.add(this.f13543h);
                    this.f13540e.f13493k.add(this.f13544i);
                }
            } else if (i10 == 3 && !eVar3.i0()) {
                X.e eVar4 = this.f13537b;
                if (eVar4.f12943w != 3) {
                    g gVar4 = eVar4.f12907e.f13540e;
                    this.f13540e.f13494l.add(gVar4);
                    gVar4.f13493k.add(this.f13540e);
                    g gVar5 = this.f13540e;
                    gVar5.f13484b = true;
                    gVar5.f13493k.add(this.f13543h);
                    this.f13540e.f13493k.add(this.f13544i);
                }
            }
        }
        X.e eVar5 = this.f13537b;
        X.d[] dVarArr2 = eVar5.f12895W;
        X.d dVar5 = dVarArr2[2];
        X.d dVar6 = dVar5.f12847f;
        if (dVar6 != null && dVarArr2[3].f12847f != null) {
            if (eVar5.i0()) {
                this.f13543h.f13488f = this.f13537b.f12895W[2].e();
                this.f13544i.f13488f = -this.f13537b.f12895W[3].e();
            } else {
                f fVarH6 = h(this.f13537b.f12895W[2]);
                f fVarH7 = h(this.f13537b.f12895W[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f13545j = p.b.CENTER;
            }
            if (this.f13537b.X()) {
                c(this.f13518k, this.f13543h, 1, this.f13519l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f13543h, fVarH8, this.f13537b.f12895W[2].e());
                c(this.f13544i, this.f13543h, 1, this.f13540e);
                if (this.f13537b.X()) {
                    c(this.f13518k, this.f13543h, 1, this.f13519l);
                }
                X.e.b bVar2 = this.f13539d;
                X.e.b bVar3 = X.e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f13537b.t() > 0.0f) {
                    l lVar = this.f13537b.f12907e;
                    if (lVar.f13539d == bVar3) {
                        lVar.f13540e.f13493k.add(this.f13540e);
                        this.f13540e.f13494l.add(this.f13537b.f12907e.f13540e);
                        this.f13540e.f13483a = this;
                    }
                }
            }
        } else {
            X.d dVar7 = dVarArr2[3];
            if (dVar7.f12847f != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f13544i, fVarH9, -this.f13537b.f12895W[3].e());
                    c(this.f13543h, this.f13544i, -1, this.f13540e);
                    if (this.f13537b.X()) {
                        c(this.f13518k, this.f13543h, 1, this.f13519l);
                    }
                }
            } else {
                X.d dVar8 = dVarArr2[4];
                if (dVar8.f12847f != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f13518k, fVarH10, 0);
                        c(this.f13543h, this.f13518k, -1, this.f13519l);
                        c(this.f13544i, this.f13543h, 1, this.f13540e);
                    }
                } else if (!(eVar5 instanceof X.h) && eVar5.I() != null) {
                    b(this.f13543h, this.f13537b.I().f12909f.f13543h, this.f13537b.W());
                    c(this.f13544i, this.f13543h, 1, this.f13540e);
                    if (this.f13537b.X()) {
                        c(this.f13518k, this.f13543h, 1, this.f13519l);
                    }
                    X.e.b bVar4 = this.f13539d;
                    X.e.b bVar5 = X.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f13537b.t() > 0.0f) {
                        l lVar2 = this.f13537b.f12907e;
                        if (lVar2.f13539d == bVar5) {
                            lVar2.f13540e.f13493k.add(this.f13540e);
                            this.f13540e.f13494l.add(this.f13537b.f12907e.f13540e);
                            this.f13540e.f13483a = this;
                        }
                    }
                }
            }
        }
        if (this.f13540e.f13494l.size() == 0) {
            this.f13540e.f13485c = true;
        }
    }

    @Override // Y.p
    public void e() {
        f fVar = this.f13543h;
        if (fVar.f13492j) {
            this.f13537b.k1(fVar.f13489g);
        }
    }

    @Override // Y.p
    void f() {
        this.f13538c = null;
        this.f13543h.c();
        this.f13544i.c();
        this.f13518k.c();
        this.f13540e.c();
        this.f13542g = false;
    }

    @Override // Y.p
    boolean m() {
        return this.f13539d != X.e.b.MATCH_CONSTRAINT || this.f13537b.f12945x == 0;
    }

    void q() {
        this.f13542g = false;
        this.f13543h.c();
        this.f13543h.f13492j = false;
        this.f13544i.c();
        this.f13544i.f13492j = false;
        this.f13518k.c();
        this.f13518k.f13492j = false;
        this.f13540e.f13492j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f13537b.r();
    }
}
