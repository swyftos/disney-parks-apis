package b4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f10002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f10003l;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10004a;

        static {
            int[] iArr = new int[p.b.values().length];
            f10004a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10004a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10004a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(a4.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f10002k = fVar;
        this.f10003l = null;
        this.f10027h.f9980e = f.a.TOP;
        this.f10028i.f9980e = f.a.BOTTOM;
        fVar.f9980e = f.a.BASELINE;
        this.f10025f = 1;
    }

    @Override // b4.p, b4.d
    public void a(d dVar) {
        float f6;
        float fX;
        float fX2;
        int i6;
        int i7 = a.f10004a[this.f10029j.ordinal()];
        if (i7 == 1) {
            p(dVar);
        } else if (i7 == 2) {
            o(dVar);
        } else if (i7 == 3) {
            a4.e eVar = this.f10021b;
            n(dVar, eVar.R, eVar.T, 1);
            return;
        }
        g gVar = this.f10024e;
        if (gVar.f9978c && !gVar.f9985j && this.f10023d == a4.e.b.MATCH_CONSTRAINT) {
            a4.e eVar2 = this.f10021b;
            int i8 = eVar2.f466x;
            if (i8 == 2) {
                a4.e eVarM = eVar2.M();
                if (eVarM != null) {
                    g gVar2 = eVarM.f430f.f10024e;
                    if (gVar2.f9985j) {
                        this.f10024e.d((int) ((gVar2.f9982g * this.f10021b.E) + 0.5f));
                    }
                }
            } else if (i8 == 3 && eVar2.f428e.f10024e.f9985j) {
                int iY = eVar2.y();
                if (iY != -1) {
                    if (iY == 0) {
                        a4.e eVar3 = this.f10021b;
                        fX2 = eVar3.f428e.f10024e.f9982g * eVar3.x();
                        i6 = (int) (fX2 + 0.5f);
                    } else if (iY != 1) {
                        i6 = 0;
                    } else {
                        a4.e eVar4 = this.f10021b;
                        f6 = eVar4.f428e.f10024e.f9982g;
                        fX = eVar4.x();
                    }
                    this.f10024e.d(i6);
                } else {
                    a4.e eVar5 = this.f10021b;
                    f6 = eVar5.f428e.f10024e.f9982g;
                    fX = eVar5.x();
                }
                fX2 = f6 / fX;
                i6 = (int) (fX2 + 0.5f);
                this.f10024e.d(i6);
            }
        }
        f fVar = this.f10027h;
        if (fVar.f9978c) {
            f fVar2 = this.f10028i;
            if (fVar2.f9978c) {
                if (fVar.f9985j && fVar2.f9985j && this.f10024e.f9985j) {
                    return;
                }
                if (!this.f10024e.f9985j && this.f10023d == a4.e.b.MATCH_CONSTRAINT) {
                    a4.e eVar6 = this.f10021b;
                    if (eVar6.f464w == 0 && !eVar6.m0()) {
                        f fVar3 = this.f10027h.f9987l.get(0);
                        f fVar4 = this.f10028i.f9987l.get(0);
                        int i9 = fVar3.f9982g;
                        f fVar5 = this.f10027h;
                        int i10 = i9 + fVar5.f9981f;
                        int i11 = fVar4.f9982g + this.f10028i.f9981f;
                        fVar5.d(i10);
                        this.f10028i.d(i11);
                        this.f10024e.d(i11 - i10);
                        return;
                    }
                }
                if (!this.f10024e.f9985j && this.f10023d == a4.e.b.MATCH_CONSTRAINT && this.f10020a == 1 && this.f10027h.f9987l.size() > 0 && this.f10028i.f9987l.size() > 0) {
                    f fVar6 = this.f10027h.f9987l.get(0);
                    int i12 = (this.f10028i.f9987l.get(0).f9982g + this.f10028i.f9981f) - (fVar6.f9982g + this.f10027h.f9981f);
                    g gVar3 = this.f10024e;
                    int i13 = gVar3.f9988m;
                    if (i12 < i13) {
                        gVar3.d(i12);
                    } else {
                        gVar3.d(i13);
                    }
                }
                if (this.f10024e.f9985j && this.f10027h.f9987l.size() > 0 && this.f10028i.f9987l.size() > 0) {
                    f fVar7 = this.f10027h.f9987l.get(0);
                    f fVar8 = this.f10028i.f9987l.get(0);
                    int i14 = fVar7.f9982g + this.f10027h.f9981f;
                    int i15 = fVar8.f9982g + this.f10028i.f9981f;
                    float fT = this.f10021b.T();
                    if (fVar7 == fVar8) {
                        i14 = fVar7.f9982g;
                        i15 = fVar8.f9982g;
                        fT = 0.5f;
                    }
                    this.f10027h.d((int) (i14 + 0.5f + (((i15 - i14) - this.f10024e.f9982g) * fT)));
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
            this.f10024e.d(eVar.z());
        }
        if (!this.f10024e.f9985j) {
            this.f10023d = this.f10021b.V();
            if (this.f10021b.b0()) {
                this.f10003l = new b4.a(this);
            }
            a4.e.b bVar = this.f10023d;
            if (bVar != a4.e.b.MATCH_CONSTRAINT) {
                if (bVar == a4.e.b.MATCH_PARENT && (eVarM2 = this.f10021b.M()) != null && eVarM2.V() == a4.e.b.FIXED) {
                    int iZ = (eVarM2.z() - this.f10021b.R.f()) - this.f10021b.T.f();
                    b(this.f10027h, eVarM2.f430f.f10027h, this.f10021b.R.f());
                    b(this.f10028i, eVarM2.f430f.f10028i, -this.f10021b.T.f());
                    this.f10024e.d(iZ);
                    return;
                }
                if (this.f10023d == a4.e.b.FIXED) {
                    this.f10024e.d(this.f10021b.z());
                }
            }
        } else if (this.f10023d == a4.e.b.MATCH_PARENT && (eVarM = this.f10021b.M()) != null && eVarM.V() == a4.e.b.FIXED) {
            b(this.f10027h, eVarM.f430f.f10027h, this.f10021b.R.f());
            b(this.f10028i, eVarM.f430f.f10028i, -this.f10021b.T.f());
            return;
        }
        g gVar = this.f10024e;
        boolean z6 = gVar.f9985j;
        if (z6) {
            a4.e eVar2 = this.f10021b;
            if (eVar2.f420a) {
                a4.d[] dVarArr = eVar2.Y;
                a4.d dVar = dVarArr[2];
                a4.d dVar2 = dVar.f415f;
                if (dVar2 != null && dVarArr[3].f415f != null) {
                    if (eVar2.m0()) {
                        this.f10027h.f9981f = this.f10021b.Y[2].f();
                        this.f10028i.f9981f = -this.f10021b.Y[3].f();
                    } else {
                        f fVarH = h(this.f10021b.Y[2]);
                        if (fVarH != null) {
                            b(this.f10027h, fVarH, this.f10021b.Y[2].f());
                        }
                        f fVarH2 = h(this.f10021b.Y[3]);
                        if (fVarH2 != null) {
                            b(this.f10028i, fVarH2, -this.f10021b.Y[3].f());
                        }
                        this.f10027h.f9977b = true;
                        this.f10028i.f9977b = true;
                    }
                    if (this.f10021b.b0()) {
                        b(this.f10002k, this.f10027h, this.f10021b.r());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f10027h, fVarH3, this.f10021b.Y[2].f());
                        b(this.f10028i, this.f10027h, this.f10024e.f9982g);
                        if (this.f10021b.b0()) {
                            b(this.f10002k, this.f10027h, this.f10021b.r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                a4.d dVar3 = dVarArr[3];
                if (dVar3.f415f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f10028i, fVarH4, -this.f10021b.Y[3].f());
                        b(this.f10027h, this.f10028i, -this.f10024e.f9982g);
                    }
                    if (this.f10021b.b0()) {
                        b(this.f10002k, this.f10027h, this.f10021b.r());
                        return;
                    }
                    return;
                }
                a4.d dVar4 = dVarArr[4];
                if (dVar4.f415f != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f10002k, fVarH5, 0);
                        b(this.f10027h, this.f10002k, -this.f10021b.r());
                        b(this.f10028i, this.f10027h, this.f10024e.f9982g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof a4.i) || eVar2.M() == null || this.f10021b.q(a4.d.b.CENTER).f415f != null) {
                    return;
                }
                b(this.f10027h, this.f10021b.M().f430f.f10027h, this.f10021b.a0());
                b(this.f10028i, this.f10027h, this.f10024e.f9982g);
                if (this.f10021b.b0()) {
                    b(this.f10002k, this.f10027h, this.f10021b.r());
                    return;
                }
                return;
            }
        }
        if (z6 || this.f10023d != a4.e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            a4.e eVar3 = this.f10021b;
            int i6 = eVar3.f466x;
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
            } else if (i6 == 3 && !eVar3.m0()) {
                a4.e eVar4 = this.f10021b;
                if (eVar4.f464w != 3) {
                    g gVar4 = eVar4.f428e.f10024e;
                    this.f10024e.f9987l.add(gVar4);
                    gVar4.f9986k.add(this.f10024e);
                    g gVar5 = this.f10024e;
                    gVar5.f9977b = true;
                    gVar5.f9986k.add(this.f10027h);
                    this.f10024e.f9986k.add(this.f10028i);
                }
            }
        }
        a4.e eVar5 = this.f10021b;
        a4.d[] dVarArr2 = eVar5.Y;
        a4.d dVar5 = dVarArr2[2];
        a4.d dVar6 = dVar5.f415f;
        if (dVar6 != null && dVarArr2[3].f415f != null) {
            if (eVar5.m0()) {
                this.f10027h.f9981f = this.f10021b.Y[2].f();
                this.f10028i.f9981f = -this.f10021b.Y[3].f();
            } else {
                f fVarH6 = h(this.f10021b.Y[2]);
                f fVarH7 = h(this.f10021b.Y[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f10029j = p.b.CENTER;
            }
            if (this.f10021b.b0()) {
                c(this.f10002k, this.f10027h, 1, this.f10003l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f10027h, fVarH8, this.f10021b.Y[2].f());
                c(this.f10028i, this.f10027h, 1, this.f10024e);
                if (this.f10021b.b0()) {
                    c(this.f10002k, this.f10027h, 1, this.f10003l);
                }
                a4.e.b bVar2 = this.f10023d;
                a4.e.b bVar3 = a4.e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f10021b.x() > 0.0f) {
                    l lVar = this.f10021b.f428e;
                    if (lVar.f10023d == bVar3) {
                        lVar.f10024e.f9986k.add(this.f10024e);
                        this.f10024e.f9987l.add(this.f10021b.f428e.f10024e);
                        this.f10024e.f9976a = this;
                    }
                }
            }
        } else {
            a4.d dVar7 = dVarArr2[3];
            if (dVar7.f415f != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f10028i, fVarH9, -this.f10021b.Y[3].f());
                    c(this.f10027h, this.f10028i, -1, this.f10024e);
                    if (this.f10021b.b0()) {
                        c(this.f10002k, this.f10027h, 1, this.f10003l);
                    }
                }
            } else {
                a4.d dVar8 = dVarArr2[4];
                if (dVar8.f415f != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f10002k, fVarH10, 0);
                        c(this.f10027h, this.f10002k, -1, this.f10003l);
                        c(this.f10028i, this.f10027h, 1, this.f10024e);
                    }
                } else if (!(eVar5 instanceof a4.i) && eVar5.M() != null) {
                    b(this.f10027h, this.f10021b.M().f430f.f10027h, this.f10021b.a0());
                    c(this.f10028i, this.f10027h, 1, this.f10024e);
                    if (this.f10021b.b0()) {
                        c(this.f10002k, this.f10027h, 1, this.f10003l);
                    }
                    a4.e.b bVar4 = this.f10023d;
                    a4.e.b bVar5 = a4.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f10021b.x() > 0.0f) {
                        l lVar2 = this.f10021b.f428e;
                        if (lVar2.f10023d == bVar5) {
                            lVar2.f10024e.f9986k.add(this.f10024e);
                            this.f10024e.f9987l.add(this.f10021b.f428e.f10024e);
                            this.f10024e.f9976a = this;
                        }
                    }
                }
            }
        }
        if (this.f10024e.f9987l.size() == 0) {
            this.f10024e.f9978c = true;
        }
    }

    @Override // b4.p
    public void e() {
        f fVar = this.f10027h;
        if (fVar.f9985j) {
            this.f10021b.r1(fVar.f9982g);
        }
    }

    @Override // b4.p
    void f() {
        this.f10022c = null;
        this.f10027h.c();
        this.f10028i.c();
        this.f10002k.c();
        this.f10024e.c();
        this.f10026g = false;
    }

    @Override // b4.p
    boolean m() {
        return this.f10023d != a4.e.b.MATCH_CONSTRAINT || this.f10021b.f466x == 0;
    }

    void q() {
        this.f10026g = false;
        this.f10027h.c();
        this.f10027h.f9985j = false;
        this.f10028i.c();
        this.f10028i.f9985j = false;
        this.f10002k.c();
        this.f10002k.f9985j = false;
        this.f10024e.f9985j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f10021b.v();
    }
}
