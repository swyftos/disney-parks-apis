package Y;

/* JADX INFO: compiled from: WidgetRun.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    X.e f5242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f5243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected X.e.b f5244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f5245e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5246f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f5247g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f5248h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f5249i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f5250j = b.NONE;

    /* JADX INFO: compiled from: WidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5251a;

        static {
            int[] iArr = new int[X.d.b.values().length];
            f5251a = iArr;
            try {
                iArr[X.d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5251a[X.d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5251a[X.d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5251a[X.d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5251a[X.d.b.BOTTOM.ordinal()] = 5;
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
        this.f5242b = eVar;
    }

    private void l(int i5, int i6) {
        int i7 = this.f5241a;
        if (i7 == 0) {
            this.f5245e.d(g(i6, i5));
            return;
        }
        if (i7 == 1) {
            this.f5245e.d(Math.min(g(this.f5245e.f5209m, i5), i6));
            return;
        }
        if (i7 == 2) {
            X.e eVarI = this.f5242b.I();
            if (eVarI != null) {
                g gVar = (i5 == 0 ? eVarI.f4825e : eVarI.f4827f).f5245e;
                if (gVar.f5197j) {
                    X.e eVar = this.f5242b;
                    this.f5245e.d(g((int) ((gVar.f5194g * (i5 == 0 ? eVar.f4783B : eVar.f4789E)) + 0.5f), i5));
                    return;
                }
                return;
            }
            return;
        }
        if (i7 != 3) {
            return;
        }
        X.e eVar2 = this.f5242b;
        p pVar = eVar2.f4825e;
        X.e.b bVar = pVar.f5244d;
        X.e.b bVar2 = X.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f5241a == 3) {
            n nVar = eVar2.f4827f;
            if (nVar.f5244d == bVar2 && nVar.f5241a == 3) {
                return;
            }
        }
        if (i5 == 0) {
            pVar = eVar2.f4827f;
        }
        if (pVar.f5245e.f5197j) {
            float fT = eVar2.t();
            this.f5245e.d(i5 == 1 ? (int) ((pVar.f5245e.f5194g / fT) + 0.5f) : (int) ((fT * pVar.f5245e.f5194g) + 0.5f));
        }
    }

    protected final void b(f fVar, f fVar2, int i5) {
        fVar.f5199l.add(fVar2);
        fVar.f5193f = i5;
        fVar2.f5198k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i5, g gVar) {
        fVar.f5199l.add(fVar2);
        fVar.f5199l.add(this.f5245e);
        fVar.f5195h = i5;
        fVar.f5196i = gVar;
        fVar2.f5198k.add(fVar);
        gVar.f5198k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i5, int i6) {
        if (i6 == 0) {
            X.e eVar = this.f5242b;
            int i7 = eVar.f4781A;
            int iMax = Math.max(eVar.f4867z, i5);
            if (i7 > 0) {
                iMax = Math.min(i7, i5);
            }
            if (iMax != i5) {
                return iMax;
            }
        } else {
            X.e eVar2 = this.f5242b;
            int i8 = eVar2.f4787D;
            int iMax2 = Math.max(eVar2.f4785C, i5);
            if (i8 > 0) {
                iMax2 = Math.min(i8, i5);
            }
            if (iMax2 != i5) {
                return iMax2;
            }
        }
        return i5;
    }

    protected final f h(X.d dVar) {
        X.d dVar2 = dVar.f4765f;
        if (dVar2 == null) {
            return null;
        }
        X.e eVar = dVar2.f4763d;
        int i5 = a.f5251a[dVar2.f4764e.ordinal()];
        if (i5 == 1) {
            return eVar.f4825e.f5248h;
        }
        if (i5 == 2) {
            return eVar.f4825e.f5249i;
        }
        if (i5 == 3) {
            return eVar.f4827f.f5248h;
        }
        if (i5 == 4) {
            return eVar.f4827f.f5223k;
        }
        if (i5 != 5) {
            return null;
        }
        return eVar.f4827f.f5249i;
    }

    protected final f i(X.d dVar, int i5) {
        X.d dVar2 = dVar.f4765f;
        if (dVar2 == null) {
            return null;
        }
        X.e eVar = dVar2.f4763d;
        p pVar = i5 == 0 ? eVar.f4825e : eVar.f4827f;
        int i6 = a.f5251a[dVar2.f4764e.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f5249i;
        }
        return pVar.f5248h;
    }

    public long j() {
        g gVar = this.f5245e;
        if (gVar.f5197j) {
            return gVar.f5194g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f5247g;
    }

    abstract boolean m();

    protected void n(d dVar, X.d dVar2, X.d dVar3, int i5) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f5197j && fVarH2.f5197j) {
            int iE = fVarH.f5194g + dVar2.e();
            int iE2 = fVarH2.f5194g - dVar3.e();
            int i6 = iE2 - iE;
            if (!this.f5245e.f5197j && this.f5244d == X.e.b.MATCH_CONSTRAINT) {
                l(i5, i6);
            }
            g gVar = this.f5245e;
            if (gVar.f5197j) {
                if (gVar.f5194g == i6) {
                    this.f5248h.d(iE);
                    this.f5249i.d(iE2);
                    return;
                }
                X.e eVar = this.f5242b;
                float fW = i5 == 0 ? eVar.w() : eVar.P();
                if (fVarH == fVarH2) {
                    iE = fVarH.f5194g;
                    iE2 = fVarH2.f5194g;
                    fW = 0.5f;
                }
                this.f5248h.d((int) (iE + 0.5f + (((iE2 - iE) - this.f5245e.f5194g) * fW)));
                this.f5249i.d(this.f5248h.f5194g + this.f5245e.f5194g);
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
