package X;

/* JADX INFO: compiled from: Guideline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g extends e {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    protected float f4906L0 = -1.0f;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    protected int f4907M0 = -1;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    protected int f4908N0 = -1;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    protected boolean f4909O0 = true;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private d f4910P0 = this.f4806P;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f4911Q0 = 0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private int f4912R0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f4913S0;

    /* JADX INFO: compiled from: Guideline.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4914a;

        static {
            int[] iArr = new int[d.b.values().length];
            f4914a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4914a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4914a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4914a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4914a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4914a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4914a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4914a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4914a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public g() {
        this.f4814X.clear();
        this.f4814X.add(this.f4910P0);
        int length = this.f4813W.length;
        for (int i5 = 0; i5 < length; i5++) {
            this.f4813W[i5] = this.f4910P0;
        }
    }

    @Override // X.e
    public void g(U.d dVar, boolean z4) {
        f fVar = (f) I();
        if (fVar == null) {
            return;
        }
        d dVarM = fVar.m(d.b.LEFT);
        d dVarM2 = fVar.m(d.b.RIGHT);
        e eVar = this.f4818a0;
        boolean z5 = eVar != null && eVar.f4816Z[0] == e.b.WRAP_CONTENT;
        if (this.f4911Q0 == 0) {
            dVarM = fVar.m(d.b.TOP);
            dVarM2 = fVar.m(d.b.BOTTOM);
            e eVar2 = this.f4818a0;
            z5 = eVar2 != null && eVar2.f4816Z[1] == e.b.WRAP_CONTENT;
        }
        if (this.f4913S0 && this.f4910P0.m()) {
            U.i iVarQ = dVar.q(this.f4910P0);
            dVar.f(iVarQ, this.f4910P0.d());
            if (this.f4907M0 != -1) {
                if (z5) {
                    dVar.h(dVar.q(dVarM2), iVarQ, 0, 5);
                }
            } else if (this.f4908N0 != -1 && z5) {
                U.i iVarQ2 = dVar.q(dVarM2);
                dVar.h(iVarQ, dVar.q(dVarM), 0, 5);
                dVar.h(iVarQ2, iVarQ, 0, 5);
            }
            this.f4913S0 = false;
            return;
        }
        if (this.f4907M0 != -1) {
            U.i iVarQ3 = dVar.q(this.f4910P0);
            dVar.e(iVarQ3, dVar.q(dVarM), this.f4907M0, 8);
            if (z5) {
                dVar.h(dVar.q(dVarM2), iVarQ3, 0, 5);
                return;
            }
            return;
        }
        if (this.f4908N0 == -1) {
            if (this.f4906L0 != -1.0f) {
                dVar.d(U.d.s(dVar, dVar.q(this.f4910P0), dVar.q(dVarM2), this.f4906L0));
                return;
            }
            return;
        }
        U.i iVarQ4 = dVar.q(this.f4910P0);
        U.i iVarQ5 = dVar.q(dVarM2);
        dVar.e(iVarQ4, iVarQ5, -this.f4908N0, 8);
        if (z5) {
            dVar.h(iVarQ4, dVar.q(dVarM), 0, 5);
            dVar.h(iVarQ5, iVarQ4, 0, 5);
        }
    }

    @Override // X.e
    public boolean h() {
        return true;
    }

    @Override // X.e
    public boolean l0() {
        return this.f4913S0;
    }

    @Override // X.e
    public d m(d.b bVar) {
        int i5 = a.f4914a[bVar.ordinal()];
        if (i5 == 1 || i5 == 2) {
            if (this.f4911Q0 == 1) {
                return this.f4910P0;
            }
            return null;
        }
        if ((i5 == 3 || i5 == 4) && this.f4911Q0 == 0) {
            return this.f4910P0;
        }
        return null;
    }

    @Override // X.e
    public boolean m0() {
        return this.f4913S0;
    }

    @Override // X.e
    public void n1(U.d dVar, boolean z4) {
        if (I() == null) {
            return;
        }
        int iX = dVar.x(this.f4910P0);
        if (this.f4911Q0 == 1) {
            j1(iX);
            k1(0);
            I0(I().v());
            h1(0);
            return;
        }
        j1(0);
        k1(iX);
        h1(I().U());
        I0(0);
    }

    public d o1() {
        return this.f4910P0;
    }

    public int p1() {
        return this.f4911Q0;
    }

    public int q1() {
        return this.f4907M0;
    }

    public int r1() {
        return this.f4908N0;
    }

    public float s1() {
        return this.f4906L0;
    }

    public void t1(int i5) {
        this.f4910P0.s(i5);
        this.f4913S0 = true;
    }

    public void u1(int i5) {
        if (i5 > -1) {
            this.f4906L0 = -1.0f;
            this.f4907M0 = i5;
            this.f4908N0 = -1;
        }
    }

    public void v1(int i5) {
        if (i5 > -1) {
            this.f4906L0 = -1.0f;
            this.f4907M0 = -1;
            this.f4908N0 = i5;
        }
    }

    public void w1(float f5) {
        if (f5 > -1.0f) {
            this.f4906L0 = f5;
            this.f4907M0 = -1;
            this.f4908N0 = -1;
        }
    }

    public void x1(int i5) {
        if (this.f4911Q0 == i5) {
            return;
        }
        this.f4911Q0 = i5;
        this.f4814X.clear();
        if (this.f4911Q0 == 1) {
            this.f4910P0 = this.f4805O;
        } else {
            this.f4910P0 = this.f4806P;
        }
        this.f4814X.add(this.f4910P0);
        int length = this.f4813W.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f4813W[i6] = this.f4910P0;
        }
    }
}
