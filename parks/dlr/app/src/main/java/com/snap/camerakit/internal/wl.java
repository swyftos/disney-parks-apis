package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wl implements d03 {
    public final om2 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final yd1 e;
    public final yd1 f;
    public final pm0 g;
    public final pm0 h;
    public final jb i;
    public final yd1 j;
    public final yd1 k;
    public final pm0 l;
    public final yd1 m;

    public wl(om2 om2Var, bd4 bd4Var, d83 d83Var, p05 p05Var, gl glVar, LensesComponent.Carousel.Configuration configuration) {
        this.a = om2Var;
        z02 z02Var = new z02(new wq5(new s1(om2Var)));
        this.b = z02Var;
        z02 z02Var2 = new z02(ma6.a);
        this.c = z02Var2;
        this.d = new z02(new w06(z02Var2));
        z02 z02Var3 = new z02(lc0.a);
        this.e = z02Var3;
        this.f = new z02(new o20(z02Var3));
        pm0 pm0VarA = pm0.a(bd4Var);
        this.g = pm0VarA;
        pm0 pm0VarA2 = pm0.a(configuration);
        this.h = pm0VarA2;
        jb jbVar = new jb(om2Var);
        this.i = jbVar;
        z02 z02Var4 = new z02(new ih(pm0VarA, z02Var3, pm0VarA2, jbVar));
        this.j = z02Var4;
        z02 z02Var5 = new z02(new wr(pm0.a(d83Var)));
        this.k = z02Var5;
        pm0 pm0VarA3 = pm0.a(p05Var);
        this.l = pm0VarA3;
        this.m = new z02(new yg5(z02Var4, z02Var, pm0VarA2, z02Var5, pm0VarA3, pm0.a(glVar), z02Var2, jbVar));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return bd4.K(new f72() { // from class: com.snap.camerakit.internal.vl
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return wl.a(this.a);
            }
        }).R(new a5(new l2("observe"), ((wg0) this.a.a).w().a).f);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }

    public static final qo2 a(wl wlVar) {
        vc0.j(wlVar, "this$0");
        bd4 bd4Var = (bd4) ((lx1) wlVar.b.get()).c.getValue();
        vc0.j(bd4Var, "<this>");
        return bd4.x(bd4Var.v0(ep2.a), ((d03) wlVar.m.get()).a()).f0();
    }
}
