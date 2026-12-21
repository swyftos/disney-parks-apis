package X;

/* JADX INFO: compiled from: Guideline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g extends e {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    protected float f12988L0 = -1.0f;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    protected int f12989M0 = -1;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    protected int f12990N0 = -1;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    protected boolean f12991O0 = true;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private d f12992P0 = this.f12888P;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f12993Q0 = 0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private int f12994R0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private boolean f12995S0;

    /* JADX INFO: compiled from: Guideline.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12996a;

        static {
            int[] iArr = new int[d.b.values().length];
            f12996a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12996a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12996a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12996a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12996a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12996a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12996a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12996a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12996a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public g() {
        this.f12896X.clear();
        this.f12896X.add(this.f12992P0);
        int length = this.f12895W.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f12895W[i10] = this.f12992P0;
        }
    }

    @Override // X.e
    public void g(U.d dVar, boolean z10) {
        f fVar = (f) I();
        if (fVar == null) {
            return;
        }
        d dVarM = fVar.m(d.b.LEFT);
        d dVarM2 = fVar.m(d.b.RIGHT);
        e eVar = this.f12900a0;
        boolean z11 = eVar != null && eVar.f12898Z[0] == e.b.WRAP_CONTENT;
        if (this.f12993Q0 == 0) {
            dVarM = fVar.m(d.b.TOP);
            dVarM2 = fVar.m(d.b.BOTTOM);
            e eVar2 = this.f12900a0;
            z11 = eVar2 != null && eVar2.f12898Z[1] == e.b.WRAP_CONTENT;
        }
        if (this.f12995S0 && this.f12992P0.m()) {
            U.i iVarQ = dVar.q(this.f12992P0);
            dVar.f(iVarQ, this.f12992P0.d());
            if (this.f12989M0 != -1) {
                if (z11) {
                    dVar.h(dVar.q(dVarM2), iVarQ, 0, 5);
                }
            } else if (this.f12990N0 != -1 && z11) {
                U.i iVarQ2 = dVar.q(dVarM2);
                dVar.h(iVarQ, dVar.q(dVarM), 0, 5);
                dVar.h(iVarQ2, iVarQ, 0, 5);
            }
            this.f12995S0 = false;
            return;
        }
        if (this.f12989M0 != -1) {
            U.i iVarQ3 = dVar.q(this.f12992P0);
            dVar.e(iVarQ3, dVar.q(dVarM), this.f12989M0, 8);
            if (z11) {
                dVar.h(dVar.q(dVarM2), iVarQ3, 0, 5);
                return;
            }
            return;
        }
        if (this.f12990N0 == -1) {
            if (this.f12988L0 != -1.0f) {
                dVar.d(U.d.s(dVar, dVar.q(this.f12992P0), dVar.q(dVarM2), this.f12988L0));
                return;
            }
            return;
        }
        U.i iVarQ4 = dVar.q(this.f12992P0);
        U.i iVarQ5 = dVar.q(dVarM2);
        dVar.e(iVarQ4, iVarQ5, -this.f12990N0, 8);
        if (z11) {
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
        return this.f12995S0;
    }

    @Override // X.e
    public d m(d.b bVar) {
        int i10 = a.f12996a[bVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.f12993Q0 == 1) {
                return this.f12992P0;
            }
            return null;
        }
        if ((i10 == 3 || i10 == 4) && this.f12993Q0 == 0) {
            return this.f12992P0;
        }
        return null;
    }

    @Override // X.e
    public boolean m0() {
        return this.f12995S0;
    }

    @Override // X.e
    public void n1(U.d dVar, boolean z10) {
        if (I() == null) {
            return;
        }
        int iX = dVar.x(this.f12992P0);
        if (this.f12993Q0 == 1) {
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
        return this.f12992P0;
    }

    public int p1() {
        return this.f12993Q0;
    }

    public int q1() {
        return this.f12989M0;
    }

    public int r1() {
        return this.f12990N0;
    }

    public float s1() {
        return this.f12988L0;
    }

    public void t1(int i10) {
        this.f12992P0.s(i10);
        this.f12995S0 = true;
    }

    public void u1(int i10) {
        if (i10 > -1) {
            this.f12988L0 = -1.0f;
            this.f12989M0 = i10;
            this.f12990N0 = -1;
        }
    }

    public void v1(int i10) {
        if (i10 > -1) {
            this.f12988L0 = -1.0f;
            this.f12989M0 = -1;
            this.f12990N0 = i10;
        }
    }

    public void w1(float f10) {
        if (f10 > -1.0f) {
            this.f12988L0 = f10;
            this.f12989M0 = -1;
            this.f12990N0 = -1;
        }
    }

    public void x1(int i10) {
        if (this.f12993Q0 == i10) {
            return;
        }
        this.f12993Q0 = i10;
        this.f12896X.clear();
        if (this.f12993Q0 == 1) {
            this.f12992P0 = this.f12887O;
        } else {
            this.f12992P0 = this.f12888P;
        }
        this.f12896X.add(this.f12992P0);
        int length = this.f12895W.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f12895W[i11] = this.f12992P0;
        }
    }
}
