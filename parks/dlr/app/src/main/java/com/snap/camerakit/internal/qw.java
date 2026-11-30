package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qw implements d03 {
    public final /* synthetic */ y60 a;
    public final /* synthetic */ lx1 b;
    public final /* synthetic */ fk1 c;
    public final /* synthetic */ wl d;
    public final /* synthetic */ bd4 e;

    public qw(y60 y60Var, lx1 lx1Var, fk1 fk1Var, wl wlVar, bd4 bd4Var) {
        this.a = y60Var;
        this.b = lx1Var;
        this.c = fk1Var;
        this.d = wlVar;
        this.e = bd4Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        nj1 nj1Var = new nj1();
        y60 y60Var = this.a;
        lx1 lx1Var = this.b;
        fk1 fk1Var = this.c;
        wl wlVar = this.d;
        bd4 bd4Var = this.e;
        op3 op3Var = (op3) y60Var.a.a();
        nj1 nj1Var2 = new nj1();
        s32 s32VarM = ((bd4) lx1Var.c.getValue()).m(new md() { // from class: com.snap.camerakit.internal.ir0
            @Override // com.snap.camerakit.internal.md
            public final boolean a(Object obj, Object obj2) {
                ex4 ex4Var = (ex4) obj;
                ex4 ex4Var2 = (ex4) obj2;
                vc0.j(ex4Var, "old");
                vc0.j(ex4Var2, "new");
                if (ex4Var instanceof jv2) {
                    return ex4Var2 instanceof jv2;
                }
                if (ex4Var instanceof cq3) {
                    return (ex4Var2 instanceof cq3) && vc0.f(((cq3) ex4Var2).c(), ((cq3) ex4Var).c());
                }
                if (ex4Var instanceof jn4) {
                    return ex4Var2 instanceof jn4;
                }
                throw new vh3();
            }
        });
        bd4 bd4VarE = op3Var.e();
        ml1 ml1Var = ml1.a;
        de2 de2VarU0 = s32VarM.e0(bd4VarE.e(ml1Var).p(r43.class)).u0(new vg0(op3Var));
        bd4 bd4VarE2 = op3Var.e();
        fb1 fb1Var = fb1.a;
        bd4 bd4VarC0 = de2VarU0.M(bd4VarE2.e(fb1Var).p(su2.class)).c0(hb5.a);
        mo2 mo2VarB = op3Var.b();
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        nj1Var2.a(bd4VarC0.i(mo2VarB, mv3Var, jw1Var));
        nj1Var2.a(op3Var.e().P(r43.class).q0(gl5.a).i(lx1Var.b(), mv3Var, jw1Var));
        nj1Var2.a(fk1Var.e0(op3Var.e().e(ml1Var).p(r43.class)).u0(new vg0(op3Var)).M(op3Var.e().e(fb1Var).p(su2.class)).v0(new e56(op3Var)).f0().e(y1.a).q0(qb.a).i(lx1Var.b(), mv3Var, jw1Var));
        nj1Var.a(nj1Var2);
        bd4 bd4Var2 = (bd4) wlVar.f.get();
        final jc2 jc2Var = y60Var.c;
        nj1Var.a(bd4Var2.i(new mo2() { // from class: com.snap.camerakit.internal.g11
            @Override // com.snap.camerakit.internal.mo2
            public final /* synthetic */ void accept(Object obj) {
                jc2Var.a(obj);
            }
        }, mv3Var, jw1Var));
        nj1Var.a(bd4Var.P(LensesComponent.Carousel.View.Event.ItemSelected.class).i(new bm(y60Var), mv3Var, jw1Var));
        return nj1Var;
    }
}
