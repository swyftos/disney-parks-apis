package X;

/* JADX INFO: compiled from: Barrier.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a extends i {

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private int f12816N0 = 0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private boolean f12817O0 = true;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f12818P0 = 0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    boolean f12819Q0 = false;

    @Override // X.e
    public void g(U.d dVar, boolean z10) {
        d[] dVarArr;
        boolean z11;
        int i10;
        int i11;
        int i12;
        d[] dVarArr2 = this.f12895W;
        dVarArr2[0] = this.f12887O;
        dVarArr2[2] = this.f12888P;
        dVarArr2[1] = this.f12889Q;
        dVarArr2[3] = this.f12890R;
        int i13 = 0;
        while (true) {
            dVarArr = this.f12895W;
            if (i13 >= dVarArr.length) {
                break;
            }
            d dVar2 = dVarArr[i13];
            dVar2.f12850i = dVar.q(dVar2);
            i13++;
        }
        int i14 = this.f12816N0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        d dVar3 = dVarArr[i14];
        if (!this.f12819Q0) {
            q1();
        }
        if (this.f12819Q0) {
            this.f12819Q0 = false;
            int i15 = this.f12816N0;
            if (i15 == 0 || i15 == 1) {
                dVar.f(this.f12887O.f12850i, this.f12910f0);
                dVar.f(this.f12889Q.f12850i, this.f12910f0);
                return;
            } else {
                if (i15 == 2 || i15 == 3) {
                    dVar.f(this.f12888P.f12850i, this.f12912g0);
                    dVar.f(this.f12890R.f12850i, this.f12912g0);
                    return;
                }
                return;
            }
        }
        int i16 = 0;
        while (true) {
            if (i16 >= this.f12998M0) {
                z11 = false;
                break;
            }
            e eVar = this.f12997L0[i16];
            if ((this.f12817O0 || eVar.h()) && ((((i11 = this.f12816N0) == 0 || i11 == 1) && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.f12887O.f12847f != null && eVar.f12889Q.f12847f != null) || (((i12 = this.f12816N0) == 2 || i12 == 3) && eVar.R() == e.b.MATCH_CONSTRAINT && eVar.f12888P.f12847f != null && eVar.f12890R.f12847f != null))) {
                z11 = true;
                break;
            }
            i16++;
        }
        boolean z12 = this.f12887O.k() || this.f12889Q.k();
        boolean z13 = this.f12888P.k() || this.f12890R.k();
        int i17 = !(!z11 && (((i10 = this.f12816N0) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        for (int i18 = 0; i18 < this.f12998M0; i18++) {
            e eVar2 = this.f12997L0[i18];
            if (this.f12817O0 || eVar2.h()) {
                U.i iVarQ = dVar.q(eVar2.f12895W[this.f12816N0]);
                d[] dVarArr3 = eVar2.f12895W;
                int i19 = this.f12816N0;
                d dVar4 = dVarArr3[i19];
                dVar4.f12850i = iVarQ;
                d dVar5 = dVar4.f12847f;
                int i20 = (dVar5 == null || dVar5.f12845d != this) ? 0 : dVar4.f12848g;
                if (i19 == 0 || i19 == 2) {
                    dVar.i(dVar3.f12850i, iVarQ, this.f12818P0 - i20, z11);
                } else {
                    dVar.g(dVar3.f12850i, iVarQ, this.f12818P0 + i20, z11);
                }
                dVar.e(dVar3.f12850i, iVarQ, this.f12818P0 + i20, i17);
            }
        }
        int i21 = this.f12816N0;
        if (i21 == 0) {
            dVar.e(this.f12889Q.f12850i, this.f12887O.f12850i, 0, 8);
            dVar.e(this.f12887O.f12850i, this.f12900a0.f12889Q.f12850i, 0, 4);
            dVar.e(this.f12887O.f12850i, this.f12900a0.f12887O.f12850i, 0, 0);
            return;
        }
        if (i21 == 1) {
            dVar.e(this.f12887O.f12850i, this.f12889Q.f12850i, 0, 8);
            dVar.e(this.f12887O.f12850i, this.f12900a0.f12887O.f12850i, 0, 4);
            dVar.e(this.f12887O.f12850i, this.f12900a0.f12889Q.f12850i, 0, 0);
        } else if (i21 == 2) {
            dVar.e(this.f12890R.f12850i, this.f12888P.f12850i, 0, 8);
            dVar.e(this.f12888P.f12850i, this.f12900a0.f12890R.f12850i, 0, 4);
            dVar.e(this.f12888P.f12850i, this.f12900a0.f12888P.f12850i, 0, 0);
        } else if (i21 == 3) {
            dVar.e(this.f12888P.f12850i, this.f12890R.f12850i, 0, 8);
            dVar.e(this.f12888P.f12850i, this.f12900a0.f12888P.f12850i, 0, 4);
            dVar.e(this.f12888P.f12850i, this.f12900a0.f12890R.f12850i, 0, 0);
        }
    }

    @Override // X.e
    public boolean h() {
        return true;
    }

    @Override // X.e
    public boolean l0() {
        return this.f12819Q0;
    }

    @Override // X.e
    public boolean m0() {
        return this.f12819Q0;
    }

    public boolean q1() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.f12998M0;
            if (i13 >= i10) {
                break;
            }
            e eVar = this.f12997L0[i13];
            if ((this.f12817O0 || eVar.h()) && ((((i11 = this.f12816N0) == 0 || i11 == 1) && !eVar.l0()) || (((i12 = this.f12816N0) == 2 || i12 == 3) && !eVar.m0()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.f12998M0; i14++) {
            e eVar2 = this.f12997L0[i14];
            if (this.f12817O0 || eVar2.h()) {
                if (!z11) {
                    int i15 = this.f12816N0;
                    if (i15 == 0) {
                        iMax = eVar2.m(d.b.LEFT).d();
                    } else if (i15 == 1) {
                        iMax = eVar2.m(d.b.RIGHT).d();
                    } else if (i15 == 2) {
                        iMax = eVar2.m(d.b.TOP).d();
                    } else if (i15 == 3) {
                        iMax = eVar2.m(d.b.BOTTOM).d();
                    }
                    z11 = true;
                }
                int i16 = this.f12816N0;
                if (i16 == 0) {
                    iMax = Math.min(iMax, eVar2.m(d.b.LEFT).d());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, eVar2.m(d.b.RIGHT).d());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, eVar2.m(d.b.TOP).d());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, eVar2.m(d.b.BOTTOM).d());
                }
            }
        }
        int i17 = iMax + this.f12818P0;
        int i18 = this.f12816N0;
        if (i18 == 0 || i18 == 1) {
            C0(i17, i17);
        } else {
            F0(i17, i17);
        }
        this.f12819Q0 = true;
        return true;
    }

    public boolean r1() {
        return this.f12817O0;
    }

    public int s1() {
        return this.f12816N0;
    }

    public int t1() {
        return this.f12818P0;
    }

    @Override // X.e
    public String toString() {
        String str = "[Barrier] " + r() + " {";
        for (int i10 = 0; i10 < this.f12998M0; i10++) {
            e eVar = this.f12997L0[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + eVar.r();
        }
        return str + "}";
    }

    public int u1() {
        int i10 = this.f12816N0;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    protected void v1() {
        for (int i10 = 0; i10 < this.f12998M0; i10++) {
            e eVar = this.f12997L0[i10];
            if (this.f12817O0 || eVar.h()) {
                int i11 = this.f12816N0;
                if (i11 == 0 || i11 == 1) {
                    eVar.P0(0, true);
                } else if (i11 == 2 || i11 == 3) {
                    eVar.P0(1, true);
                }
            }
        }
    }

    public void w1(boolean z10) {
        this.f12817O0 = z10;
    }

    public void x1(int i10) {
        this.f12816N0 = i10;
    }

    public void y1(int i10) {
        this.f12818P0 = i10;
    }
}
