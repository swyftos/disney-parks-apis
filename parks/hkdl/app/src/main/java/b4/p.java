package b4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a4.e f10021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f10022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected a4.e.b f10023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f10024e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10025f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f10026g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f10027h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f10028i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f10029j = b.NONE;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10030a;

        static {
            int[] iArr = new int[a4.d.b.values().length];
            f10030a = iArr;
            try {
                iArr[a4.d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10030a[a4.d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10030a[a4.d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10030a[a4.d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10030a[a4.d.b.BOTTOM.ordinal()] = 5;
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

    public p(a4.e eVar) {
        this.f10021b = eVar;
    }

    private void l(int i6, int i7) {
        int i8 = this.f10020a;
        if (i8 == 0) {
            this.f10024e.d(g(i7, i6));
            return;
        }
        if (i8 == 1) {
            this.f10024e.d(Math.min(g(this.f10024e.f9988m, i6), i7));
            return;
        }
        if (i8 == 2) {
            a4.e eVarM = this.f10021b.M();
            if (eVarM != null) {
                g gVar = (i6 == 0 ? eVarM.f428e : eVarM.f430f).f10024e;
                if (gVar.f9985j) {
                    a4.e eVar = this.f10021b;
                    this.f10024e.d(g((int) ((gVar.f9982g * (i6 == 0 ? eVar.B : eVar.E)) + 0.5f), i6));
                    return;
                }
                return;
            }
            return;
        }
        if (i8 != 3) {
            return;
        }
        a4.e eVar2 = this.f10021b;
        p pVar = eVar2.f428e;
        a4.e.b bVar = pVar.f10023d;
        a4.e.b bVar2 = a4.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f10020a == 3) {
            n nVar = eVar2.f430f;
            if (nVar.f10023d == bVar2 && nVar.f10020a == 3) {
                return;
            }
        }
        if (i6 == 0) {
            pVar = eVar2.f430f;
        }
        if (pVar.f10024e.f9985j) {
            float fX = eVar2.x();
            this.f10024e.d(i6 == 1 ? (int) ((pVar.f10024e.f9982g / fX) + 0.5f) : (int) ((fX * pVar.f10024e.f9982g) + 0.5f));
        }
    }

    @Override // b4.d
    public void a(d dVar) {
    }

    protected final void b(f fVar, f fVar2, int i6) {
        fVar.f9987l.add(fVar2);
        fVar.f9981f = i6;
        fVar2.f9986k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i6, g gVar) {
        fVar.f9987l.add(fVar2);
        fVar.f9987l.add(this.f10024e);
        fVar.f9983h = i6;
        fVar.f9984i = gVar;
        fVar2.f9986k.add(fVar);
        gVar.f9986k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i6, int i7) {
        if (i7 == 0) {
            a4.e eVar = this.f10021b;
            int i8 = eVar.A;
            int iMax = Math.max(eVar.f470z, i6);
            if (i8 > 0) {
                iMax = Math.min(i8, i6);
            }
            if (iMax != i6) {
                return iMax;
            }
        } else {
            a4.e eVar2 = this.f10021b;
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

    protected final f h(a4.d dVar) {
        a4.d dVar2 = dVar.f415f;
        if (dVar2 == null) {
            return null;
        }
        a4.e eVar = dVar2.f413d;
        int i6 = a.f10030a[dVar2.f414e.ordinal()];
        if (i6 == 1) {
            return eVar.f428e.f10027h;
        }
        if (i6 == 2) {
            return eVar.f428e.f10028i;
        }
        if (i6 == 3) {
            return eVar.f430f.f10027h;
        }
        if (i6 == 4) {
            return eVar.f430f.f10002k;
        }
        if (i6 != 5) {
            return null;
        }
        return eVar.f430f.f10028i;
    }

    protected final f i(a4.d dVar, int i6) {
        a4.d dVar2 = dVar.f415f;
        if (dVar2 == null) {
            return null;
        }
        a4.e eVar = dVar2.f413d;
        p pVar = i6 == 0 ? eVar.f428e : eVar.f430f;
        int i7 = a.f10030a[dVar2.f414e.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f10028i;
        }
        return pVar.f10027h;
    }

    public long j() {
        g gVar = this.f10024e;
        if (gVar.f9985j) {
            return gVar.f9982g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f10026g;
    }

    abstract boolean m();

    protected void n(d dVar, a4.d dVar2, a4.d dVar3, int i6) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f9985j && fVarH2.f9985j) {
            int iF = fVarH.f9982g + dVar2.f();
            int iF2 = fVarH2.f9982g - dVar3.f();
            int i7 = iF2 - iF;
            if (!this.f10024e.f9985j && this.f10023d == a4.e.b.MATCH_CONSTRAINT) {
                l(i6, i7);
            }
            g gVar = this.f10024e;
            if (gVar.f9985j) {
                if (gVar.f9982g == i7) {
                    this.f10027h.d(iF);
                    this.f10028i.d(iF2);
                    return;
                }
                a4.e eVar = this.f10021b;
                float fA = i6 == 0 ? eVar.A() : eVar.T();
                if (fVarH == fVarH2) {
                    iF = fVarH.f9982g;
                    iF2 = fVarH2.f9982g;
                    fA = 0.5f;
                }
                this.f10027h.d((int) (iF + 0.5f + (((iF2 - iF) - this.f10024e.f9982g) * fA)));
                this.f10028i.d(this.f10027h.f9982g + this.f10024e.f9982g);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
