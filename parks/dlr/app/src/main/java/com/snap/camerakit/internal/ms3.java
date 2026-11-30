package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ms3 extends ln {
    public final HashMap g = new HashMap();
    public Handler h;
    public il4 i;

    @Override // com.snap.camerakit.internal.ln
    public final void b() {
        for (ti3 ti3Var : this.g.values()) {
            ti3Var.a.c(ti3Var.b);
        }
    }

    @Override // com.snap.camerakit.internal.ln
    public final void h() {
        for (ti3 ti3Var : this.g.values()) {
            ti3Var.a.i(ti3Var.b);
        }
    }

    @Override // com.snap.camerakit.internal.ln
    public void m() {
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            ((ti3) it.next()).a.m();
        }
    }

    @Override // com.snap.camerakit.internal.ln
    public void n() {
        for (ti3 ti3Var : this.g.values()) {
            ti3Var.a.k(ti3Var.b);
            ti3Var.a.d(ti3Var.c);
            ti3Var.a.g(ti3Var.c);
        }
        this.g.clear();
    }

    public abstract i6 o(i6 i6Var);

    public final void p(ln lnVar) {
        final Object obj = null;
        if (this.g.containsKey(null)) {
            throw new IllegalArgumentException();
        }
        kg kgVar = new kg() { // from class: com.snap.camerakit.internal.ls3
            @Override // com.snap.camerakit.internal.kg
            public final void a(ln lnVar2, ps2 ps2Var) {
                this.a.q(obj, lnVar2, ps2Var);
            }
        };
        s73 s73Var = new s73(this);
        this.g.put(null, new ti3(lnVar, kgVar, s73Var));
        Handler handler = this.h;
        handler.getClass();
        lnVar.getClass();
        m10 m10Var = lnVar.c;
        m10Var.getClass();
        m10Var.c.add(new zq(handler, s73Var));
        Handler handler2 = this.h;
        handler2.getClass();
        h75 h75Var = lnVar.d;
        h75Var.getClass();
        h75Var.c.add(new gx4(handler2, s73Var));
        il4 il4Var = this.i;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = lnVar.e;
        if (looper != null && looper != looperMyLooper) {
            throw new IllegalArgumentException();
        }
        ps2 ps2Var = lnVar.f;
        lnVar.a.add(kgVar);
        if (lnVar.e == null) {
            lnVar.e = looperMyLooper;
            lnVar.b.add(kgVar);
            lnVar.f(il4Var);
        } else if (ps2Var != null) {
            lnVar.i(kgVar);
            kgVar.a(lnVar, ps2Var);
        }
        if (this.b.isEmpty()) {
            lnVar.c(kgVar);
        }
    }

    public final /* synthetic */ void q(Object obj, ln lnVar, ps2 ps2Var) {
        r(obj, ps2Var);
    }

    public abstract void r(Object obj, ps2 ps2Var);
}
