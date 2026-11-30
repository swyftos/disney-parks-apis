package a4;

import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h extends e {
    protected float V0 = -1.0f;
    protected int W0 = -1;
    protected int X0 = -1;
    protected boolean Y0 = true;
    private d Z0 = this.R;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f534a1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f535b1 = 0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private boolean f536c1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f537a;

        static {
            int[] iArr = new int[d.b.values().length];
            f537a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f537a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f537a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f537a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f537a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f537a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f537a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f537a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f537a[d.b.NONE.ordinal()] = 9;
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
        this.f536c1 = true;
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
        if (this.f534a1 == i6) {
            return;
        }
        this.f534a1 = i6;
        this.Z.clear();
        if (this.f534a1 == 1) {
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

    @Override // a4.e
    public void g(x3.d dVar, boolean z6) {
        f fVar = (f) M();
        if (fVar == null) {
            return;
        }
        d dVarQ = fVar.q(d.b.LEFT);
        d dVarQ2 = fVar.q(d.b.RIGHT);
        e eVar = this.f425c0;
        boolean z7 = eVar != null && eVar.f423b0[0] == e.b.WRAP_CONTENT;
        if (this.f534a1 == 0) {
            dVarQ = fVar.q(d.b.TOP);
            dVarQ2 = fVar.q(d.b.BOTTOM);
            e eVar2 = this.f425c0;
            z7 = eVar2 != null && eVar2.f423b0[1] == e.b.WRAP_CONTENT;
        }
        if (this.f536c1 && this.Z0.n()) {
            x3.i iVarQ = dVar.q(this.Z0);
            dVar.f(iVarQ, this.Z0.e());
            if (this.W0 != -1) {
                if (z7) {
                    dVar.h(dVar.q(dVarQ2), iVarQ, 0, 5);
                }
            } else if (this.X0 != -1 && z7) {
                x3.i iVarQ2 = dVar.q(dVarQ2);
                dVar.h(iVarQ, dVar.q(dVarQ), 0, 5);
                dVar.h(iVarQ2, iVarQ, 0, 5);
            }
            this.f536c1 = false;
            return;
        }
        if (this.W0 != -1) {
            x3.i iVarQ3 = dVar.q(this.Z0);
            dVar.e(iVarQ3, dVar.q(dVarQ), this.W0, 8);
            if (z7) {
                dVar.h(dVar.q(dVarQ2), iVarQ3, 0, 5);
                return;
            }
            return;
        }
        if (this.X0 == -1) {
            if (this.V0 != -1.0f) {
                dVar.d(x3.d.s(dVar, dVar.q(this.Z0), dVar.q(dVarQ2), this.V0));
                return;
            }
            return;
        }
        x3.i iVarQ4 = dVar.q(this.Z0);
        x3.i iVarQ5 = dVar.q(dVarQ2);
        dVar.e(iVarQ4, iVarQ5, -this.X0, 8);
        if (z7) {
            dVar.h(iVarQ4, dVar.q(dVarQ), 0, 5);
            dVar.h(iVarQ5, iVarQ4, 0, 5);
        }
    }

    @Override // a4.e
    public boolean h() {
        return true;
    }

    @Override // a4.e
    public void n(e eVar, HashMap<e, e> map) {
        super.n(eVar, map);
        h hVar = (h) eVar;
        this.V0 = hVar.V0;
        this.W0 = hVar.W0;
        this.X0 = hVar.X0;
        this.Y0 = hVar.Y0;
        E1(hVar.f534a1);
    }

    @Override // a4.e
    public boolean p0() {
        return this.f536c1;
    }

    @Override // a4.e
    public d q(d.b bVar) {
        int i6 = a.f537a[bVar.ordinal()];
        if (i6 == 1 || i6 == 2) {
            if (this.f534a1 == 1) {
                return this.Z0;
            }
            return null;
        }
        if ((i6 == 3 || i6 == 4) && this.f534a1 == 0) {
            return this.Z0;
        }
        return null;
    }

    @Override // a4.e
    public boolean q0() {
        return this.f536c1;
    }

    @Override // a4.e
    public void u1(x3.d dVar, boolean z6) {
        if (M() == null) {
            return;
        }
        int iY = dVar.y(this.Z0);
        if (this.f534a1 == 1) {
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
        return this.f534a1;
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
