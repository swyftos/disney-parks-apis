package Y;

/* JADX INFO: compiled from: VerticalWidgetRun.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f5223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f5224l;

    /* JADX INFO: compiled from: VerticalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5225a;

        static {
            int[] iArr = new int[p.b.values().length];
            f5225a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5225a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5225a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(X.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f5223k = fVar;
        this.f5224l = null;
        this.f5248h.f5192e = f.a.TOP;
        this.f5249i.f5192e = f.a.BOTTOM;
        fVar.f5192e = f.a.BASELINE;
        this.f5246f = 1;
    }

    @Override // Y.p, Y.d
    public void a(d dVar) {
        float f5;
        float fT;
        float fT2;
        int i5;
        int i6 = a.f5225a[this.f5250j.ordinal()];
        if (i6 == 1) {
            p(dVar);
        } else if (i6 == 2) {
            o(dVar);
        } else if (i6 == 3) {
            X.e eVar = this.f5242b;
            n(dVar, eVar.f4806P, eVar.f4808R, 1);
            return;
        }
        g gVar = this.f5245e;
        if (gVar.f5190c && !gVar.f5197j && this.f5244d == X.e.b.MATCH_CONSTRAINT) {
            X.e eVar2 = this.f5242b;
            int i7 = eVar2.f4863x;
            if (i7 == 2) {
                X.e eVarI = eVar2.I();
                if (eVarI != null) {
                    g gVar2 = eVarI.f4827f.f5245e;
                    if (gVar2.f5197j) {
                        this.f5245e.d((int) ((gVar2.f5194g * this.f5242b.f4789E) + 0.5f));
                    }
                }
            } else if (i7 == 3 && eVar2.f4825e.f5245e.f5197j) {
                int iU = eVar2.u();
                if (iU != -1) {
                    if (iU == 0) {
                        X.e eVar3 = this.f5242b;
                        fT2 = eVar3.f4825e.f5245e.f5194g * eVar3.t();
                        i5 = (int) (fT2 + 0.5f);
                    } else if (iU != 1) {
                        i5 = 0;
                    } else {
                        X.e eVar4 = this.f5242b;
                        f5 = eVar4.f4825e.f5245e.f5194g;
                        fT = eVar4.t();
                    }
                    this.f5245e.d(i5);
                } else {
                    X.e eVar5 = this.f5242b;
                    f5 = eVar5.f4825e.f5245e.f5194g;
                    fT = eVar5.t();
                }
                fT2 = f5 / fT;
                i5 = (int) (fT2 + 0.5f);
                this.f5245e.d(i5);
            }
        }
        f fVar = this.f5248h;
        if (fVar.f5190c) {
            f fVar2 = this.f5249i;
            if (fVar2.f5190c) {
                if (fVar.f5197j && fVar2.f5197j && this.f5245e.f5197j) {
                    return;
                }
                if (!this.f5245e.f5197j && this.f5244d == X.e.b.MATCH_CONSTRAINT) {
                    X.e eVar6 = this.f5242b;
                    if (eVar6.f4861w == 0 && !eVar6.i0()) {
                        f fVar3 = this.f5248h.f5199l.get(0);
                        f fVar4 = this.f5249i.f5199l.get(0);
                        int i8 = fVar3.f5194g;
                        f fVar5 = this.f5248h;
                        int i9 = i8 + fVar5.f5193f;
                        int i10 = fVar4.f5194g + this.f5249i.f5193f;
                        fVar5.d(i9);
                        this.f5249i.d(i10);
                        this.f5245e.d(i10 - i9);
                        return;
                    }
                }
                if (!this.f5245e.f5197j && this.f5244d == X.e.b.MATCH_CONSTRAINT && this.f5241a == 1 && this.f5248h.f5199l.size() > 0 && this.f5249i.f5199l.size() > 0) {
                    f fVar6 = this.f5248h.f5199l.get(0);
                    int i11 = (this.f5249i.f5199l.get(0).f5194g + this.f5249i.f5193f) - (fVar6.f5194g + this.f5248h.f5193f);
                    g gVar3 = this.f5245e;
                    int i12 = gVar3.f5209m;
                    if (i11 < i12) {
                        gVar3.d(i11);
                    } else {
                        gVar3.d(i12);
                    }
                }
                if (this.f5245e.f5197j && this.f5248h.f5199l.size() > 0 && this.f5249i.f5199l.size() > 0) {
                    f fVar7 = this.f5248h.f5199l.get(0);
                    f fVar8 = this.f5249i.f5199l.get(0);
                    int i13 = fVar7.f5194g + this.f5248h.f5193f;
                    int i14 = fVar8.f5194g + this.f5249i.f5193f;
                    float fP = this.f5242b.P();
                    if (fVar7 == fVar8) {
                        i13 = fVar7.f5194g;
                        i14 = fVar8.f5194g;
                        fP = 0.5f;
                    }
                    this.f5248h.d((int) (i13 + 0.5f + (((i14 - i13) - this.f5245e.f5194g) * fP)));
                    this.f5249i.d(this.f5248h.f5194g + this.f5245e.f5194g);
                }
            }
        }
    }

    @Override // Y.p
    void d() {
        X.e eVarI;
        X.e eVarI2;
        X.e eVar = this.f5242b;
        if (eVar.f4817a) {
            this.f5245e.d(eVar.v());
        }
        if (!this.f5245e.f5197j) {
            this.f5244d = this.f5242b.R();
            if (this.f5242b.X()) {
                this.f5224l = new Y.a(this);
            }
            X.e.b bVar = this.f5244d;
            if (bVar != X.e.b.MATCH_CONSTRAINT) {
                if (bVar == X.e.b.MATCH_PARENT && (eVarI2 = this.f5242b.I()) != null && eVarI2.R() == X.e.b.FIXED) {
                    int iV = (eVarI2.v() - this.f5242b.f4806P.e()) - this.f5242b.f4808R.e();
                    b(this.f5248h, eVarI2.f4827f.f5248h, this.f5242b.f4806P.e());
                    b(this.f5249i, eVarI2.f4827f.f5249i, -this.f5242b.f4808R.e());
                    this.f5245e.d(iV);
                    return;
                }
                if (this.f5244d == X.e.b.FIXED) {
                    this.f5245e.d(this.f5242b.v());
                }
            }
        } else if (this.f5244d == X.e.b.MATCH_PARENT && (eVarI = this.f5242b.I()) != null && eVarI.R() == X.e.b.FIXED) {
            b(this.f5248h, eVarI.f4827f.f5248h, this.f5242b.f4806P.e());
            b(this.f5249i, eVarI.f4827f.f5249i, -this.f5242b.f4808R.e());
            return;
        }
        g gVar = this.f5245e;
        boolean z4 = gVar.f5197j;
        if (z4) {
            X.e eVar2 = this.f5242b;
            if (eVar2.f4817a) {
                X.d[] dVarArr = eVar2.f4813W;
                X.d dVar = dVarArr[2];
                X.d dVar2 = dVar.f4765f;
                if (dVar2 != null && dVarArr[3].f4765f != null) {
                    if (eVar2.i0()) {
                        this.f5248h.f5193f = this.f5242b.f4813W[2].e();
                        this.f5249i.f5193f = -this.f5242b.f4813W[3].e();
                    } else {
                        f fVarH = h(this.f5242b.f4813W[2]);
                        if (fVarH != null) {
                            b(this.f5248h, fVarH, this.f5242b.f4813W[2].e());
                        }
                        f fVarH2 = h(this.f5242b.f4813W[3]);
                        if (fVarH2 != null) {
                            b(this.f5249i, fVarH2, -this.f5242b.f4813W[3].e());
                        }
                        this.f5248h.f5189b = true;
                        this.f5249i.f5189b = true;
                    }
                    if (this.f5242b.X()) {
                        b(this.f5223k, this.f5248h, this.f5242b.n());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f5248h, fVarH3, this.f5242b.f4813W[2].e());
                        b(this.f5249i, this.f5248h, this.f5245e.f5194g);
                        if (this.f5242b.X()) {
                            b(this.f5223k, this.f5248h, this.f5242b.n());
                            return;
                        }
                        return;
                    }
                    return;
                }
                X.d dVar3 = dVarArr[3];
                if (dVar3.f4765f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f5249i, fVarH4, -this.f5242b.f4813W[3].e());
                        b(this.f5248h, this.f5249i, -this.f5245e.f5194g);
                    }
                    if (this.f5242b.X()) {
                        b(this.f5223k, this.f5248h, this.f5242b.n());
                        return;
                    }
                    return;
                }
                X.d dVar4 = dVarArr[4];
                if (dVar4.f4765f != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f5223k, fVarH5, 0);
                        b(this.f5248h, this.f5223k, -this.f5242b.n());
                        b(this.f5249i, this.f5248h, this.f5245e.f5194g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof X.h) || eVar2.I() == null || this.f5242b.m(X.d.b.CENTER).f4765f != null) {
                    return;
                }
                b(this.f5248h, this.f5242b.I().f4827f.f5248h, this.f5242b.W());
                b(this.f5249i, this.f5248h, this.f5245e.f5194g);
                if (this.f5242b.X()) {
                    b(this.f5223k, this.f5248h, this.f5242b.n());
                    return;
                }
                return;
            }
        }
        if (z4 || this.f5244d != X.e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            X.e eVar3 = this.f5242b;
            int i5 = eVar3.f4863x;
            if (i5 == 2) {
                X.e eVarI3 = eVar3.I();
                if (eVarI3 != null) {
                    g gVar2 = eVarI3.f4827f.f5245e;
                    this.f5245e.f5199l.add(gVar2);
                    gVar2.f5198k.add(this.f5245e);
                    g gVar3 = this.f5245e;
                    gVar3.f5189b = true;
                    gVar3.f5198k.add(this.f5248h);
                    this.f5245e.f5198k.add(this.f5249i);
                }
            } else if (i5 == 3 && !eVar3.i0()) {
                X.e eVar4 = this.f5242b;
                if (eVar4.f4861w != 3) {
                    g gVar4 = eVar4.f4825e.f5245e;
                    this.f5245e.f5199l.add(gVar4);
                    gVar4.f5198k.add(this.f5245e);
                    g gVar5 = this.f5245e;
                    gVar5.f5189b = true;
                    gVar5.f5198k.add(this.f5248h);
                    this.f5245e.f5198k.add(this.f5249i);
                }
            }
        }
        X.e eVar5 = this.f5242b;
        X.d[] dVarArr2 = eVar5.f4813W;
        X.d dVar5 = dVarArr2[2];
        X.d dVar6 = dVar5.f4765f;
        if (dVar6 != null && dVarArr2[3].f4765f != null) {
            if (eVar5.i0()) {
                this.f5248h.f5193f = this.f5242b.f4813W[2].e();
                this.f5249i.f5193f = -this.f5242b.f4813W[3].e();
            } else {
                f fVarH6 = h(this.f5242b.f4813W[2]);
                f fVarH7 = h(this.f5242b.f4813W[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f5250j = p.b.CENTER;
            }
            if (this.f5242b.X()) {
                c(this.f5223k, this.f5248h, 1, this.f5224l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f5248h, fVarH8, this.f5242b.f4813W[2].e());
                c(this.f5249i, this.f5248h, 1, this.f5245e);
                if (this.f5242b.X()) {
                    c(this.f5223k, this.f5248h, 1, this.f5224l);
                }
                X.e.b bVar2 = this.f5244d;
                X.e.b bVar3 = X.e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f5242b.t() > 0.0f) {
                    l lVar = this.f5242b.f4825e;
                    if (lVar.f5244d == bVar3) {
                        lVar.f5245e.f5198k.add(this.f5245e);
                        this.f5245e.f5199l.add(this.f5242b.f4825e.f5245e);
                        this.f5245e.f5188a = this;
                    }
                }
            }
        } else {
            X.d dVar7 = dVarArr2[3];
            if (dVar7.f4765f != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f5249i, fVarH9, -this.f5242b.f4813W[3].e());
                    c(this.f5248h, this.f5249i, -1, this.f5245e);
                    if (this.f5242b.X()) {
                        c(this.f5223k, this.f5248h, 1, this.f5224l);
                    }
                }
            } else {
                X.d dVar8 = dVarArr2[4];
                if (dVar8.f4765f != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f5223k, fVarH10, 0);
                        c(this.f5248h, this.f5223k, -1, this.f5224l);
                        c(this.f5249i, this.f5248h, 1, this.f5245e);
                    }
                } else if (!(eVar5 instanceof X.h) && eVar5.I() != null) {
                    b(this.f5248h, this.f5242b.I().f4827f.f5248h, this.f5242b.W());
                    c(this.f5249i, this.f5248h, 1, this.f5245e);
                    if (this.f5242b.X()) {
                        c(this.f5223k, this.f5248h, 1, this.f5224l);
                    }
                    X.e.b bVar4 = this.f5244d;
                    X.e.b bVar5 = X.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f5242b.t() > 0.0f) {
                        l lVar2 = this.f5242b.f4825e;
                        if (lVar2.f5244d == bVar5) {
                            lVar2.f5245e.f5198k.add(this.f5245e);
                            this.f5245e.f5199l.add(this.f5242b.f4825e.f5245e);
                            this.f5245e.f5188a = this;
                        }
                    }
                }
            }
        }
        if (this.f5245e.f5199l.size() == 0) {
            this.f5245e.f5190c = true;
        }
    }

    @Override // Y.p
    public void e() {
        f fVar = this.f5248h;
        if (fVar.f5197j) {
            this.f5242b.k1(fVar.f5194g);
        }
    }

    @Override // Y.p
    void f() {
        this.f5243c = null;
        this.f5248h.c();
        this.f5249i.c();
        this.f5223k.c();
        this.f5245e.c();
        this.f5247g = false;
    }

    @Override // Y.p
    boolean m() {
        return this.f5244d != X.e.b.MATCH_CONSTRAINT || this.f5242b.f4863x == 0;
    }

    void q() {
        this.f5247g = false;
        this.f5248h.c();
        this.f5248h.f5197j = false;
        this.f5249i.c();
        this.f5249i.f5197j = false;
        this.f5223k.c();
        this.f5223k.f5197j = false;
        this.f5245e.f5197j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f5242b.r();
    }
}
