package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aa2 {
    public final ns5 d;
    public final m10 e;
    public final h75 f;
    public final HashMap g;
    public final HashSet h;
    public boolean j;
    public il4 k;
    public lg4 i = new ht3(new Random());
    public final IdentityHashMap b = new IdentityHashMap();
    public final HashMap c = new HashMap();
    public final ArrayList a = new ArrayList();

    public aa2(ns5 ns5Var, rf4 rf4Var, Handler handler) {
        this.d = ns5Var;
        m10 m10Var = new m10();
        this.e = m10Var;
        h75 h75Var = new h75();
        this.f = h75Var;
        this.g = new HashMap();
        this.h = new HashSet();
        if (rf4Var != null) {
            m10Var.c.add(new zq(handler, rf4Var));
            h75Var.c.add(new gx4(handler, rf4Var));
        }
    }

    public final ps2 a() {
        if (this.a.isEmpty()) {
            return ps2.a;
        }
        int iL = 0;
        for (int i = 0; i < this.a.size(); i++) {
            xz1 xz1Var = (xz1) this.a.get(i);
            xz1Var.d = iL;
            iL += xz1Var.a.n.b.l();
        }
        return new hx5(this.a, this.i);
    }

    public final ps2 b(int i, ArrayList arrayList, lg4 lg4Var) {
        if (!arrayList.isEmpty()) {
            this.i = lg4Var;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                xz1 xz1Var = (xz1) arrayList.get(i2 - i);
                if (i2 > 0) {
                    xz1 xz1Var2 = (xz1) this.a.get(i2 - 1);
                    xz1Var.d = xz1Var2.a.n.b.l() + xz1Var2.d;
                    xz1Var.e = false;
                    xz1Var.c.clear();
                } else {
                    xz1Var.d = 0;
                    xz1Var.e = false;
                    xz1Var.c.clear();
                }
                int iL = xz1Var.a.n.b.l();
                for (int i3 = i2; i3 < this.a.size(); i3++) {
                    ((xz1) this.a.get(i3)).d += iL;
                }
                this.a.add(i2, xz1Var);
                this.c.put(xz1Var.b, xz1Var);
                if (this.j) {
                    e(xz1Var);
                    if (this.b.isEmpty()) {
                        this.h.add(xz1Var);
                    } else {
                        yp1 yp1Var = (yp1) this.g.get(xz1Var);
                        if (yp1Var != null) {
                            yp1Var.a.c(yp1Var.b);
                        }
                    }
                }
            }
        }
        return a();
    }

    public final void c(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            xz1 xz1Var = (xz1) this.a.remove(i3);
            this.c.remove(xz1Var.b);
            int i4 = -xz1Var.a.n.b.l();
            for (int i5 = i3; i5 < this.a.size(); i5++) {
                ((xz1) this.a.get(i5)).d += i4;
            }
            xz1Var.e = true;
            if (this.j && xz1Var.c.isEmpty()) {
                yp1 yp1Var = (yp1) this.g.remove(xz1Var);
                yp1Var.getClass();
                yp1Var.a.k(yp1Var.b);
                yp1Var.a.d(yp1Var.c);
                yp1Var.a.g(yp1Var.c);
                this.h.remove(xz1Var);
            }
        }
    }

    public final void d(ln lnVar, ps2 ps2Var) {
        this.d.h.a.sendEmptyMessage(22);
    }

    public final void e(xz1 xz1Var) {
        ln lnVar = xz1Var.a;
        kg kgVar = new kg() { // from class: com.snap.camerakit.internal.z92
            @Override // com.snap.camerakit.internal.kg
            public final void a(ln lnVar2, ps2 ps2Var) {
                this.a.d(lnVar2, ps2Var);
            }
        };
        vf1 vf1Var = new vf1(this, xz1Var);
        this.g.put(xz1Var, new yp1(lnVar, kgVar, vf1Var));
        Handler handlerG = up3.g();
        lnVar.getClass();
        m10 m10Var = lnVar.c;
        m10Var.getClass();
        m10Var.c.add(new zq(handlerG, vf1Var));
        Handler handlerG2 = up3.g();
        h75 h75Var = lnVar.d;
        h75Var.getClass();
        h75Var.c.add(new gx4(handlerG2, vf1Var));
        il4 il4Var = this.k;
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
    }
}
