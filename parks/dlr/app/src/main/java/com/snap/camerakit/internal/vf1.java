package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vf1 implements nb0, gh5 {
    public final xz1 a;
    public m10 b;
    public h75 c;
    public final /* synthetic */ aa2 d;

    public vf1(aa2 aa2Var, xz1 xz1Var) {
        this.d = aa2Var;
        this.b = aa2Var.e;
        this.c = aa2Var.f;
        this.a = xz1Var;
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void E(int i, i6 i6Var, k55 k55Var) {
        if (a(i, i6Var)) {
            this.b.e(k55Var);
        }
    }

    public final boolean a(int i, i6 i6Var) {
        i6 i6VarB = null;
        if (i6Var != null) {
            xz1 xz1Var = this.a;
            for (int i2 = 0; i2 < xz1Var.c.size(); i2++) {
                if (((i6) xz1Var.c.get(i2)).d == i6Var.d) {
                    i6VarB = i6Var.b(xh3.p(xz1Var.b, i6Var.a));
                    break;
                }
            }
            if (i6VarB == null) {
                return false;
            }
        }
        int i3 = i + this.a.d;
        m10 m10Var = this.b;
        if (m10Var.a != i3 || !up3.p(m10Var.b, i6VarB)) {
            this.b = new m10(this.d.e.c, i3, i6VarB);
        }
        h75 h75Var = this.c;
        if (h75Var.a == i3 && up3.p(h75Var.b, i6VarB)) {
            return true;
        }
        this.c = new h75(this.d.f.c, i3, i6VarB);
        return true;
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void o(int i, i6 i6Var, t66 t66Var, k55 k55Var) {
        if (a(i, i6Var)) {
            this.b.f(t66Var, k55Var);
        }
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void p(int i, i6 i6Var, t66 t66Var, k55 k55Var) {
        if (a(i, i6Var)) {
            this.b.k(t66Var, k55Var);
        }
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void q(int i, i6 i6Var, t66 t66Var, k55 k55Var) {
        if (a(i, i6Var)) {
            this.b.i(t66Var, k55Var);
        }
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void y(int i, i6 i6Var, t66 t66Var, k55 k55Var, IOException iOException, boolean z) {
        if (a(i, i6Var)) {
            this.b.g(t66Var, k55Var, iOException, z);
        }
    }
}
