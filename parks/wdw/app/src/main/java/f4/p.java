package f4;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e4.e f11256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f11257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e4.e.b f11258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f11259e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11260f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f11261g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f11262h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f11263i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f11264j = b.NONE;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11265a;

        static {
            int[] iArr = new int[e4.d.b.values().length];
            f11265a = iArr;
            try {
                iArr[e4.d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11265a[e4.d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11265a[e4.d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11265a[e4.d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11265a[e4.d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(e4.e eVar) {
        this.f11256b = eVar;
    }

    private void l(int i6, int i7) {
        int i8 = this.f11255a;
        if (i8 == 0) {
            this.f11259e.d(g(i7, i6));
            return;
        }
        if (i8 == 1) {
            this.f11259e.d(Math.min(g(this.f11259e.f11223m, i6), i7));
            return;
        }
        if (i8 == 2) {
            e4.e eVarM = this.f11256b.M();
            if (eVarM != null) {
                g gVar = (i6 == 0 ? eVarM.f10977e : eVarM.f10979f).f11259e;
                if (gVar.f11220j) {
                    e4.e eVar = this.f11256b;
                    this.f11259e.d(g((int) ((gVar.f11217g * (i6 == 0 ? eVar.B : eVar.E)) + 0.5f), i6));
                    return;
                }
                return;
            }
            return;
        }
        if (i8 != 3) {
            return;
        }
        e4.e eVar2 = this.f11256b;
        p pVar = eVar2.f10977e;
        e4.e.b bVar = pVar.f11258d;
        e4.e.b bVar2 = e4.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f11255a == 3) {
            n nVar = eVar2.f10979f;
            if (nVar.f11258d == bVar2 && nVar.f11255a == 3) {
                return;
            }
        }
        if (i6 == 0) {
            pVar = eVar2.f10979f;
        }
        if (pVar.f11259e.f11220j) {
            float fX = eVar2.x();
            this.f11259e.d(i6 == 1 ? (int) ((pVar.f11259e.f11217g / fX) + 0.5f) : (int) ((fX * pVar.f11259e.f11217g) + 0.5f));
        }
    }

    @Override // f4.d
    public void a(d dVar) {
    }

    protected final void b(f fVar, f fVar2, int i6) {
        fVar.f11222l.add(fVar2);
        fVar.f11216f = i6;
        fVar2.f11221k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i6, g gVar) {
        fVar.f11222l.add(fVar2);
        fVar.f11222l.add(this.f11259e);
        fVar.f11218h = i6;
        fVar.f11219i = gVar;
        fVar2.f11221k.add(fVar);
        gVar.f11221k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i6, int i7) {
        if (i7 == 0) {
            e4.e eVar = this.f11256b;
            int i8 = eVar.A;
            int iMax = Math.max(eVar.f11019z, i6);
            if (i8 > 0) {
                iMax = Math.min(i8, i6);
            }
            if (iMax != i6) {
                return iMax;
            }
        } else {
            e4.e eVar2 = this.f11256b;
            int i9 = eVar2.D;
            int iMax2 = Math.max(eVar2.C, i6);
            if (i9 > 0) {
                iMax2 = Math.min(i9, i6);
            }
            if (iMax2 != i6) {
                return iMax2;
            }
        }
        return i6;
    }

    protected final f h(e4.d dVar) {
        e4.d dVar2 = dVar.f10964f;
        if (dVar2 == null) {
            return null;
        }
        e4.e eVar = dVar2.f10962d;
        int i6 = a.f11265a[dVar2.f10963e.ordinal()];
        if (i6 == 1) {
            return eVar.f10977e.f11262h;
        }
        if (i6 == 2) {
            return eVar.f10977e.f11263i;
        }
        if (i6 == 3) {
            return eVar.f10979f.f11262h;
        }
        if (i6 == 4) {
            return eVar.f10979f.f11237k;
        }
        if (i6 != 5) {
            return null;
        }
        return eVar.f10979f.f11263i;
    }

    protected final f i(e4.d dVar, int i6) {
        e4.d dVar2 = dVar.f10964f;
        if (dVar2 == null) {
            return null;
        }
        e4.e eVar = dVar2.f10962d;
        p pVar = i6 == 0 ? eVar.f10977e : eVar.f10979f;
        int i7 = a.f11265a[dVar2.f10963e.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f11263i;
        }
        return pVar.f11262h;
    }

    public long j() {
        g gVar = this.f11259e;
        if (gVar.f11220j) {
            return gVar.f11217g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f11261g;
    }

    abstract boolean m();

    protected void n(d dVar, e4.d dVar2, e4.d dVar3, int i6) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f11220j && fVarH2.f11220j) {
            int iF = fVarH.f11217g + dVar2.f();
            int iF2 = fVarH2.f11217g - dVar3.f();
            int i7 = iF2 - iF;
            if (!this.f11259e.f11220j && this.f11258d == e4.e.b.MATCH_CONSTRAINT) {
                l(i6, i7);
            }
            g gVar = this.f11259e;
            if (gVar.f11220j) {
                if (gVar.f11217g == i7) {
                    this.f11262h.d(iF);
                    this.f11263i.d(iF2);
                    return;
                }
                e4.e eVar = this.f11256b;
                float fA = i6 == 0 ? eVar.A() : eVar.T();
                if (fVarH == fVarH2) {
                    iF = fVarH.f11217g;
                    iF2 = fVarH2.f11217g;
                    fA = 0.5f;
                }
                this.f11262h.d((int) (iF + 0.5f + (((iF2 - iF) - this.f11259e.f11217g) * fA)));
                this.f11263i.d(this.f11262h.f11217g + this.f11259e.f11217g);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
