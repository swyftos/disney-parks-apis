package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wk2 implements op3 {
    public final bd4 a;
    public final b56 b;
    public final p05 c;
    public final au1 d;
    public final cs1 e;
    public final cs1 f;
    public final cs1 g;
    public final lj1 h;
    public final mo2 i;
    public final bd4 j;

    public wk2(fn1 fn1Var, bd4 bd4Var, b56 b56Var, p05 p05Var, au1 au1Var, cs1 cs1Var, cs1 cs1Var2, cs1 cs1Var3, r8 r8Var, r8 r8Var2) {
        vc0.j(bd4Var, "lensCore");
        vc0.j(r8Var, "wallClock");
        vc0.j(r8Var2, "systemClock");
        this.a = bd4Var;
        this.b = b56Var;
        this.c = p05Var;
        this.d = au1Var;
        this.e = cs1Var;
        this.f = cs1Var2;
        this.g = cs1Var3;
        final lj1 lj1VarA = l15.a();
        this.h = lj1VarA;
        this.i = rj3.b(fn1Var.g, new mo2() { // from class: com.snap.camerakit.internal.uk2
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                lj1VarA.a((f61) obj);
            }
        });
        this.j = bd4.K(new f72() { // from class: com.snap.camerakit.internal.vk2
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return wk2.c(this.a);
            }
        }).t0().w((bd4) fn1Var.h.getValue());
    }

    public static final /* synthetic */ r8 a(wk2 wk2Var) {
        wk2Var.getClass();
        return a.a;
    }

    public static final qo2 c(wk2 wk2Var) {
        vc0.j(wk2Var, "this$0");
        return wk2Var.h.P(v10.class).c0(new va2(wk2Var));
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return this.i;
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return this.j;
    }
}
