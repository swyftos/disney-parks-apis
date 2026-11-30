package com.snap.camerakit.internal;

import android.net.Uri;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c45 extends ln {
    public final jv4 g;
    public final py3 h;
    public final il3 i;
    public final hs2 j;
    public final ya6 k;
    public final oa l;
    public final int m;
    public boolean n;
    public long o;
    public boolean p;
    public boolean q;
    public il4 r;

    public c45(jv4 jv4Var, il3 il3Var, hs2 hs2Var, ya6 ya6Var, oa oaVar, int i) {
        py3 py3Var = jv4Var.b;
        py3Var.getClass();
        this.h = py3Var;
        this.g = jv4Var;
        this.i = il3Var;
        this.j = hs2Var;
        this.k = ya6Var;
        this.l = oaVar;
        this.m = i;
        this.n = true;
        this.o = -9223372036854775807L;
    }

    @Override // com.snap.camerakit.internal.ln
    public final kz1 a(i6 i6Var, si3 si3Var, long j) {
        dv3 dv3VarA = this.i.a();
        il4 il4Var = this.r;
        if (il4Var != null) {
            dv3VarA.c(il4Var);
        }
        Uri uri = this.h.a;
        ve veVarA = this.j.a();
        ya6 ya6Var = this.k;
        h75 h75Var = new h75(this.d.c, 0, i6Var);
        oa oaVar = this.l;
        m10 m10Var = new m10(this.c.c, 0, i6Var);
        this.h.getClass();
        return new a84(uri, dv3VarA, veVarA, ya6Var, h75Var, oaVar, m10Var, this, si3Var, this.m);
    }

    @Override // com.snap.camerakit.internal.ln
    public final void e(kz1 kz1Var) {
        a84 a84Var = (a84) kz1Var;
        if (a84Var.u) {
            for (m63 m63Var : a84Var.r) {
                m63Var.f();
                if (m63Var.i != null) {
                    m63Var.i = null;
                    m63Var.h = null;
                }
            }
        }
        o80 o80Var = a84Var.j;
        jd jdVar = o80Var.b;
        if (jdVar != null) {
            jdVar.a(true);
        }
        o80Var.a.execute(new pn(a84Var));
        o80Var.a.shutdown();
        a84Var.o.removeCallbacksAndMessages(null);
        a84Var.p = null;
        a84Var.K = true;
    }

    @Override // com.snap.camerakit.internal.ln
    public final void f(il4 il4Var) {
        this.r = il4Var;
        this.k.getClass();
        mg0 mg0Var = new mg0(this.o, this.p, this.q, this.g);
        ps2 ek4Var = mg0Var;
        if (this.n) {
            ek4Var = new ek4(mg0Var);
        }
        this.f = ek4Var;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((kg) it.next()).a(this, ek4Var);
        }
    }

    @Override // com.snap.camerakit.internal.ln
    public final jv4 l() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.ln
    public final void m() {
    }

    @Override // com.snap.camerakit.internal.ln
    public final void n() {
        this.k.getClass();
    }
}
