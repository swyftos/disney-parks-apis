package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mt4 implements pq2 {
    public final /* synthetic */ bd4 a;
    public final /* synthetic */ hx b;

    public mt4(bd4 bd4Var, hx hxVar) {
        this.a = bd4Var;
        this.b = hxVar;
    }

    public static final void b(bd4 bd4Var, hi1 hi1Var, hx hxVar, oj5 oj5Var) {
        vc0.j(bd4Var, "$keyboardOverlapBottom");
        vc0.j(hi1Var, "$textInputView");
        vc0.j(hxVar, "$onPreviewLocationChanged");
        vc0.j(oj5Var, "emitter");
        nj1 nj1Var = new nj1();
        e81.c(bd4.u(va1.a, hi1Var.f.P(tt4.class), bd4Var).f0(), new om3(hi1Var), nj1Var);
        e81.c(hi1Var.f.P(tt4.class).v0(new k74(hi1Var)), new rj4(hxVar), nj1Var);
        bs3 bs3Var = (bs3) oj5Var;
        bs3Var.a(hi1Var);
        d04.b(bs3Var, nj1Var);
    }

    @Override // com.snap.camerakit.internal.pq2
    public final e34 a(final hi1 hi1Var) {
        vc0.j(hi1Var, "textInputView");
        final bd4 bd4Var = this.a;
        final hx hxVar = this.b;
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.lt4
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                mt4.b(bd4Var, hi1Var, hxVar, oj5Var);
            }
        });
    }
}
