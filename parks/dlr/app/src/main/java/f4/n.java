package f4;

/* JADX INFO: loaded from: classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f11475k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f11476l;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11477a;

        static {
            int[] iArr = new int[p.b.values().length];
            f11477a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11477a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11477a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(e4.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f11475k = fVar;
        this.f11476l = null;
        this.f11500h.f11453e = f.a.TOP;
        this.f11501i.f11453e = f.a.BOTTOM;
        fVar.f11453e = f.a.BASELINE;
        this.f11498f = 1;
    }

    @Override // f4.p, f4.d
    public void a(d dVar) {
        float f6;
        float fX;
        float fX2;
        int i6;
        int i7 = a.f11477a[this.f11502j.ordinal()];
        if (i7 == 1) {
            p(dVar);
        } else if (i7 == 2) {
            o(dVar);
        } else if (i7 == 3) {
            e4.e eVar = this.f11494b;
            n(dVar, eVar.R, eVar.T, 1);
            return;
        }
        g gVar = this.f11497e;
        if (gVar.f11451c && !gVar.f11458j && this.f11496d == e4.e.b.MATCH_CONSTRAINT) {
            e4.e eVar2 = this.f11494b;
            int i8 = eVar2.f11248x;
            if (i8 == 2) {
                e4.e eVarM = eVar2.M();
                if (eVarM != null) {
                    g gVar2 = eVarM.f11212f.f11497e;
                    if (gVar2.f11458j) {
                        this.f11497e.d((int) ((gVar2.f11455g * this.f11494b.E) + 0.5f));
                    }
                }
            } else if (i8 == 3 && eVar2.f11210e.f11497e.f11458j) {
                int iY = eVar2.y();
                if (iY != -1) {
                    if (iY == 0) {
                        e4.e eVar3 = this.f11494b;
                        fX2 = eVar3.f11210e.f11497e.f11455g * eVar3.x();
                        i6 = (int) (fX2 + 0.5f);
                    } else if (iY != 1) {
                        i6 = 0;
                    } else {
                        e4.e eVar4 = this.f11494b;
                        f6 = eVar4.f11210e.f11497e.f11455g;
                        fX = eVar4.x();
                    }
                    this.f11497e.d(i6);
                } else {
                    e4.e eVar5 = this.f11494b;
                    f6 = eVar5.f11210e.f11497e.f11455g;
                    fX = eVar5.x();
                }
                fX2 = f6 / fX;
                i6 = (int) (fX2 + 0.5f);
                this.f11497e.d(i6);
            }
        }
        f fVar = this.f11500h;
        if (fVar.f11451c) {
            f fVar2 = this.f11501i;
            if (fVar2.f11451c) {
                if (fVar.f11458j && fVar2.f11458j && this.f11497e.f11458j) {
                    return;
                }
                if (!this.f11497e.f11458j && this.f11496d == e4.e.b.MATCH_CONSTRAINT) {
                    e4.e eVar6 = this.f11494b;
                    if (eVar6.f11246w == 0 && !eVar6.m0()) {
                        f fVar3 = this.f11500h.f11460l.get(0);
                        f fVar4 = this.f11501i.f11460l.get(0);
                        int i9 = fVar3.f11455g;
                        f fVar5 = this.f11500h;
                        int i10 = i9 + fVar5.f11454f;
                        int i11 = fVar4.f11455g + this.f11501i.f11454f;
                        fVar5.d(i10);
                        this.f11501i.d(i11);
                        this.f11497e.d(i11 - i10);
                        return;
                    }
                }
                if (!this.f11497e.f11458j && this.f11496d == e4.e.b.MATCH_CONSTRAINT && this.f11493a == 1 && this.f11500h.f11460l.size() > 0 && this.f11501i.f11460l.size() > 0) {
                    f fVar6 = this.f11500h.f11460l.get(0);
                    int i12 = (this.f11501i.f11460l.get(0).f11455g + this.f11501i.f11454f) - (fVar6.f11455g + this.f11500h.f11454f);
                    g gVar3 = this.f11497e;
                    int i13 = gVar3.f11461m;
                    if (i12 < i13) {
                        gVar3.d(i12);
                    } else {
                        gVar3.d(i13);
                    }
                }
                if (this.f11497e.f11458j && this.f11500h.f11460l.size() > 0 && this.f11501i.f11460l.size() > 0) {
                    f fVar7 = this.f11500h.f11460l.get(0);
                    f fVar8 = this.f11501i.f11460l.get(0);
                    int i14 = fVar7.f11455g + this.f11500h.f11454f;
                    int i15 = fVar8.f11455g + this.f11501i.f11454f;
                    float fT = this.f11494b.T();
                    if (fVar7 == fVar8) {
                        i14 = fVar7.f11455g;
                        i15 = fVar8.f11455g;
                        fT = 0.5f;
                    }
                    this.f11500h.d((int) (i14 + 0.5f + (((i15 - i14) - this.f11497e.f11455g) * fT)));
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
            this.f11497e.d(eVar.z());
        }
        if (!this.f11497e.f11458j) {
            this.f11496d = this.f11494b.V();
            if (this.f11494b.b0()) {
                this.f11476l = new f4.a(this);
            }
            e4.e.b bVar = this.f11496d;
            if (bVar != e4.e.b.MATCH_CONSTRAINT) {
                if (bVar == e4.e.b.MATCH_PARENT && (eVarM2 = this.f11494b.M()) != null && eVarM2.V() == e4.e.b.FIXED) {
                    int iZ = (eVarM2.z() - this.f11494b.R.f()) - this.f11494b.T.f();
                    b(this.f11500h, eVarM2.f11212f.f11500h, this.f11494b.R.f());
                    b(this.f11501i, eVarM2.f11212f.f11501i, -this.f11494b.T.f());
                    this.f11497e.d(iZ);
                    return;
                }
                if (this.f11496d == e4.e.b.FIXED) {
                    this.f11497e.d(this.f11494b.z());
                }
            }
        } else if (this.f11496d == e4.e.b.MATCH_PARENT && (eVarM = this.f11494b.M()) != null && eVarM.V() == e4.e.b.FIXED) {
            b(this.f11500h, eVarM.f11212f.f11500h, this.f11494b.R.f());
            b(this.f11501i, eVarM.f11212f.f11501i, -this.f11494b.T.f());
            return;
        }
        g gVar = this.f11497e;
        boolean z5 = gVar.f11458j;
        if (z5) {
            e4.e eVar2 = this.f11494b;
            if (eVar2.f11202a) {
                e4.d[] dVarArr = eVar2.Y;
                e4.d dVar = dVarArr[2];
                e4.d dVar2 = dVar.f11197f;
                if (dVar2 != null && dVarArr[3].f11197f != null) {
                    if (eVar2.m0()) {
                        this.f11500h.f11454f = this.f11494b.Y[2].f();
                        this.f11501i.f11454f = -this.f11494b.Y[3].f();
                    } else {
                        f fVarH = h(this.f11494b.Y[2]);
                        if (fVarH != null) {
                            b(this.f11500h, fVarH, this.f11494b.Y[2].f());
                        }
                        f fVarH2 = h(this.f11494b.Y[3]);
                        if (fVarH2 != null) {
                            b(this.f11501i, fVarH2, -this.f11494b.Y[3].f());
                        }
                        this.f11500h.f11450b = true;
                        this.f11501i.f11450b = true;
                    }
                    if (this.f11494b.b0()) {
                        b(this.f11475k, this.f11500h, this.f11494b.r());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f11500h, fVarH3, this.f11494b.Y[2].f());
                        b(this.f11501i, this.f11500h, this.f11497e.f11455g);
                        if (this.f11494b.b0()) {
                            b(this.f11475k, this.f11500h, this.f11494b.r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                e4.d dVar3 = dVarArr[3];
                if (dVar3.f11197f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f11501i, fVarH4, -this.f11494b.Y[3].f());
                        b(this.f11500h, this.f11501i, -this.f11497e.f11455g);
                    }
                    if (this.f11494b.b0()) {
                        b(this.f11475k, this.f11500h, this.f11494b.r());
                        return;
                    }
                    return;
                }
                e4.d dVar4 = dVarArr[4];
                if (dVar4.f11197f != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f11475k, fVarH5, 0);
                        b(this.f11500h, this.f11475k, -this.f11494b.r());
                        b(this.f11501i, this.f11500h, this.f11497e.f11455g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof e4.i) || eVar2.M() == null || this.f11494b.q(e4.d.b.CENTER).f11197f != null) {
                    return;
                }
                b(this.f11500h, this.f11494b.M().f11212f.f11500h, this.f11494b.a0());
                b(this.f11501i, this.f11500h, this.f11497e.f11455g);
                if (this.f11494b.b0()) {
                    b(this.f11475k, this.f11500h, this.f11494b.r());
                    return;
                }
                return;
            }
        }
        if (z5 || this.f11496d != e4.e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            e4.e eVar3 = this.f11494b;
            int i6 = eVar3.f11248x;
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
            } else if (i6 == 3 && !eVar3.m0()) {
                e4.e eVar4 = this.f11494b;
                if (eVar4.f11246w != 3) {
                    g gVar4 = eVar4.f11210e.f11497e;
                    this.f11497e.f11460l.add(gVar4);
                    gVar4.f11459k.add(this.f11497e);
                    g gVar5 = this.f11497e;
                    gVar5.f11450b = true;
                    gVar5.f11459k.add(this.f11500h);
                    this.f11497e.f11459k.add(this.f11501i);
                }
            }
        }
        e4.e eVar5 = this.f11494b;
        e4.d[] dVarArr2 = eVar5.Y;
        e4.d dVar5 = dVarArr2[2];
        e4.d dVar6 = dVar5.f11197f;
        if (dVar6 != null && dVarArr2[3].f11197f != null) {
            if (eVar5.m0()) {
                this.f11500h.f11454f = this.f11494b.Y[2].f();
                this.f11501i.f11454f = -this.f11494b.Y[3].f();
            } else {
                f fVarH6 = h(this.f11494b.Y[2]);
                f fVarH7 = h(this.f11494b.Y[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f11502j = p.b.CENTER;
            }
            if (this.f11494b.b0()) {
                c(this.f11475k, this.f11500h, 1, this.f11476l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f11500h, fVarH8, this.f11494b.Y[2].f());
                c(this.f11501i, this.f11500h, 1, this.f11497e);
                if (this.f11494b.b0()) {
                    c(this.f11475k, this.f11500h, 1, this.f11476l);
                }
                e4.e.b bVar2 = this.f11496d;
                e4.e.b bVar3 = e4.e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f11494b.x() > 0.0f) {
                    l lVar = this.f11494b.f11210e;
                    if (lVar.f11496d == bVar3) {
                        lVar.f11497e.f11459k.add(this.f11497e);
                        this.f11497e.f11460l.add(this.f11494b.f11210e.f11497e);
                        this.f11497e.f11449a = this;
                    }
                }
            }
        } else {
            e4.d dVar7 = dVarArr2[3];
            if (dVar7.f11197f != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f11501i, fVarH9, -this.f11494b.Y[3].f());
                    c(this.f11500h, this.f11501i, -1, this.f11497e);
                    if (this.f11494b.b0()) {
                        c(this.f11475k, this.f11500h, 1, this.f11476l);
                    }
                }
            } else {
                e4.d dVar8 = dVarArr2[4];
                if (dVar8.f11197f != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f11475k, fVarH10, 0);
                        c(this.f11500h, this.f11475k, -1, this.f11476l);
                        c(this.f11501i, this.f11500h, 1, this.f11497e);
                    }
                } else if (!(eVar5 instanceof e4.i) && eVar5.M() != null) {
                    b(this.f11500h, this.f11494b.M().f11212f.f11500h, this.f11494b.a0());
                    c(this.f11501i, this.f11500h, 1, this.f11497e);
                    if (this.f11494b.b0()) {
                        c(this.f11475k, this.f11500h, 1, this.f11476l);
                    }
                    e4.e.b bVar4 = this.f11496d;
                    e4.e.b bVar5 = e4.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f11494b.x() > 0.0f) {
                        l lVar2 = this.f11494b.f11210e;
                        if (lVar2.f11496d == bVar5) {
                            lVar2.f11497e.f11459k.add(this.f11497e);
                            this.f11497e.f11460l.add(this.f11494b.f11210e.f11497e);
                            this.f11497e.f11449a = this;
                        }
                    }
                }
            }
        }
        if (this.f11497e.f11460l.size() == 0) {
            this.f11497e.f11451c = true;
        }
    }

    @Override // f4.p
    public void e() {
        f fVar = this.f11500h;
        if (fVar.f11458j) {
            this.f11494b.r1(fVar.f11455g);
        }
    }

    @Override // f4.p
    void f() {
        this.f11495c = null;
        this.f11500h.c();
        this.f11501i.c();
        this.f11475k.c();
        this.f11497e.c();
        this.f11499g = false;
    }

    @Override // f4.p
    boolean m() {
        return this.f11496d != e4.e.b.MATCH_CONSTRAINT || this.f11494b.f11248x == 0;
    }

    void q() {
        this.f11499g = false;
        this.f11500h.c();
        this.f11500h.f11458j = false;
        this.f11501i.c();
        this.f11501i.f11458j = false;
        this.f11475k.c();
        this.f11475k.f11458j = false;
        this.f11497e.f11458j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f11494b.v();
    }
}
