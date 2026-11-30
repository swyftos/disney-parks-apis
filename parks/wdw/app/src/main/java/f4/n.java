package f4;

/* JADX INFO: loaded from: classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f11237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f11238l;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11239a;

        static {
            int[] iArr = new int[p.b.values().length];
            f11239a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11239a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11239a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(e4.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f11237k = fVar;
        this.f11238l = null;
        this.f11262h.f11215e = f.a.TOP;
        this.f11263i.f11215e = f.a.BOTTOM;
        fVar.f11215e = f.a.BASELINE;
        this.f11260f = 1;
    }

    @Override // f4.p, f4.d
    public void a(d dVar) {
        float f6;
        float fX;
        float fX2;
        int i6;
        int i7 = a.f11239a[this.f11264j.ordinal()];
        if (i7 == 1) {
            p(dVar);
        } else if (i7 == 2) {
            o(dVar);
        } else if (i7 == 3) {
            e4.e eVar = this.f11256b;
            n(dVar, eVar.R, eVar.T, 1);
            return;
        }
        g gVar = this.f11259e;
        if (gVar.f11213c && !gVar.f11220j && this.f11258d == e4.e.b.MATCH_CONSTRAINT) {
            e4.e eVar2 = this.f11256b;
            int i8 = eVar2.f11015x;
            if (i8 == 2) {
                e4.e eVarM = eVar2.M();
                if (eVarM != null) {
                    g gVar2 = eVarM.f10979f.f11259e;
                    if (gVar2.f11220j) {
                        this.f11259e.d((int) ((gVar2.f11217g * this.f11256b.E) + 0.5f));
                    }
                }
            } else if (i8 == 3 && eVar2.f10977e.f11259e.f11220j) {
                int iY = eVar2.y();
                if (iY != -1) {
                    if (iY == 0) {
                        e4.e eVar3 = this.f11256b;
                        fX2 = eVar3.f10977e.f11259e.f11217g * eVar3.x();
                        i6 = (int) (fX2 + 0.5f);
                    } else if (iY != 1) {
                        i6 = 0;
                    } else {
                        e4.e eVar4 = this.f11256b;
                        f6 = eVar4.f10977e.f11259e.f11217g;
                        fX = eVar4.x();
                    }
                    this.f11259e.d(i6);
                } else {
                    e4.e eVar5 = this.f11256b;
                    f6 = eVar5.f10977e.f11259e.f11217g;
                    fX = eVar5.x();
                }
                fX2 = f6 / fX;
                i6 = (int) (fX2 + 0.5f);
                this.f11259e.d(i6);
            }
        }
        f fVar = this.f11262h;
        if (fVar.f11213c) {
            f fVar2 = this.f11263i;
            if (fVar2.f11213c) {
                if (fVar.f11220j && fVar2.f11220j && this.f11259e.f11220j) {
                    return;
                }
                if (!this.f11259e.f11220j && this.f11258d == e4.e.b.MATCH_CONSTRAINT) {
                    e4.e eVar6 = this.f11256b;
                    if (eVar6.f11013w == 0 && !eVar6.m0()) {
                        f fVar3 = this.f11262h.f11222l.get(0);
                        f fVar4 = this.f11263i.f11222l.get(0);
                        int i9 = fVar3.f11217g;
                        f fVar5 = this.f11262h;
                        int i10 = i9 + fVar5.f11216f;
                        int i11 = fVar4.f11217g + this.f11263i.f11216f;
                        fVar5.d(i10);
                        this.f11263i.d(i11);
                        this.f11259e.d(i11 - i10);
                        return;
                    }
                }
                if (!this.f11259e.f11220j && this.f11258d == e4.e.b.MATCH_CONSTRAINT && this.f11255a == 1 && this.f11262h.f11222l.size() > 0 && this.f11263i.f11222l.size() > 0) {
                    f fVar6 = this.f11262h.f11222l.get(0);
                    int i12 = (this.f11263i.f11222l.get(0).f11217g + this.f11263i.f11216f) - (fVar6.f11217g + this.f11262h.f11216f);
                    g gVar3 = this.f11259e;
                    int i13 = gVar3.f11223m;
                    if (i12 < i13) {
                        gVar3.d(i12);
                    } else {
                        gVar3.d(i13);
                    }
                }
                if (this.f11259e.f11220j && this.f11262h.f11222l.size() > 0 && this.f11263i.f11222l.size() > 0) {
                    f fVar7 = this.f11262h.f11222l.get(0);
                    f fVar8 = this.f11263i.f11222l.get(0);
                    int i14 = fVar7.f11217g + this.f11262h.f11216f;
                    int i15 = fVar8.f11217g + this.f11263i.f11216f;
                    float fT = this.f11256b.T();
                    if (fVar7 == fVar8) {
                        i14 = fVar7.f11217g;
                        i15 = fVar8.f11217g;
                        fT = 0.5f;
                    }
                    this.f11262h.d((int) (i14 + 0.5f + (((i15 - i14) - this.f11259e.f11217g) * fT)));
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
            this.f11259e.d(eVar.z());
        }
        if (!this.f11259e.f11220j) {
            this.f11258d = this.f11256b.V();
            if (this.f11256b.b0()) {
                this.f11238l = new f4.a(this);
            }
            e4.e.b bVar = this.f11258d;
            if (bVar != e4.e.b.MATCH_CONSTRAINT) {
                if (bVar == e4.e.b.MATCH_PARENT && (eVarM2 = this.f11256b.M()) != null && eVarM2.V() == e4.e.b.FIXED) {
                    int iZ = (eVarM2.z() - this.f11256b.R.f()) - this.f11256b.T.f();
                    b(this.f11262h, eVarM2.f10979f.f11262h, this.f11256b.R.f());
                    b(this.f11263i, eVarM2.f10979f.f11263i, -this.f11256b.T.f());
                    this.f11259e.d(iZ);
                    return;
                }
                if (this.f11258d == e4.e.b.FIXED) {
                    this.f11259e.d(this.f11256b.z());
                }
            }
        } else if (this.f11258d == e4.e.b.MATCH_PARENT && (eVarM = this.f11256b.M()) != null && eVarM.V() == e4.e.b.FIXED) {
            b(this.f11262h, eVarM.f10979f.f11262h, this.f11256b.R.f());
            b(this.f11263i, eVarM.f10979f.f11263i, -this.f11256b.T.f());
            return;
        }
        g gVar = this.f11259e;
        boolean z5 = gVar.f11220j;
        if (z5) {
            e4.e eVar2 = this.f11256b;
            if (eVar2.f10969a) {
                e4.d[] dVarArr = eVar2.Y;
                e4.d dVar = dVarArr[2];
                e4.d dVar2 = dVar.f10964f;
                if (dVar2 != null && dVarArr[3].f10964f != null) {
                    if (eVar2.m0()) {
                        this.f11262h.f11216f = this.f11256b.Y[2].f();
                        this.f11263i.f11216f = -this.f11256b.Y[3].f();
                    } else {
                        f fVarH = h(this.f11256b.Y[2]);
                        if (fVarH != null) {
                            b(this.f11262h, fVarH, this.f11256b.Y[2].f());
                        }
                        f fVarH2 = h(this.f11256b.Y[3]);
                        if (fVarH2 != null) {
                            b(this.f11263i, fVarH2, -this.f11256b.Y[3].f());
                        }
                        this.f11262h.f11212b = true;
                        this.f11263i.f11212b = true;
                    }
                    if (this.f11256b.b0()) {
                        b(this.f11237k, this.f11262h, this.f11256b.r());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f11262h, fVarH3, this.f11256b.Y[2].f());
                        b(this.f11263i, this.f11262h, this.f11259e.f11217g);
                        if (this.f11256b.b0()) {
                            b(this.f11237k, this.f11262h, this.f11256b.r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                e4.d dVar3 = dVarArr[3];
                if (dVar3.f10964f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f11263i, fVarH4, -this.f11256b.Y[3].f());
                        b(this.f11262h, this.f11263i, -this.f11259e.f11217g);
                    }
                    if (this.f11256b.b0()) {
                        b(this.f11237k, this.f11262h, this.f11256b.r());
                        return;
                    }
                    return;
                }
                e4.d dVar4 = dVarArr[4];
                if (dVar4.f10964f != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f11237k, fVarH5, 0);
                        b(this.f11262h, this.f11237k, -this.f11256b.r());
                        b(this.f11263i, this.f11262h, this.f11259e.f11217g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof e4.i) || eVar2.M() == null || this.f11256b.q(e4.d.b.CENTER).f10964f != null) {
                    return;
                }
                b(this.f11262h, this.f11256b.M().f10979f.f11262h, this.f11256b.a0());
                b(this.f11263i, this.f11262h, this.f11259e.f11217g);
                if (this.f11256b.b0()) {
                    b(this.f11237k, this.f11262h, this.f11256b.r());
                    return;
                }
                return;
            }
        }
        if (z5 || this.f11258d != e4.e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            e4.e eVar3 = this.f11256b;
            int i6 = eVar3.f11015x;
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
            } else if (i6 == 3 && !eVar3.m0()) {
                e4.e eVar4 = this.f11256b;
                if (eVar4.f11013w != 3) {
                    g gVar4 = eVar4.f10977e.f11259e;
                    this.f11259e.f11222l.add(gVar4);
                    gVar4.f11221k.add(this.f11259e);
                    g gVar5 = this.f11259e;
                    gVar5.f11212b = true;
                    gVar5.f11221k.add(this.f11262h);
                    this.f11259e.f11221k.add(this.f11263i);
                }
            }
        }
        e4.e eVar5 = this.f11256b;
        e4.d[] dVarArr2 = eVar5.Y;
        e4.d dVar5 = dVarArr2[2];
        e4.d dVar6 = dVar5.f10964f;
        if (dVar6 != null && dVarArr2[3].f10964f != null) {
            if (eVar5.m0()) {
                this.f11262h.f11216f = this.f11256b.Y[2].f();
                this.f11263i.f11216f = -this.f11256b.Y[3].f();
            } else {
                f fVarH6 = h(this.f11256b.Y[2]);
                f fVarH7 = h(this.f11256b.Y[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f11264j = p.b.CENTER;
            }
            if (this.f11256b.b0()) {
                c(this.f11237k, this.f11262h, 1, this.f11238l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f11262h, fVarH8, this.f11256b.Y[2].f());
                c(this.f11263i, this.f11262h, 1, this.f11259e);
                if (this.f11256b.b0()) {
                    c(this.f11237k, this.f11262h, 1, this.f11238l);
                }
                e4.e.b bVar2 = this.f11258d;
                e4.e.b bVar3 = e4.e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f11256b.x() > 0.0f) {
                    l lVar = this.f11256b.f10977e;
                    if (lVar.f11258d == bVar3) {
                        lVar.f11259e.f11221k.add(this.f11259e);
                        this.f11259e.f11222l.add(this.f11256b.f10977e.f11259e);
                        this.f11259e.f11211a = this;
                    }
                }
            }
        } else {
            e4.d dVar7 = dVarArr2[3];
            if (dVar7.f10964f != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f11263i, fVarH9, -this.f11256b.Y[3].f());
                    c(this.f11262h, this.f11263i, -1, this.f11259e);
                    if (this.f11256b.b0()) {
                        c(this.f11237k, this.f11262h, 1, this.f11238l);
                    }
                }
            } else {
                e4.d dVar8 = dVarArr2[4];
                if (dVar8.f10964f != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f11237k, fVarH10, 0);
                        c(this.f11262h, this.f11237k, -1, this.f11238l);
                        c(this.f11263i, this.f11262h, 1, this.f11259e);
                    }
                } else if (!(eVar5 instanceof e4.i) && eVar5.M() != null) {
                    b(this.f11262h, this.f11256b.M().f10979f.f11262h, this.f11256b.a0());
                    c(this.f11263i, this.f11262h, 1, this.f11259e);
                    if (this.f11256b.b0()) {
                        c(this.f11237k, this.f11262h, 1, this.f11238l);
                    }
                    e4.e.b bVar4 = this.f11258d;
                    e4.e.b bVar5 = e4.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f11256b.x() > 0.0f) {
                        l lVar2 = this.f11256b.f10977e;
                        if (lVar2.f11258d == bVar5) {
                            lVar2.f11259e.f11221k.add(this.f11259e);
                            this.f11259e.f11222l.add(this.f11256b.f10977e.f11259e);
                            this.f11259e.f11211a = this;
                        }
                    }
                }
            }
        }
        if (this.f11259e.f11222l.size() == 0) {
            this.f11259e.f11213c = true;
        }
    }

    @Override // f4.p
    public void e() {
        f fVar = this.f11262h;
        if (fVar.f11220j) {
            this.f11256b.r1(fVar.f11217g);
        }
    }

    @Override // f4.p
    void f() {
        this.f11257c = null;
        this.f11262h.c();
        this.f11263i.c();
        this.f11237k.c();
        this.f11259e.c();
        this.f11261g = false;
    }

    @Override // f4.p
    boolean m() {
        return this.f11258d != e4.e.b.MATCH_CONSTRAINT || this.f11256b.f11015x == 0;
    }

    void q() {
        this.f11261g = false;
        this.f11262h.c();
        this.f11262h.f11220j = false;
        this.f11263i.c();
        this.f11263i.f11220j = false;
        this.f11237k.c();
        this.f11237k.f11220j = false;
        this.f11259e.f11220j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f11256b.v();
    }
}
