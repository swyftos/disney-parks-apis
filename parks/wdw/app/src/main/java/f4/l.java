package f4;

/* JADX INFO: loaded from: classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f11227k = new int[2];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11228a;

        static {
            int[] iArr = new int[p.b.values().length];
            f11228a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11228a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11228a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(e4.e eVar) {
        super(eVar);
        this.f11262h.f11215e = f.a.LEFT;
        this.f11263i.f11215e = f.a.RIGHT;
        this.f11260f = 0;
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
    @Override // f4.p, f4.d
    public void a(d dVar) {
        int iG;
        int i6;
        int iG2;
        float f6;
        float fX;
        float fX2;
        int i7;
        int i8 = a.f11228a[this.f11264j.ordinal()];
        if (i8 == 1) {
            p(dVar);
        } else if (i8 == 2) {
            o(dVar);
        } else if (i8 == 3) {
            e4.e eVar = this.f11256b;
            n(dVar, eVar.Q, eVar.S, 0);
            return;
        }
        if (!this.f11259e.f11220j && this.f11258d == e4.e.b.MATCH_CONSTRAINT) {
            e4.e eVar2 = this.f11256b;
            int i9 = eVar2.f11013w;
            if (i9 == 2) {
                e4.e eVarM = eVar2.M();
                if (eVarM != null) {
                    g gVar = eVarM.f10977e.f11259e;
                    if (gVar.f11220j) {
                        this.f11259e.d((int) ((gVar.f11217g * this.f11256b.B) + 0.5f));
                    }
                }
            } else if (i9 == 3) {
                int i10 = eVar2.f11015x;
                if (i10 == 0 || i10 == 3) {
                    n nVar = eVar2.f10979f;
                    f fVar = nVar.f11262h;
                    f fVar2 = nVar.f11263i;
                    boolean z5 = eVar2.Q.f10964f != null;
                    boolean z6 = eVar2.R.f10964f != null;
                    boolean z7 = eVar2.S.f10964f != null;
                    boolean z8 = eVar2.T.f10964f != null;
                    int iY = eVar2.y();
                    if (z5 && z6 && z7 && z8) {
                        float fX3 = this.f11256b.x();
                        if (fVar.f11220j && fVar2.f11220j) {
                            f fVar3 = this.f11262h;
                            if (fVar3.f11213c && this.f11263i.f11213c) {
                                q(f11227k, this.f11262h.f11216f + fVar3.f11222l.get(0).f11217g, this.f11263i.f11222l.get(0).f11217g - this.f11263i.f11216f, fVar.f11216f + fVar.f11217g, fVar2.f11217g - fVar2.f11216f, fX3, iY);
                                this.f11259e.d(f11227k[0]);
                                this.f11256b.f10979f.f11259e.d(f11227k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f11262h;
                        if (fVar4.f11220j) {
                            f fVar5 = this.f11263i;
                            if (fVar5.f11220j) {
                                if (!fVar.f11213c || !fVar2.f11213c) {
                                    return;
                                }
                                q(f11227k, fVar4.f11217g + fVar4.f11216f, fVar5.f11217g - fVar5.f11216f, fVar.f11216f + fVar.f11222l.get(0).f11217g, fVar2.f11222l.get(0).f11217g - fVar2.f11216f, fX3, iY);
                                this.f11259e.d(f11227k[0]);
                                this.f11256b.f10979f.f11259e.d(f11227k[1]);
                            }
                        }
                        f fVar6 = this.f11262h;
                        if (!fVar6.f11213c || !this.f11263i.f11213c || !fVar.f11213c || !fVar2.f11213c) {
                            return;
                        }
                        q(f11227k, this.f11262h.f11216f + fVar6.f11222l.get(0).f11217g, this.f11263i.f11222l.get(0).f11217g - this.f11263i.f11216f, fVar.f11216f + fVar.f11222l.get(0).f11217g, fVar2.f11222l.get(0).f11217g - fVar2.f11216f, fX3, iY);
                        this.f11259e.d(f11227k[0]);
                        this.f11256b.f10979f.f11259e.d(f11227k[1]);
                    } else if (z5 && z7) {
                        if (!this.f11262h.f11213c || !this.f11263i.f11213c) {
                            return;
                        }
                        float fX4 = this.f11256b.x();
                        int i11 = this.f11262h.f11222l.get(0).f11217g + this.f11262h.f11216f;
                        int i12 = this.f11263i.f11222l.get(0).f11217g - this.f11263i.f11216f;
                        if (iY == -1 || iY == 0) {
                            int iG3 = g(i12 - i11, 0);
                            int i13 = (int) ((iG3 * fX4) + 0.5f);
                            int iG4 = g(i13, 1);
                            if (i13 != iG4) {
                                iG3 = (int) ((iG4 / fX4) + 0.5f);
                            }
                            this.f11259e.d(iG3);
                            this.f11256b.f10979f.f11259e.d(iG4);
                        } else if (iY == 1) {
                            int iG5 = g(i12 - i11, 0);
                            int i14 = (int) ((iG5 / fX4) + 0.5f);
                            int iG6 = g(i14, 1);
                            if (i14 != iG6) {
                                iG5 = (int) ((iG6 * fX4) + 0.5f);
                            }
                            this.f11259e.d(iG5);
                            this.f11256b.f10979f.f11259e.d(iG6);
                        }
                    } else if (z6 && z8) {
                        if (!fVar.f11213c || !fVar2.f11213c) {
                            return;
                        }
                        float fX5 = this.f11256b.x();
                        int i15 = fVar.f11222l.get(0).f11217g + fVar.f11216f;
                        int i16 = fVar2.f11222l.get(0).f11217g - fVar2.f11216f;
                        if (iY == -1) {
                            iG = g(i16 - i15, 1);
                            i6 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i6, 0);
                            if (i6 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f11259e.d(iG2);
                            this.f11256b.f10979f.f11259e.d(iG);
                        } else if (iY == 0) {
                            int iG7 = g(i16 - i15, 1);
                            int i17 = (int) ((iG7 * fX5) + 0.5f);
                            int iG8 = g(i17, 0);
                            if (i17 != iG8) {
                                iG7 = (int) ((iG8 / fX5) + 0.5f);
                            }
                            this.f11259e.d(iG8);
                            this.f11256b.f10979f.f11259e.d(iG7);
                        } else if (iY == 1) {
                            iG = g(i16 - i15, 1);
                            i6 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i6, 0);
                            if (i6 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f11259e.d(iG2);
                            this.f11256b.f10979f.f11259e.d(iG);
                        }
                    }
                } else {
                    int iY2 = eVar2.y();
                    if (iY2 != -1) {
                        if (iY2 == 0) {
                            e4.e eVar3 = this.f11256b;
                            fX2 = eVar3.f10979f.f11259e.f11217g / eVar3.x();
                            i7 = (int) (fX2 + 0.5f);
                        } else if (iY2 != 1) {
                            i7 = 0;
                        } else {
                            e4.e eVar4 = this.f11256b;
                            f6 = eVar4.f10979f.f11259e.f11217g;
                            fX = eVar4.x();
                        }
                        this.f11259e.d(i7);
                    } else {
                        e4.e eVar5 = this.f11256b;
                        f6 = eVar5.f10979f.f11259e.f11217g;
                        fX = eVar5.x();
                    }
                    fX2 = f6 * fX;
                    i7 = (int) (fX2 + 0.5f);
                    this.f11259e.d(i7);
                }
            }
        }
        f fVar7 = this.f11262h;
        if (fVar7.f11213c) {
            f fVar8 = this.f11263i;
            if (fVar8.f11213c) {
                if (fVar7.f11220j && fVar8.f11220j && this.f11259e.f11220j) {
                    return;
                }
                if (!this.f11259e.f11220j && this.f11258d == e4.e.b.MATCH_CONSTRAINT) {
                    e4.e eVar6 = this.f11256b;
                    if (eVar6.f11013w == 0 && !eVar6.k0()) {
                        f fVar9 = this.f11262h.f11222l.get(0);
                        f fVar10 = this.f11263i.f11222l.get(0);
                        int i18 = fVar9.f11217g;
                        f fVar11 = this.f11262h;
                        int i19 = i18 + fVar11.f11216f;
                        int i20 = fVar10.f11217g + this.f11263i.f11216f;
                        fVar11.d(i19);
                        this.f11263i.d(i20);
                        this.f11259e.d(i20 - i19);
                        return;
                    }
                }
                if (!this.f11259e.f11220j && this.f11258d == e4.e.b.MATCH_CONSTRAINT && this.f11255a == 1 && this.f11262h.f11222l.size() > 0 && this.f11263i.f11222l.size() > 0) {
                    int iMin = Math.min((this.f11263i.f11222l.get(0).f11217g + this.f11263i.f11216f) - (this.f11262h.f11222l.get(0).f11217g + this.f11262h.f11216f), this.f11259e.f11223m);
                    e4.e eVar7 = this.f11256b;
                    int i21 = eVar7.A;
                    int iMax = Math.max(eVar7.f11019z, iMin);
                    if (i21 > 0) {
                        iMax = Math.min(i21, iMax);
                    }
                    this.f11259e.d(iMax);
                }
                if (this.f11259e.f11220j) {
                    f fVar12 = this.f11262h.f11222l.get(0);
                    f fVar13 = this.f11263i.f11222l.get(0);
                    int i22 = fVar12.f11217g + this.f11262h.f11216f;
                    int i23 = fVar13.f11217g + this.f11263i.f11216f;
                    float fA = this.f11256b.A();
                    if (fVar12 == fVar13) {
                        i22 = fVar12.f11217g;
                        i23 = fVar13.f11217g;
                        fA = 0.5f;
                    }
                    this.f11262h.d((int) (i22 + 0.5f + (((i23 - i22) - this.f11259e.f11217g) * fA)));
                    this.f11263i.d(this.f11262h.f11217g + this.f11259e.f11217g);
                }
            }
        }
    }

    @Override // f4.p
    void d() {
        e4.e eVarM;
        e4.e eVarM2;
        e4.e eVar = this.f11256b;
        if (eVar.f10969a) {
            this.f11259e.d(eVar.Y());
        }
        if (this.f11259e.f11220j) {
            e4.e.b bVar = this.f11258d;
            e4.e.b bVar2 = e4.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarM = this.f11256b.M()) != null && (eVarM.C() == e4.e.b.FIXED || eVarM.C() == bVar2)) {
                b(this.f11262h, eVarM.f10977e.f11262h, this.f11256b.Q.f());
                b(this.f11263i, eVarM.f10977e.f11263i, -this.f11256b.S.f());
                return;
            }
        } else {
            e4.e.b bVarC = this.f11256b.C();
            this.f11258d = bVarC;
            if (bVarC != e4.e.b.MATCH_CONSTRAINT) {
                e4.e.b bVar3 = e4.e.b.MATCH_PARENT;
                if (bVarC == bVar3 && (eVarM2 = this.f11256b.M()) != null && (eVarM2.C() == e4.e.b.FIXED || eVarM2.C() == bVar3)) {
                    int iY = (eVarM2.Y() - this.f11256b.Q.f()) - this.f11256b.S.f();
                    b(this.f11262h, eVarM2.f10977e.f11262h, this.f11256b.Q.f());
                    b(this.f11263i, eVarM2.f10977e.f11263i, -this.f11256b.S.f());
                    this.f11259e.d(iY);
                    return;
                }
                if (this.f11258d == e4.e.b.FIXED) {
                    this.f11259e.d(this.f11256b.Y());
                }
            }
        }
        g gVar = this.f11259e;
        if (gVar.f11220j) {
            e4.e eVar2 = this.f11256b;
            if (eVar2.f10969a) {
                e4.d[] dVarArr = eVar2.Y;
                e4.d dVar = dVarArr[0];
                e4.d dVar2 = dVar.f10964f;
                if (dVar2 != null && dVarArr[1].f10964f != null) {
                    if (eVar2.k0()) {
                        this.f11262h.f11216f = this.f11256b.Y[0].f();
                        this.f11263i.f11216f = -this.f11256b.Y[1].f();
                        return;
                    }
                    f fVarH = h(this.f11256b.Y[0]);
                    if (fVarH != null) {
                        b(this.f11262h, fVarH, this.f11256b.Y[0].f());
                    }
                    f fVarH2 = h(this.f11256b.Y[1]);
                    if (fVarH2 != null) {
                        b(this.f11263i, fVarH2, -this.f11256b.Y[1].f());
                    }
                    this.f11262h.f11212b = true;
                    this.f11263i.f11212b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f11262h, fVarH3, this.f11256b.Y[0].f());
                        b(this.f11263i, this.f11262h, this.f11259e.f11217g);
                        return;
                    }
                    return;
                }
                e4.d dVar3 = dVarArr[1];
                if (dVar3.f10964f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f11263i, fVarH4, -this.f11256b.Y[1].f());
                        b(this.f11262h, this.f11263i, -this.f11259e.f11217g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof e4.i) || eVar2.M() == null || this.f11256b.q(e4.d.b.CENTER).f10964f != null) {
                    return;
                }
                b(this.f11262h, this.f11256b.M().f10977e.f11262h, this.f11256b.Z());
                b(this.f11263i, this.f11262h, this.f11259e.f11217g);
                return;
            }
        }
        if (this.f11258d == e4.e.b.MATCH_CONSTRAINT) {
            e4.e eVar3 = this.f11256b;
            int i6 = eVar3.f11013w;
            if (i6 == 2) {
                e4.e eVarM3 = eVar3.M();
                if (eVarM3 != null) {
                    g gVar2 = eVarM3.f10979f.f11259e;
                    this.f11259e.f11222l.add(gVar2);
                    gVar2.f11221k.add(this.f11259e);
                    g gVar3 = this.f11259e;
                    gVar3.f11212b = true;
                    gVar3.f11221k.add(this.f11262h);
                    this.f11259e.f11221k.add(this.f11263i);
                }
            } else if (i6 == 3) {
                if (eVar3.f11015x == 3) {
                    this.f11262h.f11211a = this;
                    this.f11263i.f11211a = this;
                    n nVar = eVar3.f10979f;
                    nVar.f11262h.f11211a = this;
                    nVar.f11263i.f11211a = this;
                    gVar.f11211a = this;
                    if (eVar3.m0()) {
                        this.f11259e.f11222l.add(this.f11256b.f10979f.f11259e);
                        this.f11256b.f10979f.f11259e.f11221k.add(this.f11259e);
                        n nVar2 = this.f11256b.f10979f;
                        nVar2.f11259e.f11211a = this;
                        this.f11259e.f11222l.add(nVar2.f11262h);
                        this.f11259e.f11222l.add(this.f11256b.f10979f.f11263i);
                        this.f11256b.f10979f.f11262h.f11221k.add(this.f11259e);
                        this.f11256b.f10979f.f11263i.f11221k.add(this.f11259e);
                    } else if (this.f11256b.k0()) {
                        this.f11256b.f10979f.f11259e.f11222l.add(this.f11259e);
                        this.f11259e.f11221k.add(this.f11256b.f10979f.f11259e);
                    } else {
                        this.f11256b.f10979f.f11259e.f11222l.add(this.f11259e);
                    }
                } else {
                    g gVar4 = eVar3.f10979f.f11259e;
                    gVar.f11222l.add(gVar4);
                    gVar4.f11221k.add(this.f11259e);
                    this.f11256b.f10979f.f11262h.f11221k.add(this.f11259e);
                    this.f11256b.f10979f.f11263i.f11221k.add(this.f11259e);
                    g gVar5 = this.f11259e;
                    gVar5.f11212b = true;
                    gVar5.f11221k.add(this.f11262h);
                    this.f11259e.f11221k.add(this.f11263i);
                    this.f11262h.f11222l.add(this.f11259e);
                    this.f11263i.f11222l.add(this.f11259e);
                }
            }
        }
        e4.e eVar4 = this.f11256b;
        e4.d[] dVarArr2 = eVar4.Y;
        e4.d dVar4 = dVarArr2[0];
        e4.d dVar5 = dVar4.f10964f;
        if (dVar5 != null && dVarArr2[1].f10964f != null) {
            if (eVar4.k0()) {
                this.f11262h.f11216f = this.f11256b.Y[0].f();
                this.f11263i.f11216f = -this.f11256b.Y[1].f();
                return;
            }
            f fVarH5 = h(this.f11256b.Y[0]);
            f fVarH6 = h(this.f11256b.Y[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f11264j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f11262h, fVarH7, this.f11256b.Y[0].f());
                c(this.f11263i, this.f11262h, 1, this.f11259e);
                return;
            }
            return;
        }
        e4.d dVar6 = dVarArr2[1];
        if (dVar6.f10964f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f11263i, fVarH8, -this.f11256b.Y[1].f());
                c(this.f11262h, this.f11263i, -1, this.f11259e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof e4.i) || eVar4.M() == null) {
            return;
        }
        b(this.f11262h, this.f11256b.M().f10977e.f11262h, this.f11256b.Z());
        c(this.f11263i, this.f11262h, 1, this.f11259e);
    }

    @Override // f4.p
    public void e() {
        f fVar = this.f11262h;
        if (fVar.f11220j) {
            this.f11256b.q1(fVar.f11217g);
        }
    }

    @Override // f4.p
    void f() {
        this.f11257c = null;
        this.f11262h.c();
        this.f11263i.c();
        this.f11259e.c();
        this.f11261g = false;
    }

    @Override // f4.p
    boolean m() {
        return this.f11258d != e4.e.b.MATCH_CONSTRAINT || this.f11256b.f11013w == 0;
    }

    void r() {
        this.f11261g = false;
        this.f11262h.c();
        this.f11262h.f11220j = false;
        this.f11263i.c();
        this.f11263i.f11220j = false;
        this.f11259e.f11220j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f11256b.v();
    }
}
