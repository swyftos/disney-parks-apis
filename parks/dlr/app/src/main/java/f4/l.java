package f4;

/* JADX INFO: loaded from: classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f11465k = new int[2];

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11466a;

        static {
            int[] iArr = new int[p.b.values().length];
            f11466a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11466a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11466a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(e4.e eVar) {
        super(eVar);
        this.f11500h.f11453e = f.a.LEFT;
        this.f11501i.f11453e = f.a.RIGHT;
        this.f11498f = 0;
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
        int i8 = a.f11466a[this.f11502j.ordinal()];
        if (i8 == 1) {
            p(dVar);
        } else if (i8 == 2) {
            o(dVar);
        } else if (i8 == 3) {
            e4.e eVar = this.f11494b;
            n(dVar, eVar.Q, eVar.S, 0);
            return;
        }
        if (!this.f11497e.f11458j && this.f11496d == e4.e.b.MATCH_CONSTRAINT) {
            e4.e eVar2 = this.f11494b;
            int i9 = eVar2.f11246w;
            if (i9 == 2) {
                e4.e eVarM = eVar2.M();
                if (eVarM != null) {
                    g gVar = eVarM.f11210e.f11497e;
                    if (gVar.f11458j) {
                        this.f11497e.d((int) ((gVar.f11455g * this.f11494b.B) + 0.5f));
                    }
                }
            } else if (i9 == 3) {
                int i10 = eVar2.f11248x;
                if (i10 == 0 || i10 == 3) {
                    n nVar = eVar2.f11212f;
                    f fVar = nVar.f11500h;
                    f fVar2 = nVar.f11501i;
                    boolean z5 = eVar2.Q.f11197f != null;
                    boolean z6 = eVar2.R.f11197f != null;
                    boolean z7 = eVar2.S.f11197f != null;
                    boolean z8 = eVar2.T.f11197f != null;
                    int iY = eVar2.y();
                    if (z5 && z6 && z7 && z8) {
                        float fX3 = this.f11494b.x();
                        if (fVar.f11458j && fVar2.f11458j) {
                            f fVar3 = this.f11500h;
                            if (fVar3.f11451c && this.f11501i.f11451c) {
                                q(f11465k, this.f11500h.f11454f + fVar3.f11460l.get(0).f11455g, this.f11501i.f11460l.get(0).f11455g - this.f11501i.f11454f, fVar.f11454f + fVar.f11455g, fVar2.f11455g - fVar2.f11454f, fX3, iY);
                                this.f11497e.d(f11465k[0]);
                                this.f11494b.f11212f.f11497e.d(f11465k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f11500h;
                        if (fVar4.f11458j) {
                            f fVar5 = this.f11501i;
                            if (fVar5.f11458j) {
                                if (!fVar.f11451c || !fVar2.f11451c) {
                                    return;
                                }
                                q(f11465k, fVar4.f11455g + fVar4.f11454f, fVar5.f11455g - fVar5.f11454f, fVar.f11454f + fVar.f11460l.get(0).f11455g, fVar2.f11460l.get(0).f11455g - fVar2.f11454f, fX3, iY);
                                this.f11497e.d(f11465k[0]);
                                this.f11494b.f11212f.f11497e.d(f11465k[1]);
                            }
                        }
                        f fVar6 = this.f11500h;
                        if (!fVar6.f11451c || !this.f11501i.f11451c || !fVar.f11451c || !fVar2.f11451c) {
                            return;
                        }
                        q(f11465k, this.f11500h.f11454f + fVar6.f11460l.get(0).f11455g, this.f11501i.f11460l.get(0).f11455g - this.f11501i.f11454f, fVar.f11454f + fVar.f11460l.get(0).f11455g, fVar2.f11460l.get(0).f11455g - fVar2.f11454f, fX3, iY);
                        this.f11497e.d(f11465k[0]);
                        this.f11494b.f11212f.f11497e.d(f11465k[1]);
                    } else if (z5 && z7) {
                        if (!this.f11500h.f11451c || !this.f11501i.f11451c) {
                            return;
                        }
                        float fX4 = this.f11494b.x();
                        int i11 = this.f11500h.f11460l.get(0).f11455g + this.f11500h.f11454f;
                        int i12 = this.f11501i.f11460l.get(0).f11455g - this.f11501i.f11454f;
                        if (iY == -1 || iY == 0) {
                            int iG3 = g(i12 - i11, 0);
                            int i13 = (int) ((iG3 * fX4) + 0.5f);
                            int iG4 = g(i13, 1);
                            if (i13 != iG4) {
                                iG3 = (int) ((iG4 / fX4) + 0.5f);
                            }
                            this.f11497e.d(iG3);
                            this.f11494b.f11212f.f11497e.d(iG4);
                        } else if (iY == 1) {
                            int iG5 = g(i12 - i11, 0);
                            int i14 = (int) ((iG5 / fX4) + 0.5f);
                            int iG6 = g(i14, 1);
                            if (i14 != iG6) {
                                iG5 = (int) ((iG6 * fX4) + 0.5f);
                            }
                            this.f11497e.d(iG5);
                            this.f11494b.f11212f.f11497e.d(iG6);
                        }
                    } else if (z6 && z8) {
                        if (!fVar.f11451c || !fVar2.f11451c) {
                            return;
                        }
                        float fX5 = this.f11494b.x();
                        int i15 = fVar.f11460l.get(0).f11455g + fVar.f11454f;
                        int i16 = fVar2.f11460l.get(0).f11455g - fVar2.f11454f;
                        if (iY == -1) {
                            iG = g(i16 - i15, 1);
                            i6 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i6, 0);
                            if (i6 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f11497e.d(iG2);
                            this.f11494b.f11212f.f11497e.d(iG);
                        } else if (iY == 0) {
                            int iG7 = g(i16 - i15, 1);
                            int i17 = (int) ((iG7 * fX5) + 0.5f);
                            int iG8 = g(i17, 0);
                            if (i17 != iG8) {
                                iG7 = (int) ((iG8 / fX5) + 0.5f);
                            }
                            this.f11497e.d(iG8);
                            this.f11494b.f11212f.f11497e.d(iG7);
                        } else if (iY == 1) {
                            iG = g(i16 - i15, 1);
                            i6 = (int) ((iG / fX5) + 0.5f);
                            iG2 = g(i6, 0);
                            if (i6 != iG2) {
                                iG = (int) ((iG2 * fX5) + 0.5f);
                            }
                            this.f11497e.d(iG2);
                            this.f11494b.f11212f.f11497e.d(iG);
                        }
                    }
                } else {
                    int iY2 = eVar2.y();
                    if (iY2 != -1) {
                        if (iY2 == 0) {
                            e4.e eVar3 = this.f11494b;
                            fX2 = eVar3.f11212f.f11497e.f11455g / eVar3.x();
                            i7 = (int) (fX2 + 0.5f);
                        } else if (iY2 != 1) {
                            i7 = 0;
                        } else {
                            e4.e eVar4 = this.f11494b;
                            f6 = eVar4.f11212f.f11497e.f11455g;
                            fX = eVar4.x();
                        }
                        this.f11497e.d(i7);
                    } else {
                        e4.e eVar5 = this.f11494b;
                        f6 = eVar5.f11212f.f11497e.f11455g;
                        fX = eVar5.x();
                    }
                    fX2 = f6 * fX;
                    i7 = (int) (fX2 + 0.5f);
                    this.f11497e.d(i7);
                }
            }
        }
        f fVar7 = this.f11500h;
        if (fVar7.f11451c) {
            f fVar8 = this.f11501i;
            if (fVar8.f11451c) {
                if (fVar7.f11458j && fVar8.f11458j && this.f11497e.f11458j) {
                    return;
                }
                if (!this.f11497e.f11458j && this.f11496d == e4.e.b.MATCH_CONSTRAINT) {
                    e4.e eVar6 = this.f11494b;
                    if (eVar6.f11246w == 0 && !eVar6.k0()) {
                        f fVar9 = this.f11500h.f11460l.get(0);
                        f fVar10 = this.f11501i.f11460l.get(0);
                        int i18 = fVar9.f11455g;
                        f fVar11 = this.f11500h;
                        int i19 = i18 + fVar11.f11454f;
                        int i20 = fVar10.f11455g + this.f11501i.f11454f;
                        fVar11.d(i19);
                        this.f11501i.d(i20);
                        this.f11497e.d(i20 - i19);
                        return;
                    }
                }
                if (!this.f11497e.f11458j && this.f11496d == e4.e.b.MATCH_CONSTRAINT && this.f11493a == 1 && this.f11500h.f11460l.size() > 0 && this.f11501i.f11460l.size() > 0) {
                    int iMin = Math.min((this.f11501i.f11460l.get(0).f11455g + this.f11501i.f11454f) - (this.f11500h.f11460l.get(0).f11455g + this.f11500h.f11454f), this.f11497e.f11461m);
                    e4.e eVar7 = this.f11494b;
                    int i21 = eVar7.A;
                    int iMax = Math.max(eVar7.f11252z, iMin);
                    if (i21 > 0) {
                        iMax = Math.min(i21, iMax);
                    }
                    this.f11497e.d(iMax);
                }
                if (this.f11497e.f11458j) {
                    f fVar12 = this.f11500h.f11460l.get(0);
                    f fVar13 = this.f11501i.f11460l.get(0);
                    int i22 = fVar12.f11455g + this.f11500h.f11454f;
                    int i23 = fVar13.f11455g + this.f11501i.f11454f;
                    float fA = this.f11494b.A();
                    if (fVar12 == fVar13) {
                        i22 = fVar12.f11455g;
                        i23 = fVar13.f11455g;
                        fA = 0.5f;
                    }
                    this.f11500h.d((int) (i22 + 0.5f + (((i23 - i22) - this.f11497e.f11455g) * fA)));
                    this.f11501i.d(this.f11500h.f11455g + this.f11497e.f11455g);
                }
            }
        }
    }

    @Override // f4.p
    void d() {
        e4.e eVarM;
        e4.e eVarM2;
        e4.e eVar = this.f11494b;
        if (eVar.f11202a) {
            this.f11497e.d(eVar.Y());
        }
        if (this.f11497e.f11458j) {
            e4.e.b bVar = this.f11496d;
            e4.e.b bVar2 = e4.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarM = this.f11494b.M()) != null && (eVarM.C() == e4.e.b.FIXED || eVarM.C() == bVar2)) {
                b(this.f11500h, eVarM.f11210e.f11500h, this.f11494b.Q.f());
                b(this.f11501i, eVarM.f11210e.f11501i, -this.f11494b.S.f());
                return;
            }
        } else {
            e4.e.b bVarC = this.f11494b.C();
            this.f11496d = bVarC;
            if (bVarC != e4.e.b.MATCH_CONSTRAINT) {
                e4.e.b bVar3 = e4.e.b.MATCH_PARENT;
                if (bVarC == bVar3 && (eVarM2 = this.f11494b.M()) != null && (eVarM2.C() == e4.e.b.FIXED || eVarM2.C() == bVar3)) {
                    int iY = (eVarM2.Y() - this.f11494b.Q.f()) - this.f11494b.S.f();
                    b(this.f11500h, eVarM2.f11210e.f11500h, this.f11494b.Q.f());
                    b(this.f11501i, eVarM2.f11210e.f11501i, -this.f11494b.S.f());
                    this.f11497e.d(iY);
                    return;
                }
                if (this.f11496d == e4.e.b.FIXED) {
                    this.f11497e.d(this.f11494b.Y());
                }
            }
        }
        g gVar = this.f11497e;
        if (gVar.f11458j) {
            e4.e eVar2 = this.f11494b;
            if (eVar2.f11202a) {
                e4.d[] dVarArr = eVar2.Y;
                e4.d dVar = dVarArr[0];
                e4.d dVar2 = dVar.f11197f;
                if (dVar2 != null && dVarArr[1].f11197f != null) {
                    if (eVar2.k0()) {
                        this.f11500h.f11454f = this.f11494b.Y[0].f();
                        this.f11501i.f11454f = -this.f11494b.Y[1].f();
                        return;
                    }
                    f fVarH = h(this.f11494b.Y[0]);
                    if (fVarH != null) {
                        b(this.f11500h, fVarH, this.f11494b.Y[0].f());
                    }
                    f fVarH2 = h(this.f11494b.Y[1]);
                    if (fVarH2 != null) {
                        b(this.f11501i, fVarH2, -this.f11494b.Y[1].f());
                    }
                    this.f11500h.f11450b = true;
                    this.f11501i.f11450b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f11500h, fVarH3, this.f11494b.Y[0].f());
                        b(this.f11501i, this.f11500h, this.f11497e.f11455g);
                        return;
                    }
                    return;
                }
                e4.d dVar3 = dVarArr[1];
                if (dVar3.f11197f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f11501i, fVarH4, -this.f11494b.Y[1].f());
                        b(this.f11500h, this.f11501i, -this.f11497e.f11455g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof e4.i) || eVar2.M() == null || this.f11494b.q(e4.d.b.CENTER).f11197f != null) {
                    return;
                }
                b(this.f11500h, this.f11494b.M().f11210e.f11500h, this.f11494b.Z());
                b(this.f11501i, this.f11500h, this.f11497e.f11455g);
                return;
            }
        }
        if (this.f11496d == e4.e.b.MATCH_CONSTRAINT) {
            e4.e eVar3 = this.f11494b;
            int i6 = eVar3.f11246w;
            if (i6 == 2) {
                e4.e eVarM3 = eVar3.M();
                if (eVarM3 != null) {
                    g gVar2 = eVarM3.f11212f.f11497e;
                    this.f11497e.f11460l.add(gVar2);
                    gVar2.f11459k.add(this.f11497e);
                    g gVar3 = this.f11497e;
                    gVar3.f11450b = true;
                    gVar3.f11459k.add(this.f11500h);
                    this.f11497e.f11459k.add(this.f11501i);
                }
            } else if (i6 == 3) {
                if (eVar3.f11248x == 3) {
                    this.f11500h.f11449a = this;
                    this.f11501i.f11449a = this;
                    n nVar = eVar3.f11212f;
                    nVar.f11500h.f11449a = this;
                    nVar.f11501i.f11449a = this;
                    gVar.f11449a = this;
                    if (eVar3.m0()) {
                        this.f11497e.f11460l.add(this.f11494b.f11212f.f11497e);
                        this.f11494b.f11212f.f11497e.f11459k.add(this.f11497e);
                        n nVar2 = this.f11494b.f11212f;
                        nVar2.f11497e.f11449a = this;
                        this.f11497e.f11460l.add(nVar2.f11500h);
                        this.f11497e.f11460l.add(this.f11494b.f11212f.f11501i);
                        this.f11494b.f11212f.f11500h.f11459k.add(this.f11497e);
                        this.f11494b.f11212f.f11501i.f11459k.add(this.f11497e);
                    } else if (this.f11494b.k0()) {
                        this.f11494b.f11212f.f11497e.f11460l.add(this.f11497e);
                        this.f11497e.f11459k.add(this.f11494b.f11212f.f11497e);
                    } else {
                        this.f11494b.f11212f.f11497e.f11460l.add(this.f11497e);
                    }
                } else {
                    g gVar4 = eVar3.f11212f.f11497e;
                    gVar.f11460l.add(gVar4);
                    gVar4.f11459k.add(this.f11497e);
                    this.f11494b.f11212f.f11500h.f11459k.add(this.f11497e);
                    this.f11494b.f11212f.f11501i.f11459k.add(this.f11497e);
                    g gVar5 = this.f11497e;
                    gVar5.f11450b = true;
                    gVar5.f11459k.add(this.f11500h);
                    this.f11497e.f11459k.add(this.f11501i);
                    this.f11500h.f11460l.add(this.f11497e);
                    this.f11501i.f11460l.add(this.f11497e);
                }
            }
        }
        e4.e eVar4 = this.f11494b;
        e4.d[] dVarArr2 = eVar4.Y;
        e4.d dVar4 = dVarArr2[0];
        e4.d dVar5 = dVar4.f11197f;
        if (dVar5 != null && dVarArr2[1].f11197f != null) {
            if (eVar4.k0()) {
                this.f11500h.f11454f = this.f11494b.Y[0].f();
                this.f11501i.f11454f = -this.f11494b.Y[1].f();
                return;
            }
            f fVarH5 = h(this.f11494b.Y[0]);
            f fVarH6 = h(this.f11494b.Y[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f11502j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f11500h, fVarH7, this.f11494b.Y[0].f());
                c(this.f11501i, this.f11500h, 1, this.f11497e);
                return;
            }
            return;
        }
        e4.d dVar6 = dVarArr2[1];
        if (dVar6.f11197f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f11501i, fVarH8, -this.f11494b.Y[1].f());
                c(this.f11500h, this.f11501i, -1, this.f11497e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof e4.i) || eVar4.M() == null) {
            return;
        }
        b(this.f11500h, this.f11494b.M().f11210e.f11500h, this.f11494b.Z());
        c(this.f11501i, this.f11500h, 1, this.f11497e);
    }

    @Override // f4.p
    public void e() {
        f fVar = this.f11500h;
        if (fVar.f11458j) {
            this.f11494b.q1(fVar.f11455g);
        }
    }

    @Override // f4.p
    void f() {
        this.f11495c = null;
        this.f11500h.c();
        this.f11501i.c();
        this.f11497e.c();
        this.f11499g = false;
    }

    @Override // f4.p
    boolean m() {
        return this.f11496d != e4.e.b.MATCH_CONSTRAINT || this.f11494b.f11246w == 0;
    }

    void r() {
        this.f11499g = false;
        this.f11500h.c();
        this.f11500h.f11458j = false;
        this.f11501i.c();
        this.f11501i.f11458j = false;
        this.f11497e.f11458j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f11494b.v();
    }
}
