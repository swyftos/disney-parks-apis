package Y;

/* JADX INFO: compiled from: WidgetRun.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    X.e f13537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f13538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected X.e.b f13539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f13540e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13541f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f13542g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f13543h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f13544i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f13545j = b.NONE;

    /* JADX INFO: compiled from: WidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13546a;

        static {
            int[] iArr = new int[X.d.b.values().length];
            f13546a = iArr;
            try {
                iArr[X.d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13546a[X.d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13546a[X.d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13546a[X.d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13546a[X.d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: WidgetRun.java */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(X.e eVar) {
        this.f13537b = eVar;
    }

    private void l(int i10, int i11) {
        int i12 = this.f13536a;
        if (i12 == 0) {
            this.f13540e.d(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f13540e.d(Math.min(g(this.f13540e.f13504m, i10), i11));
            return;
        }
        if (i12 == 2) {
            X.e eVarI = this.f13537b.I();
            if (eVarI != null) {
                g gVar = (i10 == 0 ? eVarI.f12907e : eVarI.f12909f).f13540e;
                if (gVar.f13492j) {
                    X.e eVar = this.f13537b;
                    this.f13540e.d(g((int) ((gVar.f13489g * (i10 == 0 ? eVar.f12865B : eVar.f12871E)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        X.e eVar2 = this.f13537b;
        p pVar = eVar2.f12907e;
        X.e.b bVar = pVar.f13539d;
        X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f13536a == 3) {
            n nVar = eVar2.f12909f;
            if (nVar.f13539d == bVar2 && nVar.f13536a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            pVar = eVar2.f12909f;
        }
        if (pVar.f13540e.f13492j) {
            float fT = eVar2.t();
            this.f13540e.d(i10 == 1 ? (int) ((pVar.f13540e.f13489g / fT) + 0.5f) : (int) ((fT * pVar.f13540e.f13489g) + 0.5f));
        }
    }

    protected final void b(f fVar, f fVar2, int i10) {
        fVar.f13494l.add(fVar2);
        fVar.f13488f = i10;
        fVar2.f13493k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f13494l.add(fVar2);
        fVar.f13494l.add(this.f13540e);
        fVar.f13490h = i10;
        fVar.f13491i = gVar;
        fVar2.f13493k.add(fVar);
        gVar.f13493k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        if (i11 == 0) {
            X.e eVar = this.f13537b;
            int i12 = eVar.f12863A;
            int iMax = Math.max(eVar.f12949z, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            X.e eVar2 = this.f13537b;
            int i13 = eVar2.f12869D;
            int iMax2 = Math.max(eVar2.f12867C, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    protected final f h(X.d dVar) {
        X.d dVar2 = dVar.f12847f;
        if (dVar2 == null) {
            return null;
        }
        X.e eVar = dVar2.f12845d;
        int i10 = a.f13546a[dVar2.f12846e.ordinal()];
        if (i10 == 1) {
            return eVar.f12907e.f13543h;
        }
        if (i10 == 2) {
            return eVar.f12907e.f13544i;
        }
        if (i10 == 3) {
            return eVar.f12909f.f13543h;
        }
        if (i10 == 4) {
            return eVar.f12909f.f13518k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f12909f.f13544i;
    }

    protected final f i(X.d dVar, int i10) {
        X.d dVar2 = dVar.f12847f;
        if (dVar2 == null) {
            return null;
        }
        X.e eVar = dVar2.f12845d;
        p pVar = i10 == 0 ? eVar.f12907e : eVar.f12909f;
        int i11 = a.f13546a[dVar2.f12846e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f13544i;
        }
        return pVar.f13543h;
    }

    public long j() {
        g gVar = this.f13540e;
        if (gVar.f13492j) {
            return gVar.f13489g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f13542g;
    }

    abstract boolean m();

    protected void n(d dVar, X.d dVar2, X.d dVar3, int i10) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f13492j && fVarH2.f13492j) {
            int iE = fVarH.f13489g + dVar2.e();
            int iE2 = fVarH2.f13489g - dVar3.e();
            int i11 = iE2 - iE;
            if (!this.f13540e.f13492j && this.f13539d == X.e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f13540e;
            if (gVar.f13492j) {
                if (gVar.f13489g == i11) {
                    this.f13543h.d(iE);
                    this.f13544i.d(iE2);
                    return;
                }
                X.e eVar = this.f13537b;
                float fW = i10 == 0 ? eVar.w() : eVar.P();
                if (fVarH == fVarH2) {
                    iE = fVarH.f13489g;
                    iE2 = fVarH2.f13489g;
                    fW = 0.5f;
                }
                this.f13543h.d((int) (iE + 0.5f + (((iE2 - iE) - this.f13540e.f13489g) * fW)));
                this.f13544i.d(this.f13543h.f13489g + this.f13540e.f13489g);
            }
        }
    }

    @Override // Y.d
    public void a(d dVar) {
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
