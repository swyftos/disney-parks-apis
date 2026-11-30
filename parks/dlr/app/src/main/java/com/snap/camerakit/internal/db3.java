package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class db3 extends ec2 implements hc {
    public final /* synthetic */ fn1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db3(fn1 fn1Var) {
        super(0);
        this.b = fn1Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        fn1 fn1Var = this.b;
        xm1 xm1Var = new xm1(fn1Var);
        g0 g0VarE = fn1Var.f.e(a72.a);
        final zc1 zc1Var = this.b.j;
        s32 s32VarM = g0VarE.m(new md(zc1Var) { // from class: com.snap.camerakit.internal.h72
            public final /* synthetic */ ec2 a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                vc0.j(zc1Var, "function");
                this.a = (ec2) zc1Var;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.fv3] */
            @Override // com.snap.camerakit.internal.md
            public final /* synthetic */ boolean a(Object obj, Object obj2) {
                return ((Boolean) this.a.a(obj, obj2)).booleanValue();
            }
        });
        final x21 x21Var = this.b.k;
        return bd4.x(bd4.E(bd4.j0(new r43("DefaultCameraUseCase")), new iu1(s32VarM.m(new md(x21Var) { // from class: com.snap.camerakit.internal.h72
            public final /* synthetic */ ec2 a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                vc0.j(x21Var, "function");
                this.a = (ec2) x21Var;
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.fv3] */
            @Override // com.snap.camerakit.internal.md
            public final /* synthetic */ boolean a(Object obj, Object obj2) {
                return ((Boolean) this.a.a(obj, obj2)).booleanValue();
            }
        }).f(gt5.c, ug2.a)).I(this.b.e.f).v0(new hr2(xm1Var)).t0()), this.b.f.e(vw1.a).p(ow0.class).v0(new f13(this.b))).r0().B0();
    }
}
