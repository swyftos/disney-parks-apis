package e4;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class h extends e {
    protected float V0 = -1.0f;
    protected int W0 = -1;
    protected int X0 = -1;
    protected boolean Y0 = true;
    private d Z0 = this.R;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f11316a1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f11317b1 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private boolean f11318c1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11319a;

        static {
            int[] iArr = new int[d.b.values().length];
            f11319a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11319a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11319a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11319a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11319a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11319a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11319a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11319a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11319a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public h() {
        this.Z.clear();
        this.Z.add(this.Z0);
        int length = this.Y.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.Y[i6] = this.Z0;
        }
    }

    public void A1(int i6) {
        this.Z0.t(i6);
        this.f11318c1 = true;
    }

    public void B1(int i6) {
        if (i6 > -1) {
            this.V0 = -1.0f;
            this.W0 = i6;
            this.X0 = -1;
        }
    }

    public void C1(int i6) {
        if (i6 > -1) {
            this.V0 = -1.0f;
            this.W0 = -1;
            this.X0 = i6;
        }
    }

    public void D1(float f6) {
        if (f6 > -1.0f) {
            this.V0 = f6;
            this.W0 = -1;
            this.X0 = -1;
        }
    }

    public void E1(int i6) {
        if (this.f11316a1 == i6) {
            return;
        }
        this.f11316a1 = i6;
        this.Z.clear();
        if (this.f11316a1 == 1) {
            this.Z0 = this.Q;
        } else {
            this.Z0 = this.R;
        }
        this.Z.add(this.Z0);
        int length = this.Y.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.Y[i7] = this.Z0;
        }
    }

    @Override // e4.e
    public void g(b4.d dVar, boolean z5) {
        f fVar = (f) M();
        if (fVar == null) {
            return;
        }
        d dVarQ = fVar.q(d.b.LEFT);
        d dVarQ2 = fVar.q(d.b.RIGHT);
        e eVar = this.f11207c0;
        boolean z6 = eVar != null && eVar.f11205b0[0] == e.b.WRAP_CONTENT;
        if (this.f11316a1 == 0) {
            dVarQ = fVar.q(d.b.TOP);
            dVarQ2 = fVar.q(d.b.BOTTOM);
            e eVar2 = this.f11207c0;
            z6 = eVar2 != null && eVar2.f11205b0[1] == e.b.WRAP_CONTENT;
        }
        if (this.f11318c1 && this.Z0.n()) {
            b4.i iVarQ = dVar.q(this.Z0);
            dVar.f(iVarQ, this.Z0.e());
            if (this.W0 != -1) {
                if (z6) {
                    dVar.h(dVar.q(dVarQ2), iVarQ, 0, 5);
                }
            } else if (this.X0 != -1 && z6) {
                b4.i iVarQ2 = dVar.q(dVarQ2);
                dVar.h(iVarQ, dVar.q(dVarQ), 0, 5);
                dVar.h(iVarQ2, iVarQ, 0, 5);
            }
            this.f11318c1 = false;
            return;
        }
        if (this.W0 != -1) {
            b4.i iVarQ3 = dVar.q(this.Z0);
            dVar.e(iVarQ3, dVar.q(dVarQ), this.W0, 8);
            if (z6) {
                dVar.h(dVar.q(dVarQ2), iVarQ3, 0, 5);
                return;
            }
            return;
        }
        if (this.X0 == -1) {
            if (this.V0 != -1.0f) {
                dVar.d(b4.d.s(dVar, dVar.q(this.Z0), dVar.q(dVarQ2), this.V0));
                return;
            }
            return;
        }
        b4.i iVarQ4 = dVar.q(this.Z0);
        b4.i iVarQ5 = dVar.q(dVarQ2);
        dVar.e(iVarQ4, iVarQ5, -this.X0, 8);
        if (z6) {
            dVar.h(iVarQ4, dVar.q(dVarQ), 0, 5);
            dVar.h(iVarQ5, iVarQ4, 0, 5);
        }
    }

    @Override // e4.e
    public boolean h() {
        return true;
    }

    @Override // e4.e
    public void n(e eVar, HashMap<e, e> map) {
        super.n(eVar, map);
        h hVar = (h) eVar;
        this.V0 = hVar.V0;
        this.W0 = hVar.W0;
        this.X0 = hVar.X0;
        this.Y0 = hVar.Y0;
        E1(hVar.f11316a1);
    }

    @Override // e4.e
    public boolean p0() {
        return this.f11318c1;
    }

    @Override // e4.e
    public d q(d.b bVar) {
        int i6 = a.f11319a[bVar.ordinal()];
        if (i6 == 1 || i6 == 2) {
            if (this.f11316a1 == 1) {
                return this.Z0;
            }
            return null;
        }
        if ((i6 == 3 || i6 == 4) && this.f11316a1 == 0) {
            return this.Z0;
        }
        return null;
    }

    @Override // e4.e
    public boolean q0() {
        return this.f11318c1;
    }

    @Override // e4.e
    public void u1(b4.d dVar, boolean z5) {
        if (M() == null) {
            return;
        }
        int iY = dVar.y(this.Z0);
        if (this.f11316a1 == 1) {
            q1(iY);
            r1(0);
            P0(M().z());
            o1(0);
            return;
        }
        q1(0);
        r1(iY);
        o1(M().Y());
        P0(0);
    }

    public d v1() {
        return this.Z0;
    }

    public int w1() {
        return this.f11316a1;
    }

    public int x1() {
        return this.W0;
    }

    public int y1() {
        return this.X0;
    }

    public float z1() {
        return this.V0;
    }
}
