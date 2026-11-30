package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s73 implements nb0, gh5 {
    public m10 a;
    public h75 b;
    public final /* synthetic */ ms3 c;

    public s73(ms3 ms3Var) {
        this.c = ms3Var;
        this.a = new m10(ms3Var.c.c, 0, null);
        this.b = new h75(ms3Var.d.c, 0, null);
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void E(int i, i6 i6Var, k55 k55Var) {
        if (b(i, i6Var)) {
            this.a.e(a(k55Var));
        }
    }

    public final k55 a(k55 k55Var) {
        long j = k55Var.c;
        long j2 = k55Var.d;
        return (j == j && j2 == j2) ? k55Var : new k55(k55Var.a, k55Var.b, j, j2);
    }

    public final boolean b(int i, i6 i6Var) {
        i6 i6VarO;
        if (i6Var != null) {
            i6VarO = this.c.o(i6Var);
            if (i6VarO == null) {
                return false;
            }
        } else {
            i6VarO = null;
        }
        m10 m10Var = this.a;
        if (m10Var.a != i || !up3.p(m10Var.b, i6VarO)) {
            this.a = new m10(this.c.c.c, i, i6VarO);
        }
        h75 h75Var = this.b;
        if (h75Var.a == i && up3.p(h75Var.b, i6VarO)) {
            return true;
        }
        this.b = new h75(this.c.d.c, i, i6VarO);
        return true;
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void o(int i, i6 i6Var, t66 t66Var, k55 k55Var) {
        if (b(i, i6Var)) {
            this.a.f(t66Var, a(k55Var));
        }
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void p(int i, i6 i6Var, t66 t66Var, k55 k55Var) {
        if (b(i, i6Var)) {
            this.a.k(t66Var, a(k55Var));
        }
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void q(int i, i6 i6Var, t66 t66Var, k55 k55Var) {
        if (b(i, i6Var)) {
            this.a.i(t66Var, a(k55Var));
        }
    }

    @Override // com.snap.camerakit.internal.nb0
    public final void y(int i, i6 i6Var, t66 t66Var, k55 k55Var, IOException iOException, boolean z) {
        if (b(i, i6Var)) {
            this.a.g(t66Var, a(k55Var), iOException, z);
        }
    }
}
