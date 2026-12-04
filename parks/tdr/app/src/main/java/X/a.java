package X;

/* JADX INFO: compiled from: Barrier.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a extends i {

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private int f4734N0 = 0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private boolean f4735O0 = true;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f4736P0 = 0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    boolean f4737Q0 = false;

    @Override // X.e
    public void g(U.d dVar, boolean z4) {
        d[] dVarArr;
        boolean z5;
        int i5;
        int i6;
        int i7;
        d[] dVarArr2 = this.f4813W;
        dVarArr2[0] = this.f4805O;
        dVarArr2[2] = this.f4806P;
        dVarArr2[1] = this.f4807Q;
        dVarArr2[3] = this.f4808R;
        int i8 = 0;
        while (true) {
            dVarArr = this.f4813W;
            if (i8 >= dVarArr.length) {
                break;
            }
            d dVar2 = dVarArr[i8];
            dVar2.f4768i = dVar.q(dVar2);
            i8++;
        }
        int i9 = this.f4734N0;
        if (i9 < 0 || i9 >= 4) {
            return;
        }
        d dVar3 = dVarArr[i9];
        if (!this.f4737Q0) {
            q1();
        }
        if (this.f4737Q0) {
            this.f4737Q0 = false;
            int i10 = this.f4734N0;
            if (i10 == 0 || i10 == 1) {
                dVar.f(this.f4805O.f4768i, this.f4828f0);
                dVar.f(this.f4807Q.f4768i, this.f4828f0);
                return;
            } else {
                if (i10 == 2 || i10 == 3) {
                    dVar.f(this.f4806P.f4768i, this.f4830g0);
                    dVar.f(this.f4808R.f4768i, this.f4830g0);
                    return;
                }
                return;
            }
        }
        int i11 = 0;
        while (true) {
            if (i11 >= this.f4916M0) {
                z5 = false;
                break;
            }
            e eVar = this.f4915L0[i11];
            if ((this.f4735O0 || eVar.h()) && ((((i6 = this.f4734N0) == 0 || i6 == 1) && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.f4805O.f4765f != null && eVar.f4807Q.f4765f != null) || (((i7 = this.f4734N0) == 2 || i7 == 3) && eVar.R() == e.b.MATCH_CONSTRAINT && eVar.f4806P.f4765f != null && eVar.f4808R.f4765f != null))) {
                z5 = true;
                break;
            }
            i11++;
        }
        boolean z6 = this.f4805O.k() || this.f4807Q.k();
        boolean z7 = this.f4806P.k() || this.f4808R.k();
        int i12 = !(!z5 && (((i5 = this.f4734N0) == 0 && z6) || ((i5 == 2 && z7) || ((i5 == 1 && z6) || (i5 == 3 && z7))))) ? 4 : 5;
        for (int i13 = 0; i13 < this.f4916M0; i13++) {
            e eVar2 = this.f4915L0[i13];
            if (this.f4735O0 || eVar2.h()) {
                U.i iVarQ = dVar.q(eVar2.f4813W[this.f4734N0]);
                d[] dVarArr3 = eVar2.f4813W;
                int i14 = this.f4734N0;
                d dVar4 = dVarArr3[i14];
                dVar4.f4768i = iVarQ;
                d dVar5 = dVar4.f4765f;
                int i15 = (dVar5 == null || dVar5.f4763d != this) ? 0 : dVar4.f4766g;
                if (i14 == 0 || i14 == 2) {
                    dVar.i(dVar3.f4768i, iVarQ, this.f4736P0 - i15, z5);
                } else {
                    dVar.g(dVar3.f4768i, iVarQ, this.f4736P0 + i15, z5);
                }
                dVar.e(dVar3.f4768i, iVarQ, this.f4736P0 + i15, i12);
            }
        }
        int i16 = this.f4734N0;
        if (i16 == 0) {
            dVar.e(this.f4807Q.f4768i, this.f4805O.f4768i, 0, 8);
            dVar.e(this.f4805O.f4768i, this.f4818a0.f4807Q.f4768i, 0, 4);
            dVar.e(this.f4805O.f4768i, this.f4818a0.f4805O.f4768i, 0, 0);
            return;
        }
        if (i16 == 1) {
            dVar.e(this.f4805O.f4768i, this.f4807Q.f4768i, 0, 8);
            dVar.e(this.f4805O.f4768i, this.f4818a0.f4805O.f4768i, 0, 4);
            dVar.e(this.f4805O.f4768i, this.f4818a0.f4807Q.f4768i, 0, 0);
        } else if (i16 == 2) {
            dVar.e(this.f4808R.f4768i, this.f4806P.f4768i, 0, 8);
            dVar.e(this.f4806P.f4768i, this.f4818a0.f4808R.f4768i, 0, 4);
            dVar.e(this.f4806P.f4768i, this.f4818a0.f4806P.f4768i, 0, 0);
        } else if (i16 == 3) {
            dVar.e(this.f4806P.f4768i, this.f4808R.f4768i, 0, 8);
            dVar.e(this.f4806P.f4768i, this.f4818a0.f4806P.f4768i, 0, 4);
            dVar.e(this.f4806P.f4768i, this.f4818a0.f4808R.f4768i, 0, 0);
        }
    }

    @Override // X.e
    public boolean h() {
        return true;
    }

    @Override // X.e
    public boolean l0() {
        return this.f4737Q0;
    }

    @Override // X.e
    public boolean m0() {
        return this.f4737Q0;
    }

    public boolean q1() {
        int i5;
        int i6;
        int i7;
        boolean z4 = true;
        int i8 = 0;
        while (true) {
            i5 = this.f4916M0;
            if (i8 >= i5) {
                break;
            }
            e eVar = this.f4915L0[i8];
            if ((this.f4735O0 || eVar.h()) && ((((i6 = this.f4734N0) == 0 || i6 == 1) && !eVar.l0()) || (((i7 = this.f4734N0) == 2 || i7 == 3) && !eVar.m0()))) {
                z4 = false;
            }
            i8++;
        }
        if (!z4 || i5 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z5 = false;
        for (int i9 = 0; i9 < this.f4916M0; i9++) {
            e eVar2 = this.f4915L0[i9];
            if (this.f4735O0 || eVar2.h()) {
                if (!z5) {
                    int i10 = this.f4734N0;
                    if (i10 == 0) {
                        iMax = eVar2.m(d.b.LEFT).d();
                    } else if (i10 == 1) {
                        iMax = eVar2.m(d.b.RIGHT).d();
                    } else if (i10 == 2) {
                        iMax = eVar2.m(d.b.TOP).d();
                    } else if (i10 == 3) {
                        iMax = eVar2.m(d.b.BOTTOM).d();
                    }
                    z5 = true;
                }
                int i11 = this.f4734N0;
                if (i11 == 0) {
                    iMax = Math.min(iMax, eVar2.m(d.b.LEFT).d());
                } else if (i11 == 1) {
                    iMax = Math.max(iMax, eVar2.m(d.b.RIGHT).d());
                } else if (i11 == 2) {
                    iMax = Math.min(iMax, eVar2.m(d.b.TOP).d());
                } else if (i11 == 3) {
                    iMax = Math.max(iMax, eVar2.m(d.b.BOTTOM).d());
                }
            }
        }
        int i12 = iMax + this.f4736P0;
        int i13 = this.f4734N0;
        if (i13 == 0 || i13 == 1) {
            C0(i12, i12);
        } else {
            F0(i12, i12);
        }
        this.f4737Q0 = true;
        return true;
    }

    public boolean r1() {
        return this.f4735O0;
    }

    public int s1() {
        return this.f4734N0;
    }

    public int t1() {
        return this.f4736P0;
    }

    @Override // X.e
    public String toString() {
        String str = "[Barrier] " + r() + " {";
        for (int i5 = 0; i5 < this.f4916M0; i5++) {
            e eVar = this.f4915L0[i5];
            if (i5 > 0) {
                str = str + ", ";
            }
            str = str + eVar.r();
        }
        return str + "}";
    }

    public int u1() {
        int i5 = this.f4734N0;
        if (i5 == 0 || i5 == 1) {
            return 0;
        }
        return (i5 == 2 || i5 == 3) ? 1 : -1;
    }

    protected void v1() {
        for (int i5 = 0; i5 < this.f4916M0; i5++) {
            e eVar = this.f4915L0[i5];
            if (this.f4735O0 || eVar.h()) {
                int i6 = this.f4734N0;
                if (i6 == 0 || i6 == 1) {
                    eVar.P0(0, true);
                } else if (i6 == 2 || i6 == 3) {
                    eVar.P0(1, true);
                }
            }
        }
    }

    public void w1(boolean z4) {
        this.f4735O0 = z4;
    }

    public void x1(int i5) {
        this.f4734N0 = i5;
    }

    public void y1(int i5) {
        this.f4736P0 = i5;
    }
}
