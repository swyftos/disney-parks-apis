package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e76 implements d03 {
    public final bd4 a;
    public final lx1 b;
    public final a5 c;
    public final p05 d;
    public final cq0 e;
    public final zq4 f;
    public final cf3 g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public e76(bd4 bd4Var, lx1 lx1Var, a5 a5Var, p05 p05Var, cq0 cq0Var, zq4 zq4Var, cf3 cf3Var, boolean z, boolean z2, boolean z3) {
        this.a = bd4Var;
        this.b = lx1Var;
        this.c = a5Var;
        this.d = p05Var;
        this.e = cq0Var;
        this.f = zq4Var;
        this.g = cf3Var;
        this.h = z;
        this.i = z2;
        this.j = z3;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        nj1 nj1Var = new nj1();
        e81.c(k93.b(this.a, new iu1(((bd4) this.b.c.getValue()).f(new f75(new jn4("CarouselUseCaseScanResult"), false, false, sl0.a), new n3() { // from class: com.snap.camerakit.internal.ud
            @Override // com.snap.camerakit.internal.n3
            public final /* synthetic */ Object a(Object obj, Object obj2) {
                return v3.b.a(obj, obj2);
            }
        })).e(gt4.a).I(this.c.f).q0(new j35(this)).D(this.f)).I(this.c.k), jm3.a, nj1Var);
        bd4 bd4VarV0 = this.a.v0(lj4.a);
        final cf3 cf3Var = this.g;
        fk1 fk1VarT0 = bd4VarV0.O(new mo2() { // from class: com.snap.camerakit.internal.ao
            @Override // com.snap.camerakit.internal.mo2
            public final /* synthetic */ void accept(Object obj) {
                cf3Var.a(obj);
            }
        }).t0();
        d83 d83VarP = fk1VarT0.P(LensesComponent.Carousel.View.Event.ItemSelected.class);
        d83VarP.getClass();
        ya yaVar = new ya(d83VarP);
        mo2 mo2VarB = this.b.b();
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        nj1Var.a(yaVar.i(mo2VarB, mv3Var, jw1Var));
        nj1Var.a(fk1VarT0.P(LensesComponent.Carousel.View.Event.CloseButtonClicked.class).q0(new f74(this)).i(this.b.b(), mv3Var, jw1Var));
        return nj1Var;
    }
}
