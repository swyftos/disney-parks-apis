package Y;

/* JADX INFO: compiled from: HorizontalWidgetRun.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f13508k = new int[2];

    /* JADX INFO: compiled from: HorizontalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13509a;

        static {
            int[] iArr = new int[p.b.values().length];
            f13509a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13509a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13509a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(X.e eVar) {
        super(eVar);
        this.f13543h.f13487e = f.a.LEFT;
        this.f13544i.f13487e = f.a.RIGHT;
        this.f13541f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // Y.p, Y.d
    public void a(d dVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float fT;
        float fT2;
        int i11;
        int i12 = a.f13509a[this.f13545j.ordinal()];
        if (i12 == 1) {
            p(dVar);
        } else if (i12 == 2) {
            o(dVar);
        } else if (i12 == 3) {
            X.e eVar = this.f13537b;
            n(dVar, eVar.f12887O, eVar.f12889Q, 0);
            return;
        }
        if (!this.f13540e.f13492j && this.f13539d == X.e.b.MATCH_CONSTRAINT) {
            X.e eVar2 = this.f13537b;
            int i13 = eVar2.f12943w;
            if (i13 == 2) {
                X.e eVarI = eVar2.I();
                if (eVarI != null) {
                    g gVar = eVarI.f12907e.f13540e;
                    if (gVar.f13492j) {
                        this.f13540e.d((int) ((gVar.f13489g * this.f13537b.f12865B) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = eVar2.f12945x;
                if (i14 == 0 || i14 == 3) {
                    n nVar = eVar2.f12909f;
                    f fVar = nVar.f13543h;
                    f fVar2 = nVar.f13544i;
                    boolean z10 = eVar2.f12887O.f12847f != null;
                    boolean z11 = eVar2.f12888P.f12847f != null;
                    boolean z12 = eVar2.f12889Q.f12847f != null;
                    boolean z13 = eVar2.f12890R.f12847f != null;
                    int iU = eVar2.u();
                    if (z10 && z11 && z12 && z13) {
                        float fT3 = this.f13537b.t();
                        if (fVar.f13492j && fVar2.f13492j) {
                            f fVar3 = this.f13543h;
                            if (fVar3.f13485c && this.f13544i.f13485c) {
                                q(f13508k, this.f13543h.f13488f + fVar3.f13494l.get(0).f13489g, this.f13544i.f13494l.get(0).f13489g - this.f13544i.f13488f, fVar.f13488f + fVar.f13489g, fVar2.f13489g - fVar2.f13488f, fT3, iU);
                                this.f13540e.d(f13508k[0]);
                                this.f13537b.f12909f.f13540e.d(f13508k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f13543h;
                        if (fVar4.f13492j) {
                            f fVar5 = this.f13544i;
                            if (fVar5.f13492j) {
                                if (!fVar.f13485c || !fVar2.f13485c) {
                                    return;
                                }
                                q(f13508k, fVar4.f13489g + fVar4.f13488f, fVar5.f13489g - fVar5.f13488f, fVar.f13488f + fVar.f13494l.get(0).f13489g, fVar2.f13494l.get(0).f13489g - fVar2.f13488f, fT3, iU);
                                this.f13540e.d(f13508k[0]);
                                this.f13537b.f12909f.f13540e.d(f13508k[1]);
                            }
                        }
                        f fVar6 = this.f13543h;
                        if (!fVar6.f13485c || !this.f13544i.f13485c || !fVar.f13485c || !fVar2.f13485c) {
                            return;
                        }
                        q(f13508k, this.f13543h.f13488f + fVar6.f13494l.get(0).f13489g, this.f13544i.f13494l.get(0).f13489g - this.f13544i.f13488f, fVar.f13488f + fVar.f13494l.get(0).f13489g, fVar2.f13494l.get(0).f13489g - fVar2.f13488f, fT3, iU);
                        this.f13540e.d(f13508k[0]);
                        this.f13537b.f12909f.f13540e.d(f13508k[1]);
                    } else if (z10 && z12) {
                        if (!this.f13543h.f13485c || !this.f13544i.f13485c) {
                            return;
                        }
                        float fT4 = this.f13537b.t();
                        int i15 = this.f13543h.f13494l.get(0).f13489g + this.f13543h.f13488f;
                        int i16 = this.f13544i.f13494l.get(0).f13489g - this.f13544i.f13488f;
                        if (iU == -1 || iU == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * fT4) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / fT4) + 0.5f);
                            }
                            this.f13540e.d(iG3);
                            this.f13537b.f12909f.f13540e.d(iG4);
                        } else if (iU == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / fT4) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * fT4) + 0.5f);
                            }
                            this.f13540e.d(iG5);
                            this.f13537b.f12909f.f13540e.d(iG6);
                        }
                    } else if (z11 && z13) {
                        if (!fVar.f13485c || !fVar2.f13485c) {
                            return;
                        }
                        float fT5 = this.f13537b.t();
                        int i19 = fVar.f13494l.get(0).f13489g + fVar.f13488f;
                        int i20 = fVar2.f13494l.get(0).f13489g - fVar2.f13488f;
                        if (iU == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f13540e.d(iG2);
                            this.f13537b.f12909f.f13540e.d(iG);
                        } else if (iU == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * fT5) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / fT5) + 0.5f);
                            }
                            this.f13540e.d(iG8);
                            this.f13537b.f12909f.f13540e.d(iG7);
                        } else if (iU == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fT5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fT5) + 0.5f);
                            }
                            this.f13540e.d(iG2);
                            this.f13537b.f12909f.f13540e.d(iG);
                        }
                    }
                } else {
                    int iU2 = eVar2.u();
                    if (iU2 != -1) {
                        if (iU2 == 0) {
                            X.e eVar3 = this.f13537b;
                            fT2 = eVar3.f12909f.f13540e.f13489g / eVar3.t();
                            i11 = (int) (fT2 + 0.5f);
                        } else if (iU2 != 1) {
                            i11 = 0;
                        } else {
                            X.e eVar4 = this.f13537b;
                            f10 = eVar4.f12909f.f13540e.f13489g;
                            fT = eVar4.t();
                        }
                        this.f13540e.d(i11);
                    } else {
                        X.e eVar5 = this.f13537b;
                        f10 = eVar5.f12909f.f13540e.f13489g;
                        fT = eVar5.t();
                    }
                    fT2 = f10 * fT;
                    i11 = (int) (fT2 + 0.5f);
                    this.f13540e.d(i11);
                }
            }
        }
        f fVar7 = this.f13543h;
        if (fVar7.f13485c) {
            f fVar8 = this.f13544i;
            if (fVar8.f13485c) {
                if (fVar7.f13492j && fVar8.f13492j && this.f13540e.f13492j) {
                    return;
                }
                if (!this.f13540e.f13492j && this.f13539d == X.e.b.MATCH_CONSTRAINT) {
                    X.e eVar6 = this.f13537b;
                    if (eVar6.f12943w == 0 && !eVar6.g0()) {
                        f fVar9 = this.f13543h.f13494l.get(0);
                        f fVar10 = this.f13544i.f13494l.get(0);
                        int i22 = fVar9.f13489g;
                        f fVar11 = this.f13543h;
                        int i23 = i22 + fVar11.f13488f;
                        int i24 = fVar10.f13489g + this.f13544i.f13488f;
                        fVar11.d(i23);
                        this.f13544i.d(i24);
                        this.f13540e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f13540e.f13492j && this.f13539d == X.e.b.MATCH_CONSTRAINT && this.f13536a == 1 && this.f13543h.f13494l.size() > 0 && this.f13544i.f13494l.size() > 0) {
                    int iMin = Math.min((this.f13544i.f13494l.get(0).f13489g + this.f13544i.f13488f) - (this.f13543h.f13494l.get(0).f13489g + this.f13543h.f13488f), this.f13540e.f13504m);
                    X.e eVar7 = this.f13537b;
                    int i25 = eVar7.f12863A;
                    int iMax = Math.max(eVar7.f12949z, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f13540e.d(iMax);
                }
                if (this.f13540e.f13492j) {
                    f fVar12 = this.f13543h.f13494l.get(0);
                    f fVar13 = this.f13544i.f13494l.get(0);
                    int i26 = fVar12.f13489g + this.f13543h.f13488f;
                    int i27 = fVar13.f13489g + this.f13544i.f13488f;
                    float fW = this.f13537b.w();
                    if (fVar12 == fVar13) {
                        i26 = fVar12.f13489g;
                        i27 = fVar13.f13489g;
                        fW = 0.5f;
                    }
                    this.f13543h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f13540e.f13489g) * fW)));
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
            this.f13540e.d(eVar.U());
        }
        if (this.f13540e.f13492j) {
            X.e.b bVar = this.f13539d;
            X.e.b bVar2 = X.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarI = this.f13537b.I()) != null && (eVarI.y() == X.e.b.FIXED || eVarI.y() == bVar2)) {
                b(this.f13543h, eVarI.f12907e.f13543h, this.f13537b.f12887O.e());
                b(this.f13544i, eVarI.f12907e.f13544i, -this.f13537b.f12889Q.e());
                return;
            }
        } else {
            X.e.b bVarY = this.f13537b.y();
            this.f13539d = bVarY;
            if (bVarY != X.e.b.MATCH_CONSTRAINT) {
                X.e.b bVar3 = X.e.b.MATCH_PARENT;
                if (bVarY == bVar3 && (eVarI2 = this.f13537b.I()) != null && (eVarI2.y() == X.e.b.FIXED || eVarI2.y() == bVar3)) {
                    int iU = (eVarI2.U() - this.f13537b.f12887O.e()) - this.f13537b.f12889Q.e();
                    b(this.f13543h, eVarI2.f12907e.f13543h, this.f13537b.f12887O.e());
                    b(this.f13544i, eVarI2.f12907e.f13544i, -this.f13537b.f12889Q.e());
                    this.f13540e.d(iU);
                    return;
                }
                if (this.f13539d == X.e.b.FIXED) {
                    this.f13540e.d(this.f13537b.U());
                }
            }
        }
        g gVar = this.f13540e;
        if (gVar.f13492j) {
            X.e eVar2 = this.f13537b;
            if (eVar2.f12899a) {
                X.d[] dVarArr = eVar2.f12895W;
                X.d dVar = dVarArr[0];
                X.d dVar2 = dVar.f12847f;
                if (dVar2 != null && dVarArr[1].f12847f != null) {
                    if (eVar2.g0()) {
                        this.f13543h.f13488f = this.f13537b.f12895W[0].e();
                        this.f13544i.f13488f = -this.f13537b.f12895W[1].e();
                        return;
                    }
                    f fVarH = h(this.f13537b.f12895W[0]);
                    if (fVarH != null) {
                        b(this.f13543h, fVarH, this.f13537b.f12895W[0].e());
                    }
                    f fVarH2 = h(this.f13537b.f12895W[1]);
                    if (fVarH2 != null) {
                        b(this.f13544i, fVarH2, -this.f13537b.f12895W[1].e());
                    }
                    this.f13543h.f13484b = true;
                    this.f13544i.f13484b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f13543h, fVarH3, this.f13537b.f12895W[0].e());
                        b(this.f13544i, this.f13543h, this.f13540e.f13489g);
                        return;
                    }
                    return;
                }
                X.d dVar3 = dVarArr[1];
                if (dVar3.f12847f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f13544i, fVarH4, -this.f13537b.f12895W[1].e());
                        b(this.f13543h, this.f13544i, -this.f13540e.f13489g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof X.h) || eVar2.I() == null || this.f13537b.m(X.d.b.CENTER).f12847f != null) {
                    return;
                }
                b(this.f13543h, this.f13537b.I().f12907e.f13543h, this.f13537b.V());
                b(this.f13544i, this.f13543h, this.f13540e.f13489g);
                return;
            }
        }
        if (this.f13539d == X.e.b.MATCH_CONSTRAINT) {
            X.e eVar3 = this.f13537b;
            int i10 = eVar3.f12943w;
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
            } else if (i10 == 3) {
                if (eVar3.f12945x == 3) {
                    this.f13543h.f13483a = this;
                    this.f13544i.f13483a = this;
                    n nVar = eVar3.f12909f;
                    nVar.f13543h.f13483a = this;
                    nVar.f13544i.f13483a = this;
                    gVar.f13483a = this;
                    if (eVar3.i0()) {
                        this.f13540e.f13494l.add(this.f13537b.f12909f.f13540e);
                        this.f13537b.f12909f.f13540e.f13493k.add(this.f13540e);
                        n nVar2 = this.f13537b.f12909f;
                        nVar2.f13540e.f13483a = this;
                        this.f13540e.f13494l.add(nVar2.f13543h);
                        this.f13540e.f13494l.add(this.f13537b.f12909f.f13544i);
                        this.f13537b.f12909f.f13543h.f13493k.add(this.f13540e);
                        this.f13537b.f12909f.f13544i.f13493k.add(this.f13540e);
                    } else if (this.f13537b.g0()) {
                        this.f13537b.f12909f.f13540e.f13494l.add(this.f13540e);
                        this.f13540e.f13493k.add(this.f13537b.f12909f.f13540e);
                    } else {
                        this.f13537b.f12909f.f13540e.f13494l.add(this.f13540e);
                    }
                } else {
                    g gVar4 = eVar3.f12909f.f13540e;
                    gVar.f13494l.add(gVar4);
                    gVar4.f13493k.add(this.f13540e);
                    this.f13537b.f12909f.f13543h.f13493k.add(this.f13540e);
                    this.f13537b.f12909f.f13544i.f13493k.add(this.f13540e);
                    g gVar5 = this.f13540e;
                    gVar5.f13484b = true;
                    gVar5.f13493k.add(this.f13543h);
                    this.f13540e.f13493k.add(this.f13544i);
                    this.f13543h.f13494l.add(this.f13540e);
                    this.f13544i.f13494l.add(this.f13540e);
                }
            }
        }
        X.e eVar4 = this.f13537b;
        X.d[] dVarArr2 = eVar4.f12895W;
        X.d dVar4 = dVarArr2[0];
        X.d dVar5 = dVar4.f12847f;
        if (dVar5 != null && dVarArr2[1].f12847f != null) {
            if (eVar4.g0()) {
                this.f13543h.f13488f = this.f13537b.f12895W[0].e();
                this.f13544i.f13488f = -this.f13537b.f12895W[1].e();
                return;
            }
            f fVarH5 = h(this.f13537b.f12895W[0]);
            f fVarH6 = h(this.f13537b.f12895W[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f13545j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f13543h, fVarH7, this.f13537b.f12895W[0].e());
                c(this.f13544i, this.f13543h, 1, this.f13540e);
                return;
            }
            return;
        }
        X.d dVar6 = dVarArr2[1];
        if (dVar6.f12847f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f13544i, fVarH8, -this.f13537b.f12895W[1].e());
                c(this.f13543h, this.f13544i, -1, this.f13540e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof X.h) || eVar4.I() == null) {
            return;
        }
        b(this.f13543h, this.f13537b.I().f12907e.f13543h, this.f13537b.V());
        c(this.f13544i, this.f13543h, 1, this.f13540e);
    }

    @Override // Y.p
    public void e() {
        f fVar = this.f13543h;
        if (fVar.f13492j) {
            this.f13537b.j1(fVar.f13489g);
        }
    }

    @Override // Y.p
    void f() {
        this.f13538c = null;
        this.f13543h.c();
        this.f13544i.c();
        this.f13540e.c();
        this.f13542g = false;
    }

    @Override // Y.p
    boolean m() {
        return this.f13539d != X.e.b.MATCH_CONSTRAINT || this.f13537b.f12943w == 0;
    }

    void r() {
        this.f13542g = false;
        this.f13543h.c();
        this.f13543h.f13492j = false;
        this.f13544i.c();
        this.f13544i.f13492j = false;
        this.f13540e.f13492j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f13537b.r();
    }
}
