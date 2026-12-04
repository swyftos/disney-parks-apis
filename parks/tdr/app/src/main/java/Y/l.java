package Y;

/* JADX INFO: compiled from: HorizontalWidgetRun.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f5213k = new int[2];

    /* JADX INFO: compiled from: HorizontalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5214a;

        static {
            int[] iArr = new int[p.b.values().length];
            f5214a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5214a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5214a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(X.e eVar) {
        super(eVar);
        this.f5248h.f5192e = f.a.LEFT;
        this.f5249i.f5192e = f.a.RIGHT;
        this.f5246f = 0;
    }

    private void q(int[] iArr, int i5, int i6, int i7, int i8, float f5, int i9) {
        int i10 = i6 - i5;
        int i11 = i8 - i7;
        if (i9 != -1) {
            if (i9 == 0) {
                iArr[0] = (int) ((i11 * f5) + 0.5f);
                iArr[1] = i11;
                return;
            } else {
                if (i9 != 1) {
                    return;
                }
                iArr[0] = i10;
                iArr[1] = (int) ((i10 * f5) + 0.5f);
                return;
            }
        }
        int i12 = (int) ((i11 * f5) + 0.5f);
        int i13 = (int) ((i10 / f5) + 0.5f);
        if (i12 <= i10) {
            iArr[0] = i12;
            iArr[1] = i11;
        } else if (i13 <= i11) {
            iArr[0] = i10;
            iArr[1] = i13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // Y.p, Y.d
    public void a(d dVar) {
        int iG;
        int i5;
        int iG2;
        float f5;
        float fT;
        float fT2;
        int i6;
        int i7 = a.f5214a[this.f5250j.ordinal()];
        if (i7 == 1) {
            p(dVar);
        } else if (i7 == 2) {
            o(dVar);
        } else if (i7 == 3) {
            X.e eVar = this.f5242b;
            n(dVar, eVar.f4805O, eVar.f4807Q, 0);
            return;
        }
        if (!this.f5245e.f5197j && this.f5244d == X.e.b.MATCH_CONSTRAINT) {
            X.e eVar2 = this.f5242b;
            int i8 = eVar2.f4861w;
            if (i8 == 2) {
                X.e eVarI = eVar2.I();
                if (eVarI != null) {
                    g gVar = eVarI.f4825e.f5245e;
                    if (gVar.f5197j) {
                        this.f5245e.d((int) ((gVar.f5194g * this.f5242b.f4783B) + 0.5f));
                    }
                }
            } else if (i8 == 3) {
                int i9 = eVar2.f4863x;
                if (i9 == 0 || i9 == 3) {
                    n nVar = eVar2.f4827f;
                    f fVar = nVar.f5248h;
                    f fVar2 = nVar.f5249i;
                    boolean z4 = eVar2.f4805O.f4765f != null;
                    boolean z5 = eVar2.f4806P.f4765f != null;
                    boolean z6 = eVar2.f4807Q.f4765f != null;
                    boolean z7 = eVar2.f4808R.f4765f != null;
                    int iU = eVar2.u();
                    if (z4 && z5 && z6 && z7) {
                        float fT3 = this.f5242b.t();
                        if (fVar.f5197j && fVar2.f5197j) {
                            f fVar3 = this.f5248h;
                            if (fVar3.f5190c && this.f5249i.f5190c) {
                                q(f5213k, this.f5248h.f5193f + fVar3.f5199l.get(0).f5194g, this.f5249i.f5199l.get(0).f5194g - this.f5249i.f5193f, fVar.f5193f + fVar.f5194g, fVar2.f5194g - fVar2.f5193f, fT3, iU);
                                this.f5245e.d(f5213k[0]);
                                this.f5242b.f4827f.f5245e.d(f5213k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f5248h;
                        if (fVar4.f5197j) {
                            f fVar5 = this.f5249i;
                            if (fVar5.f5197j) {
                                if (!fVar.f5190c || !fVar2.f5190c) {
                                    return;
                                }
                                q(f5213k, fVar4.f5194g + fVar4.f5193f, fVar5.f5194g - fVar5.f5193f, fVar.f5193f + fVar.f5199l.get(0).f5194g, fVar2.f5199l.get(0).f5194g - fVar2.f5193f, fT3, iU);
                                this.f5245e.d(f5213k[0]);
                                this.f5242b.f4827f.f5245e.d(f5213k[1]);
                            }
                        }
                        f fVar6 = this.f5248h;
                        if (!fVar6.f5190c || !this.f5249i.f5190c || !fVar.f5190c || !fVar2.f5190c) {
                            return;
                        }
                        q(f5213k, this.f5248h.f5193f + fVar6.f5199l.get(0).f5194g, this.f5249i.f5199l.get(0).f5194g - this.f5249i.f5193f, fVar.f5193f + fVar.f5199l.get(0).f5194g, fVar2.f5199l.get(0).f5194g - fVar2.f5193f, fT3, iU);
                        this.f5245e.d(f5213k[0]);
                        this.f5242b.f4827f.f5245e.d(f5213k[1]);
                    } else if (z4 && z6) {
                        if (!this.f5248h.f5190c || !this.f5249i.f5190c) {
                            return;
                        }
                        float fT4 = this.f5242b.t();
                        int i10 = this.f5248h.f5199l.get(0).f5194g + this.f5248h.f5193f;
                        int i11 = this.f5249i.f5199l.get(0).f5194g - this.f5249i.f5193f;
                        if (iU == -1 || iU == 0) {
                            int iG3 = g(i11 - i10, 0);
                            int i12 = (int) ((iG3 * fT4) + 0.5f);
                            int iG4 = g(i12, 1);
                            if (i12 != iG4) {
                                iG3 = (int) ((iG4 / fT4) + 0.5f);
                            }
                            this.f5245e.d(iG3);
                            this.f5242b.f4827f.f5245e.d(iG4);
                        } else if (iU == 1) {
                            int iG5 = g(i11 - i10, 0);
                            int i13 = (int) ((iG5 / fT4) + 0.5f);
                            int iG6 = g(i13, 1);
                            if (i13 != iG6) {
                                iG5 = (int) ((iG6 * fT4) + 0.5f);
                            }
                            this.f5245e.d(iG5);
                            this.f5242b.f4827f.f5245e.d(iG6);
                        }
                    } else if (z5 && z7) {
                        if (!fVar.f5190c || !fVar2.f5190c) {
                            return;
                        }
                        float fT5 = this.f5242b.t();
                        int i14 = fVar.f5199l.get(0).f5194g + fVar.f5193f;
                        int i15 = fVar2.f5199l.get(0).f5194g - fVar2.f5193f;
                        if (iU == -1) {
                            iG = g(i15 - i14, 1);
                            i5 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i5, 0);
                            if (i5 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f5245e.d(iG2);
                            this.f5242b.f4827f.f5245e.d(iG);
                        } else if (iU == 0) {
                            int iG7 = g(i15 - i14, 1);
                            int i16 = (int) ((iG7 * fT5) + 0.5f);
                            int iG8 = g(i16, 0);
                            if (i16 != iG8) {
                                iG7 = (int) ((iG8 / fT5) + 0.5f);
                            }
                            this.f5245e.d(iG8);
                            this.f5242b.f4827f.f5245e.d(iG7);
                        } else if (iU == 1) {
                            iG = g(i15 - i14, 1);
                            i5 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i5, 0);
                            if (i5 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f5245e.d(iG2);
                            this.f5242b.f4827f.f5245e.d(iG);
                        }
                    }
                } else {
                    int iU2 = eVar2.u();
                    if (iU2 != -1) {
                        if (iU2 == 0) {
                            X.e eVar3 = this.f5242b;
                            fT2 = eVar3.f4827f.f5245e.f5194g / eVar3.t();
                            i6 = (int) (fT2 + 0.5f);
                        } else if (iU2 != 1) {
                            i6 = 0;
                        } else {
                            X.e eVar4 = this.f5242b;
                            f5 = eVar4.f4827f.f5245e.f5194g;
                            fT = eVar4.t();
                        }
                        this.f5245e.d(i6);
                    } else {
                        X.e eVar5 = this.f5242b;
                        f5 = eVar5.f4827f.f5245e.f5194g;
                        fT = eVar5.t();
                    }
                    fT2 = f5 * fT;
                    i6 = (int) (fT2 + 0.5f);
                    this.f5245e.d(i6);
                }
            }
        }
        f fVar7 = this.f5248h;
        if (fVar7.f5190c) {
            f fVar8 = this.f5249i;
            if (fVar8.f5190c) {
                if (fVar7.f5197j && fVar8.f5197j && this.f5245e.f5197j) {
                    return;
                }
                if (!this.f5245e.f5197j && this.f5244d == X.e.b.MATCH_CONSTRAINT) {
                    X.e eVar6 = this.f5242b;
                    if (eVar6.f4861w == 0 && !eVar6.g0()) {
                        f fVar9 = this.f5248h.f5199l.get(0);
                        f fVar10 = this.f5249i.f5199l.get(0);
                        int i17 = fVar9.f5194g;
                        f fVar11 = this.f5248h;
                        int i18 = i17 + fVar11.f5193f;
                        int i19 = fVar10.f5194g + this.f5249i.f5193f;
                        fVar11.d(i18);
                        this.f5249i.d(i19);
                        this.f5245e.d(i19 - i18);
                        return;
                    }
                }
                if (!this.f5245e.f5197j && this.f5244d == X.e.b.MATCH_CONSTRAINT && this.f5241a == 1 && this.f5248h.f5199l.size() > 0 && this.f5249i.f5199l.size() > 0) {
                    int iMin = Math.min((this.f5249i.f5199l.get(0).f5194g + this.f5249i.f5193f) - (this.f5248h.f5199l.get(0).f5194g + this.f5248h.f5193f), this.f5245e.f5209m);
                    X.e eVar7 = this.f5242b;
                    int i20 = eVar7.f4781A;
                    int iMax = Math.max(eVar7.f4867z, iMin);
                    if (i20 > 0) {
                        iMax = Math.min(i20, iMax);
                    }
                    this.f5245e.d(iMax);
                }
                if (this.f5245e.f5197j) {
                    f fVar12 = this.f5248h.f5199l.get(0);
                    f fVar13 = this.f5249i.f5199l.get(0);
                    int i21 = fVar12.f5194g + this.f5248h.f5193f;
                    int i22 = fVar13.f5194g + this.f5249i.f5193f;
                    float fW = this.f5242b.w();
                    if (fVar12 == fVar13) {
                        i21 = fVar12.f5194g;
                        i22 = fVar13.f5194g;
                        fW = 0.5f;
                    }
                    this.f5248h.d((int) (i21 + 0.5f + (((i22 - i21) - this.f5245e.f5194g) * fW)));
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
            this.f5245e.d(eVar.U());
        }
        if (this.f5245e.f5197j) {
            X.e.b bVar = this.f5244d;
            X.e.b bVar2 = X.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarI = this.f5242b.I()) != null && (eVarI.y() == X.e.b.FIXED || eVarI.y() == bVar2)) {
                b(this.f5248h, eVarI.f4825e.f5248h, this.f5242b.f4805O.e());
                b(this.f5249i, eVarI.f4825e.f5249i, -this.f5242b.f4807Q.e());
                return;
            }
        } else {
            X.e.b bVarY = this.f5242b.y();
            this.f5244d = bVarY;
            if (bVarY != X.e.b.MATCH_CONSTRAINT) {
                X.e.b bVar3 = X.e.b.MATCH_PARENT;
                if (bVarY == bVar3 && (eVarI2 = this.f5242b.I()) != null && (eVarI2.y() == X.e.b.FIXED || eVarI2.y() == bVar3)) {
                    int iU = (eVarI2.U() - this.f5242b.f4805O.e()) - this.f5242b.f4807Q.e();
                    b(this.f5248h, eVarI2.f4825e.f5248h, this.f5242b.f4805O.e());
                    b(this.f5249i, eVarI2.f4825e.f5249i, -this.f5242b.f4807Q.e());
                    this.f5245e.d(iU);
                    return;
                }
                if (this.f5244d == X.e.b.FIXED) {
                    this.f5245e.d(this.f5242b.U());
                }
            }
        }
        g gVar = this.f5245e;
        if (gVar.f5197j) {
            X.e eVar2 = this.f5242b;
            if (eVar2.f4817a) {
                X.d[] dVarArr = eVar2.f4813W;
                X.d dVar = dVarArr[0];
                X.d dVar2 = dVar.f4765f;
                if (dVar2 != null && dVarArr[1].f4765f != null) {
                    if (eVar2.g0()) {
                        this.f5248h.f5193f = this.f5242b.f4813W[0].e();
                        this.f5249i.f5193f = -this.f5242b.f4813W[1].e();
                        return;
                    }
                    f fVarH = h(this.f5242b.f4813W[0]);
                    if (fVarH != null) {
                        b(this.f5248h, fVarH, this.f5242b.f4813W[0].e());
                    }
                    f fVarH2 = h(this.f5242b.f4813W[1]);
                    if (fVarH2 != null) {
                        b(this.f5249i, fVarH2, -this.f5242b.f4813W[1].e());
                    }
                    this.f5248h.f5189b = true;
                    this.f5249i.f5189b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f5248h, fVarH3, this.f5242b.f4813W[0].e());
                        b(this.f5249i, this.f5248h, this.f5245e.f5194g);
                        return;
                    }
                    return;
                }
                X.d dVar3 = dVarArr[1];
                if (dVar3.f4765f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f5249i, fVarH4, -this.f5242b.f4813W[1].e());
                        b(this.f5248h, this.f5249i, -this.f5245e.f5194g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof X.h) || eVar2.I() == null || this.f5242b.m(X.d.b.CENTER).f4765f != null) {
                    return;
                }
                b(this.f5248h, this.f5242b.I().f4825e.f5248h, this.f5242b.V());
                b(this.f5249i, this.f5248h, this.f5245e.f5194g);
                return;
            }
        }
        if (this.f5244d == X.e.b.MATCH_CONSTRAINT) {
            X.e eVar3 = this.f5242b;
            int i5 = eVar3.f4861w;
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
            } else if (i5 == 3) {
                if (eVar3.f4863x == 3) {
                    this.f5248h.f5188a = this;
                    this.f5249i.f5188a = this;
                    n nVar = eVar3.f4827f;
                    nVar.f5248h.f5188a = this;
                    nVar.f5249i.f5188a = this;
                    gVar.f5188a = this;
                    if (eVar3.i0()) {
                        this.f5245e.f5199l.add(this.f5242b.f4827f.f5245e);
                        this.f5242b.f4827f.f5245e.f5198k.add(this.f5245e);
                        n nVar2 = this.f5242b.f4827f;
                        nVar2.f5245e.f5188a = this;
                        this.f5245e.f5199l.add(nVar2.f5248h);
                        this.f5245e.f5199l.add(this.f5242b.f4827f.f5249i);
                        this.f5242b.f4827f.f5248h.f5198k.add(this.f5245e);
                        this.f5242b.f4827f.f5249i.f5198k.add(this.f5245e);
                    } else if (this.f5242b.g0()) {
                        this.f5242b.f4827f.f5245e.f5199l.add(this.f5245e);
                        this.f5245e.f5198k.add(this.f5242b.f4827f.f5245e);
                    } else {
                        this.f5242b.f4827f.f5245e.f5199l.add(this.f5245e);
                    }
                } else {
                    g gVar4 = eVar3.f4827f.f5245e;
                    gVar.f5199l.add(gVar4);
                    gVar4.f5198k.add(this.f5245e);
                    this.f5242b.f4827f.f5248h.f5198k.add(this.f5245e);
                    this.f5242b.f4827f.f5249i.f5198k.add(this.f5245e);
                    g gVar5 = this.f5245e;
                    gVar5.f5189b = true;
                    gVar5.f5198k.add(this.f5248h);
                    this.f5245e.f5198k.add(this.f5249i);
                    this.f5248h.f5199l.add(this.f5245e);
                    this.f5249i.f5199l.add(this.f5245e);
                }
            }
        }
        X.e eVar4 = this.f5242b;
        X.d[] dVarArr2 = eVar4.f4813W;
        X.d dVar4 = dVarArr2[0];
        X.d dVar5 = dVar4.f4765f;
        if (dVar5 != null && dVarArr2[1].f4765f != null) {
            if (eVar4.g0()) {
                this.f5248h.f5193f = this.f5242b.f4813W[0].e();
                this.f5249i.f5193f = -this.f5242b.f4813W[1].e();
                return;
            }
            f fVarH5 = h(this.f5242b.f4813W[0]);
            f fVarH6 = h(this.f5242b.f4813W[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f5250j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f5248h, fVarH7, this.f5242b.f4813W[0].e());
                c(this.f5249i, this.f5248h, 1, this.f5245e);
                return;
            }
            return;
        }
        X.d dVar6 = dVarArr2[1];
        if (dVar6.f4765f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f5249i, fVarH8, -this.f5242b.f4813W[1].e());
                c(this.f5248h, this.f5249i, -1, this.f5245e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof X.h) || eVar4.I() == null) {
            return;
        }
        b(this.f5248h, this.f5242b.I().f4825e.f5248h, this.f5242b.V());
        c(this.f5249i, this.f5248h, 1, this.f5245e);
    }

    @Override // Y.p
    public void e() {
        f fVar = this.f5248h;
        if (fVar.f5197j) {
            this.f5242b.j1(fVar.f5194g);
        }
    }

    @Override // Y.p
    void f() {
        this.f5243c = null;
        this.f5248h.c();
        this.f5249i.c();
        this.f5245e.c();
        this.f5247g = false;
    }

    @Override // Y.p
    boolean m() {
        return this.f5244d != X.e.b.MATCH_CONSTRAINT || this.f5242b.f4861w == 0;
    }

    void r() {
        this.f5247g = false;
        this.f5248h.c();
        this.f5248h.f5197j = false;
        this.f5249i.c();
        this.f5249i.f5197j = false;
        this.f5245e.f5197j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f5242b.r();
    }
}
