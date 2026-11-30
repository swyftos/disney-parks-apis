package com.snap.camerakit.internal;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ln {
    public final ArrayList a = new ArrayList(1);
    public final HashSet b = new HashSet(1);
    public final m10 c = new m10();
    public final h75 d = new h75();
    public Looper e;
    public ps2 f;

    public abstract kz1 a(i6 i6Var, si3 si3Var, long j);

    public void b() {
    }

    public final void c(kg kgVar) {
        boolean zIsEmpty = this.b.isEmpty();
        this.b.remove(kgVar);
        if (zIsEmpty || !this.b.isEmpty()) {
            return;
        }
        b();
    }

    public final void d(nb0 nb0Var) {
        m10 m10Var = this.c;
        for (zq zqVar : m10Var.c) {
            if (zqVar.b == nb0Var) {
                m10Var.c.remove(zqVar);
            }
        }
    }

    public abstract void e(kz1 kz1Var);

    public abstract void f(il4 il4Var);

    public final void g(gh5 gh5Var) {
        h75 h75Var = this.d;
        for (gx4 gx4Var : h75Var.c) {
            if (gx4Var.a == gh5Var) {
                h75Var.c.remove(gx4Var);
            }
        }
    }

    public void h() {
    }

    public final void i(kg kgVar) {
        this.e.getClass();
        boolean zIsEmpty = this.b.isEmpty();
        this.b.add(kgVar);
        if (zIsEmpty) {
            h();
        }
    }

    public ps2 j() {
        return null;
    }

    public final void k(kg kgVar) {
        this.a.remove(kgVar);
        if (!this.a.isEmpty()) {
            c(kgVar);
            return;
        }
        this.e = null;
        this.f = null;
        this.b.clear();
        n();
    }

    public abstract jv4 l();

    public abstract void m();

    public abstract void n();
}
