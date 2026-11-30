package b4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f9992k = new int[2];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9993a;

        static {
            int[] iArr = new int[p.b.values().length];
            f9993a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9993a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9993a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(a4.e eVar) {
        super(eVar);
        this.f10027h.f9980e = f.a.LEFT;
        this.f10028i.f9980e = f.a.RIGHT;
        this.f10025f = 0;
    }

    private void q(int[] iArr, int i6, int i7, int i8, int i9, float f6, int i10) {
        int i11 = i7 - i6;
        int i12 = i9 - i8;
        if (i10 != -1) {
            if (i10 == 0) {
                iArr[0] = (int) ((i12 * f6) + 0.5f);
                iArr[1] = i12;
                return;
            } else {
                if (i10 != 1) {
                    return;
                }
                iArr[0] = i11;
                iArr[1] = (int) ((i11 * f6) + 0.5f);
                return;
            }
        }
        int i13 = (int) ((i12 * f6) + 0.5f);
        int i14 = (int) ((i11 / f6) + 0.5f);
        if (i13 <= i11) {
            iArr[0] = i13;
            iArr[1] = i12;
        } else if (i14 <= i12) {
            iArr[0] = i11;
            iArr[1] = i14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // b4.p, b4.d
    public void a(d dVar) {
        int iG;
        int i6;
        int iG2;
        float f6;
        float fX;
        float fX2;
        int i7;
        int i8 = a.f9993a[this.f10029j.ordinal()];
        if (i8 == 1) {
            p(dVar);
        } else if (i8 == 2) {
            o(dVar);
        } else if (i8 == 3) {
            a4.e eVar = this.f10021b;
            n(dVar, eVar.Q, eVar.S, 0);
            return;
        }
        if (!this.f10024e.f9985j && this.f10023d == a4.e.b.MATCH_CONSTRAINT) {
            a4.e eVar2 = this.f10021b;
            int i9 = eVar2.f464w;
            if (i9 == 2) {
                a4.e eVarM = eVar2.M();
                if (eVarM != null) {
                    g gVar = eVarM.f428e.f10024e;
                    if (gVar.f9985j) {
                        this.f10024e.d((int) ((gVar.f9982g * this.f10021b.B) + 0.5f));
                    }
                }
            } else if (i9 == 3) {
                int i10 = eVar2.f466x;
                if (i10 == 0 || i10 == 3) {
                    n nVar = eVar2.f430f;
                    f fVar = nVar.f10027h;
                    f fVar2 = nVar.f10028i;
                    boolean z6 = eVar2.Q.f415f != null;
                    boolean z7 = eVar2.R.f415f != null;
                    boolean z8 = eVar2.S.f415f != null;
                    boolean z9 = eVar2.T.f415f != null;
                    int iY = eVar2.y();
                    if (z6 && z7 && z8 && z9) {
                        float fX3 = this.f10021b.x();
                        if (fVar.f9985j && fVar2.f9985j) {
                            f fVar3 = this.f10027h;
                            if (fVar3.f9978c && this.f10028i.f9978c) {
                                q(f9992k, this.f10027h.f9981f + fVar3.f9987l.get(0).f9982g, this.f10028i.f9987l.get(0).f9982g - this.f10028i.f9981f, fVar.f9981f + fVar.f9982g, fVar2.f9982g - fVar2.f9981f, fX3, iY);
                                this.f10024e.d(f9992k[0]);
                                this.f10021b.f430f.f10024e.d(f9992k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f10027h;
                        if (fVar4.f9985j) {
                            f fVar5 = this.f10028i;
                            if (fVar5.f9985j) {
                                if (!fVar.f9978c || !fVar2.f9978c) {
                                    return;
                                }
                                q(f9992k, fVar4.f9982g + fVar4.f9981f, fVar5.f9982g - fVar5.f9981f, fVar.f9981f + fVar.f9987l.get(0).f9982g, fVar2.f9987l.get(0).f9982g - fVar2.f9981f, fX3, iY);
                                this.f10024e.d(f9992k[0]);
                                this.f10021b.f430f.f10024e.d(f9992k[1]);
                            }
                        }
                        f fVar6 = this.f10027h;
                        if (!fVar6.f9978c || !this.f10028i.f9978c || !fVar.f9978c || !fVar2.f9978c) {
                            return;
                        }
                        q(f9992k, this.f10027h.f9981f + fVar6.f9987l.get(0).f9982g, this.f10028i.f9987l.get(0).f9982g - this.f10028i.f9981f, fVar.f9981f + fVar.f9987l.get(0).f9982g, fVar2.f9987l.get(0).f9982g - fVar2.f9981f, fX3, iY);
                        this.f10024e.d(f9992k[0]);
                        this.f10021b.f430f.f10024e.d(f9992k[1]);
                    } else if (z6 && z8) {
                        if (!this.f10027h.f9978c || !this.f10028i.f9978c) {
                            return;
                        }
                        float fX4 = this.f10021b.x();
                        int i11 = this.f10027h.f9987l.get(0).f9982g + this.f10027h.f9981f;
                        int i12 = this.f10028i.f9987l.get(0).f9982g - this.f10028i.f9981f;
                        if (iY == -1 || iY == 0) {
                            int iG3 = g(i12 - i11, 0);
                            int i13 = (int) ((iG3 * fX4) + 0.5f);
                            int iG4 = g(i13, 1);
                            if (i13 != iG4) {
                                iG3 = (int) ((iG4 / fX4) + 0.5f);
                            }
                            this.f10024e.d(iG3);
                            this.f10021b.f430f.f10024e.d(iG4);
                        } else if (iY == 1) {
                            int iG5 = g(i12 - i11, 0);
                            int i14 = (int) ((iG5 / fX4) + 0.5f);
                            int iG6 = g(i14, 1);
                            if (i14 != iG6) {
                                iG5 = (int) ((iG6 * fX4) + 0.5f);
                            }
                            this.f10024e.d(iG5);
                            this.f10021b.f430f.f10024e.d(iG6);
                        }
                    } else if (z7 && z9) {
                        if (!fVar.f9978c || !fVar2.f9978c) {
                            return;
                        }
                        float fX5 = this.f10021b.x();
                        int i15 = fVar.f9987l.get(0).f9982g + fVar.f9981f;
                        int i16 = fVar2.f9987l.get(0).f9982g - fVar2.f9981f;
                        if (iY == -1) {
                            iG = g(i16 - i15, 1);
                            i6 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i6, 0);
                            if (i6 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f10024e.d(iG2);
                            this.f10021b.f430f.f10024e.d(iG);
                        } else if (iY == 0) {
                            int iG7 = g(i16 - i15, 1);
                            int i17 = (int) ((iG7 * fX5) + 0.5f);
                            int iG8 = g(i17, 0);
                            if (i17 != iG8) {
                                iG7 = (int) ((iG8 / fX5) + 0.5f);
                            }
                            this.f10024e.d(iG8);
                            this.f10021b.f430f.f10024e.d(iG7);
                        } else if (iY == 1) {
                            iG = g(i16 - i15, 1);
                            i6 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i6, 0);
                            if (i6 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f10024e.d(iG2);
                            this.f10021b.f430f.f10024e.d(iG);
                        }
                    }
                } else {
                    int iY2 = eVar2.y();
                    if (iY2 != -1) {
                        if (iY2 == 0) {
                            a4.e eVar3 = this.f10021b;
                            fX2 = eVar3.f430f.f10024e.f9982g / eVar3.x();
                            i7 = (int) (fX2 + 0.5f);
                        } else if (iY2 != 1) {
                            i7 = 0;
                        } else {
                            a4.e eVar4 = this.f10021b;
                            f6 = eVar4.f430f.f10024e.f9982g;
                            fX = eVar4.x();
                        }
                        this.f10024e.d(i7);
                    } else {
                        a4.e eVar5 = this.f10021b;
                        f6 = eVar5.f430f.f10024e.f9982g;
                        fX = eVar5.x();
                    }
                    fX2 = f6 * fX;
                    i7 = (int) (fX2 + 0.5f);
                    this.f10024e.d(i7);
                }
            }
        }
        f fVar7 = this.f10027h;
        if (fVar7.f9978c) {
            f fVar8 = this.f10028i;
            if (fVar8.f9978c) {
                if (fVar7.f9985j && fVar8.f9985j && this.f10024e.f9985j) {
                    return;
                }
                if (!this.f10024e.f9985j && this.f10023d == a4.e.b.MATCH_CONSTRAINT) {
                    a4.e eVar6 = this.f10021b;
                    if (eVar6.f464w == 0 && !eVar6.k0()) {
                        f fVar9 = this.f10027h.f9987l.get(0);
                        f fVar10 = this.f10028i.f9987l.get(0);
                        int i18 = fVar9.f9982g;
                        f fVar11 = this.f10027h;
                        int i19 = i18 + fVar11.f9981f;
                        int i20 = fVar10.f9982g + this.f10028i.f9981f;
                        fVar11.d(i19);
                        this.f10028i.d(i20);
                        this.f10024e.d(i20 - i19);
                        return;
                    }
                }
                if (!this.f10024e.f9985j && this.f10023d == a4.e.b.MATCH_CONSTRAINT && this.f10020a == 1 && this.f10027h.f9987l.size() > 0 && this.f10028i.f9987l.size() > 0) {
                    int iMin = Math.min((this.f10028i.f9987l.get(0).f9982g + this.f10028i.f9981f) - (this.f10027h.f9987l.get(0).f9982g + this.f10027h.f9981f), this.f10024e.f9988m);
                    a4.e eVar7 = this.f10021b;
                    int i21 = eVar7.A;
                    int iMax = Math.max(eVar7.f470z, iMin);
                    if (i21 > 0) {
                        iMax = Math.min(i21, iMax);
                    }
                    this.f10024e.d(iMax);
                }
                if (this.f10024e.f9985j) {
                    f fVar12 = this.f10027h.f9987l.get(0);
                    f fVar13 = this.f10028i.f9987l.get(0);
                    int i22 = fVar12.f9982g + this.f10027h.f9981f;
                    int i23 = fVar13.f9982g + this.f10028i.f9981f;
                    float fA = this.f10021b.A();
                    if (fVar12 == fVar13) {
                        i22 = fVar12.f9982g;
                        i23 = fVar13.f9982g;
                        fA = 0.5f;
                    }
                    this.f10027h.d((int) (i22 + 0.5f + (((i23 - i22) - this.f10024e.f9982g) * fA)));
                    this.f10028i.d(this.f10027h.f9982g + this.f10024e.f9982g);
                }
            }
        }
    }

    @Override // b4.p
    void d() {
        a4.e eVarM;
        a4.e eVarM2;
        a4.e eVar = this.f10021b;
        if (eVar.f420a) {
            this.f10024e.d(eVar.Y());
        }
        if (this.f10024e.f9985j) {
            a4.e.b bVar = this.f10023d;
            a4.e.b bVar2 = a4.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarM = this.f10021b.M()) != null && (eVarM.C() == a4.e.b.FIXED || eVarM.C() == bVar2)) {
                b(this.f10027h, eVarM.f428e.f10027h, this.f10021b.Q.f());
                b(this.f10028i, eVarM.f428e.f10028i, -this.f10021b.S.f());
                return;
            }
        } else {
            a4.e.b bVarC = this.f10021b.C();
            this.f10023d = bVarC;
            if (bVarC != a4.e.b.MATCH_CONSTRAINT) {
                a4.e.b bVar3 = a4.e.b.MATCH_PARENT;
                if (bVarC == bVar3 && (eVarM2 = this.f10021b.M()) != null && (eVarM2.C() == a4.e.b.FIXED || eVarM2.C() == bVar3)) {
                    int iY = (eVarM2.Y() - this.f10021b.Q.f()) - this.f10021b.S.f();
                    b(this.f10027h, eVarM2.f428e.f10027h, this.f10021b.Q.f());
                    b(this.f10028i, eVarM2.f428e.f10028i, -this.f10021b.S.f());
                    this.f10024e.d(iY);
                    return;
                }
                if (this.f10023d == a4.e.b.FIXED) {
                    this.f10024e.d(this.f10021b.Y());
                }
            }
        }
        g gVar = this.f10024e;
        if (gVar.f9985j) {
            a4.e eVar2 = this.f10021b;
            if (eVar2.f420a) {
                a4.d[] dVarArr = eVar2.Y;
                a4.d dVar = dVarArr[0];
                a4.d dVar2 = dVar.f415f;
                if (dVar2 != null && dVarArr[1].f415f != null) {
                    if (eVar2.k0()) {
                        this.f10027h.f9981f = this.f10021b.Y[0].f();
                        this.f10028i.f9981f = -this.f10021b.Y[1].f();
                        return;
                    }
                    f fVarH = h(this.f10021b.Y[0]);
                    if (fVarH != null) {
                        b(this.f10027h, fVarH, this.f10021b.Y[0].f());
                    }
                    f fVarH2 = h(this.f10021b.Y[1]);
                    if (fVarH2 != null) {
                        b(this.f10028i, fVarH2, -this.f10021b.Y[1].f());
                    }
                    this.f10027h.f9977b = true;
                    this.f10028i.f9977b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f10027h, fVarH3, this.f10021b.Y[0].f());
                        b(this.f10028i, this.f10027h, this.f10024e.f9982g);
                        return;
                    }
                    return;
                }
                a4.d dVar3 = dVarArr[1];
                if (dVar3.f415f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f10028i, fVarH4, -this.f10021b.Y[1].f());
                        b(this.f10027h, this.f10028i, -this.f10024e.f9982g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof a4.i) || eVar2.M() == null || this.f10021b.q(a4.d.b.CENTER).f415f != null) {
                    return;
                }
                b(this.f10027h, this.f10021b.M().f428e.f10027h, this.f10021b.Z());
                b(this.f10028i, this.f10027h, this.f10024e.f9982g);
                return;
            }
        }
        if (this.f10023d == a4.e.b.MATCH_CONSTRAINT) {
            a4.e eVar3 = this.f10021b;
            int i6 = eVar3.f464w;
            if (i6 == 2) {
                a4.e eVarM3 = eVar3.M();
                if (eVarM3 != null) {
                    g gVar2 = eVarM3.f430f.f10024e;
                    this.f10024e.f9987l.add(gVar2);
                    gVar2.f9986k.add(this.f10024e);
                    g gVar3 = this.f10024e;
                    gVar3.f9977b = true;
                    gVar3.f9986k.add(this.f10027h);
                    this.f10024e.f9986k.add(this.f10028i);
                }
            } else if (i6 == 3) {
                if (eVar3.f466x == 3) {
                    this.f10027h.f9976a = this;
                    this.f10028i.f9976a = this;
                    n nVar = eVar3.f430f;
                    nVar.f10027h.f9976a = this;
                    nVar.f10028i.f9976a = this;
                    gVar.f9976a = this;
                    if (eVar3.m0()) {
                        this.f10024e.f9987l.add(this.f10021b.f430f.f10024e);
                        this.f10021b.f430f.f10024e.f9986k.add(this.f10024e);
                        n nVar2 = this.f10021b.f430f;
                        nVar2.f10024e.f9976a = this;
                        this.f10024e.f9987l.add(nVar2.f10027h);
                        this.f10024e.f9987l.add(this.f10021b.f430f.f10028i);
                        this.f10021b.f430f.f10027h.f9986k.add(this.f10024e);
                        this.f10021b.f430f.f10028i.f9986k.add(this.f10024e);
                    } else if (this.f10021b.k0()) {
                        this.f10021b.f430f.f10024e.f9987l.add(this.f10024e);
                        this.f10024e.f9986k.add(this.f10021b.f430f.f10024e);
                    } else {
                        this.f10021b.f430f.f10024e.f9987l.add(this.f10024e);
                    }
                } else {
                    g gVar4 = eVar3.f430f.f10024e;
                    gVar.f9987l.add(gVar4);
                    gVar4.f9986k.add(this.f10024e);
                    this.f10021b.f430f.f10027h.f9986k.add(this.f10024e);
                    this.f10021b.f430f.f10028i.f9986k.add(this.f10024e);
                    g gVar5 = this.f10024e;
                    gVar5.f9977b = true;
                    gVar5.f9986k.add(this.f10027h);
                    this.f10024e.f9986k.add(this.f10028i);
                    this.f10027h.f9987l.add(this.f10024e);
                    this.f10028i.f9987l.add(this.f10024e);
                }
            }
        }
        a4.e eVar4 = this.f10021b;
        a4.d[] dVarArr2 = eVar4.Y;
        a4.d dVar4 = dVarArr2[0];
        a4.d dVar5 = dVar4.f415f;
        if (dVar5 != null && dVarArr2[1].f415f != null) {
            if (eVar4.k0()) {
                this.f10027h.f9981f = this.f10021b.Y[0].f();
                this.f10028i.f9981f = -this.f10021b.Y[1].f();
                return;
            }
            f fVarH5 = h(this.f10021b.Y[0]);
            f fVarH6 = h(this.f10021b.Y[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f10029j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f10027h, fVarH7, this.f10021b.Y[0].f());
                c(this.f10028i, this.f10027h, 1, this.f10024e);
                return;
            }
            return;
        }
        a4.d dVar6 = dVarArr2[1];
        if (dVar6.f415f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f10028i, fVarH8, -this.f10021b.Y[1].f());
                c(this.f10027h, this.f10028i, -1, this.f10024e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof a4.i) || eVar4.M() == null) {
            return;
        }
        b(this.f10027h, this.f10021b.M().f428e.f10027h, this.f10021b.Z());
        c(this.f10028i, this.f10027h, 1, this.f10024e);
    }

    @Override // b4.p
    public void e() {
        f fVar = this.f10027h;
        if (fVar.f9985j) {
            this.f10021b.q1(fVar.f9982g);
        }
    }

    @Override // b4.p
    void f() {
        this.f10022c = null;
        this.f10027h.c();
        this.f10028i.c();
        this.f10024e.c();
        this.f10026g = false;
    }

    @Override // b4.p
    boolean m() {
        return this.f10023d != a4.e.b.MATCH_CONSTRAINT || this.f10021b.f464w == 0;
    }

    void r() {
        this.f10026g = false;
        this.f10027h.c();
        this.f10027h.f9985j = false;
        this.f10028i.c();
        this.f10028i.f9985j = false;
        this.f10024e.f9985j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f10021b.v();
    }
}
