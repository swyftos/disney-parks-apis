package e4;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a extends j {
    private int X0 = 0;
    private boolean Y0 = true;
    private int Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    boolean f10936a1 = false;

    public int A1() {
        return this.Z0;
    }

    public int B1() {
        int i6 = this.X0;
        if (i6 == 0 || i6 == 1) {
            return 0;
        }
        return (i6 == 2 || i6 == 3) ? 1 : -1;
    }

    protected void C1() {
        for (int i6 = 0; i6 < this.W0; i6++) {
            e eVar = this.V0[i6];
            if (this.Y0 || eVar.h()) {
                int i7 = this.X0;
                if (i7 == 0 || i7 == 1) {
                    eVar.W0(0, true);
                } else if (i7 == 2 || i7 == 3) {
                    eVar.W0(1, true);
                }
            }
        }
    }

    public void D1(boolean z5) {
        this.Y0 = z5;
    }

    public void E1(int i6) {
        this.X0 = i6;
    }

    public void F1(int i6) {
        this.Z0 = i6;
    }

    @Override // e4.e
    public void g(b4.d dVar, boolean z5) {
        d[] dVarArr;
        boolean z6;
        int i6;
        int i7;
        int i8;
        d[] dVarArr2 = this.Y;
        dVarArr2[0] = this.Q;
        dVarArr2[2] = this.R;
        dVarArr2[1] = this.S;
        dVarArr2[3] = this.T;
        int i9 = 0;
        while (true) {
            dVarArr = this.Y;
            if (i9 >= dVarArr.length) {
                break;
            }
            d dVar2 = dVarArr[i9];
            dVar2.f10967i = dVar.q(dVar2);
            i9++;
        }
        int i10 = this.X0;
        if (i10 < 0 || i10 >= 4) {
            return;
        }
        d dVar3 = dVarArr[i10];
        if (!this.f10936a1) {
            x1();
        }
        if (this.f10936a1) {
            this.f10936a1 = false;
            int i11 = this.X0;
            if (i11 == 0 || i11 == 1) {
                dVar.f(this.Q.f10967i, this.f10984h0);
                dVar.f(this.S.f10967i, this.f10984h0);
                return;
            } else {
                if (i11 == 2 || i11 == 3) {
                    dVar.f(this.R.f10967i, this.f10986i0);
                    dVar.f(this.T.f10967i, this.f10986i0);
                    return;
                }
                return;
            }
        }
        int i12 = 0;
        while (true) {
            if (i12 >= this.W0) {
                z6 = false;
                break;
            }
            e eVar = this.V0[i12];
            if ((this.Y0 || eVar.h()) && ((((i7 = this.X0) == 0 || i7 == 1) && eVar.C() == e.b.MATCH_CONSTRAINT && eVar.Q.f10964f != null && eVar.S.f10964f != null) || (((i8 = this.X0) == 2 || i8 == 3) && eVar.V() == e.b.MATCH_CONSTRAINT && eVar.R.f10964f != null && eVar.T.f10964f != null))) {
                z6 = true;
                break;
            }
            i12++;
        }
        boolean z7 = this.Q.l() || this.S.l();
        boolean z8 = this.R.l() || this.T.l();
        int i13 = !(!z6 && (((i6 = this.X0) == 0 && z7) || ((i6 == 2 && z8) || ((i6 == 1 && z7) || (i6 == 3 && z8))))) ? 4 : 5;
        for (int i14 = 0; i14 < this.W0; i14++) {
            e eVar2 = this.V0[i14];
            if (this.Y0 || eVar2.h()) {
                b4.i iVarQ = dVar.q(eVar2.Y[this.X0]);
                d[] dVarArr3 = eVar2.Y;
                int i15 = this.X0;
                d dVar4 = dVarArr3[i15];
                dVar4.f10967i = iVarQ;
                d dVar5 = dVar4.f10964f;
                int i16 = (dVar5 == null || dVar5.f10962d != this) ? 0 : dVar4.f10965g;
                if (i15 == 0 || i15 == 2) {
                    dVar.i(dVar3.f10967i, iVarQ, this.Z0 - i16, z6);
                } else {
                    dVar.g(dVar3.f10967i, iVarQ, this.Z0 + i16, z6);
                }
                dVar.e(dVar3.f10967i, iVarQ, this.Z0 + i16, i13);
            }
        }
        int i17 = this.X0;
        if (i17 == 0) {
            dVar.e(this.S.f10967i, this.Q.f10967i, 0, 8);
            dVar.e(this.Q.f10967i, this.f10974c0.S.f10967i, 0, 4);
            dVar.e(this.Q.f10967i, this.f10974c0.Q.f10967i, 0, 0);
            return;
        }
        if (i17 == 1) {
            dVar.e(this.Q.f10967i, this.S.f10967i, 0, 8);
            dVar.e(this.Q.f10967i, this.f10974c0.Q.f10967i, 0, 4);
            dVar.e(this.Q.f10967i, this.f10974c0.S.f10967i, 0, 0);
        } else if (i17 == 2) {
            dVar.e(this.T.f10967i, this.R.f10967i, 0, 8);
            dVar.e(this.R.f10967i, this.f10974c0.T.f10967i, 0, 4);
            dVar.e(this.R.f10967i, this.f10974c0.R.f10967i, 0, 0);
        } else if (i17 == 3) {
            dVar.e(this.R.f10967i, this.T.f10967i, 0, 8);
            dVar.e(this.R.f10967i, this.f10974c0.R.f10967i, 0, 4);
            dVar.e(this.R.f10967i, this.f10974c0.T.f10967i, 0, 0);
        }
    }

    @Override // e4.e
    public boolean h() {
        return true;
    }

    @Override // e4.j, e4.e
    public void n(e eVar, HashMap<e, e> map) {
        super.n(eVar, map);
        a aVar = (a) eVar;
        this.X0 = aVar.X0;
        this.Y0 = aVar.Y0;
        this.Z0 = aVar.Z0;
    }

    @Override // e4.e
    public boolean p0() {
        return this.f10936a1;
    }

    @Override // e4.e
    public boolean q0() {
        return this.f10936a1;
    }

    @Override // e4.e
    public String toString() {
        String str = "[Barrier] " + v() + " {";
        for (int i6 = 0; i6 < this.W0; i6++) {
            e eVar = this.V0[i6];
            if (i6 > 0) {
                str = str + ", ";
            }
            str = str + eVar.v();
        }
        return str + "}";
    }

    public boolean x1() {
        int i6;
        int i7;
        int i8;
        boolean z5 = true;
        int i9 = 0;
        while (true) {
            i6 = this.W0;
            if (i9 >= i6) {
                break;
            }
            e eVar = this.V0[i9];
            if ((this.Y0 || eVar.h()) && ((((i7 = this.X0) == 0 || i7 == 1) && !eVar.p0()) || (((i8 = this.X0) == 2 || i8 == 3) && !eVar.q0()))) {
                z5 = false;
            }
            i9++;
        }
        if (!z5 || i6 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z6 = false;
        for (int i10 = 0; i10 < this.W0; i10++) {
            e eVar2 = this.V0[i10];
            if (this.Y0 || eVar2.h()) {
                if (!z6) {
                    int i11 = this.X0;
                    if (i11 == 0) {
                        iMax = eVar2.q(d.b.LEFT).e();
                    } else if (i11 == 1) {
                        iMax = eVar2.q(d.b.RIGHT).e();
                    } else if (i11 == 2) {
                        iMax = eVar2.q(d.b.TOP).e();
                    } else if (i11 == 3) {
                        iMax = eVar2.q(d.b.BOTTOM).e();
                    }
                    z6 = true;
                }
                int i12 = this.X0;
                if (i12 == 0) {
                    iMax = Math.min(iMax, eVar2.q(d.b.LEFT).e());
                } else if (i12 == 1) {
                    iMax = Math.max(iMax, eVar2.q(d.b.RIGHT).e());
                } else if (i12 == 2) {
                    iMax = Math.min(iMax, eVar2.q(d.b.TOP).e());
                } else if (i12 == 3) {
                    iMax = Math.max(iMax, eVar2.q(d.b.BOTTOM).e());
                }
            }
        }
        int i13 = iMax + this.Z0;
        int i14 = this.X0;
        if (i14 == 0 || i14 == 1) {
            J0(i13, i13);
        } else {
            M0(i13, i13);
        }
        this.f10936a1 = true;
        return true;
    }

    public boolean y1() {
        return this.Y0;
    }

    public int z1() {
        return this.X0;
    }
}
