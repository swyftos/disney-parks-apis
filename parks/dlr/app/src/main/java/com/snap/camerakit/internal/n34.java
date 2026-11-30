package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n34 {
    public final dy1 a;
    public u43 b;
    public wf c;
    public i6 d;
    public i6 e;
    public i6 f;

    public n34(dy1 dy1Var) {
        this.a = dy1Var;
        mk2 mk2Var = u43.b;
        this.b = if5.e;
        this.c = wf.g;
    }

    public static i6 a(zx zxVar, u43 u43Var, i6 i6Var, dy1 dy1Var) {
        ps2 ps2VarH = zxVar.h();
        int iF = zxVar.f();
        Object objK = ps2VarH.o() ? null : ps2VarH.k(iF);
        int iB = (zxVar.k() || ps2VarH.o()) ? -1 : ps2VarH.h(iF, dy1Var, false).b(up3.e(zxVar.g()) - dy1Var.e);
        for (int i = 0; i < u43Var.size(); i++) {
            i6 i6Var2 = (i6) u43Var.get(i);
            if (d(i6Var2, objK, zxVar.k(), zxVar.c(), zxVar.d(), iB)) {
                return i6Var2;
            }
        }
        if (u43Var.isEmpty() && i6Var != null && d(i6Var, objK, zxVar.k(), zxVar.c(), zxVar.d(), iB)) {
            return i6Var;
        }
        return null;
    }

    public static boolean d(i6 i6Var, Object obj, boolean z, int i, int i2, int i3) {
        if (!i6Var.a.equals(obj)) {
            return false;
        }
        if (z && i6Var.b == i && i6Var.c == i2) {
            return true;
        }
        return !z && i6Var.b == -1 && i6Var.e == i3;
    }

    public final void b(ps2 ps2Var) {
        we3 we3Var = new we3(4);
        if (this.b.isEmpty()) {
            c(we3Var, this.e, ps2Var);
            if (!ur3.a(this.f, this.e)) {
                c(we3Var, this.f, ps2Var);
            }
            if (!ur3.a(this.d, this.e) && !ur3.a(this.d, this.f)) {
                c(we3Var, this.d, ps2Var);
            }
        } else {
            for (int i = 0; i < this.b.size(); i++) {
                c(we3Var, (i6) this.b.get(i), ps2Var);
            }
            if (!this.b.contains(this.d)) {
                c(we3Var, this.d, ps2Var);
            }
        }
        this.c = we3Var.a();
    }

    public final void c(we3 we3Var, i6 i6Var, ps2 ps2Var) {
        if (i6Var == null) {
            return;
        }
        if (ps2Var.d(i6Var.a) != -1) {
            we3Var.b(i6Var, ps2Var);
            return;
        }
        ps2 ps2Var2 = (ps2) this.c.get(i6Var);
        if (ps2Var2 != null) {
            we3Var.b(i6Var, ps2Var2);
        }
    }
}
