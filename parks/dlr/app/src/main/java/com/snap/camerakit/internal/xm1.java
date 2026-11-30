package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xm1 extends ec2 implements hx {
    public final /* synthetic */ fn1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm1(fn1 fn1Var) {
        super(1);
        this.b = fn1Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gt5 gt5Var = (gt5) obj;
        vc0.j(gt5Var, "actions");
        f61 f61Var = gt5Var.b;
        if (f61Var instanceof wl0) {
            if (gt5Var.a instanceof wl0) {
                return lt5.a;
            }
            fn1 fn1Var = this.b;
            return fn1Var.a.v0(new cj4(fn1Var, ((wl0) f61Var).a));
        }
        if (!(f61Var instanceof xb0)) {
            return lt5.a;
        }
        fn1 fn1Var2 = this.b;
        xb0 xb0Var = (xb0) f61Var;
        f61 f61Var2 = gt5Var.a;
        boolean z = !(f61Var2 instanceof xb0) && (f61Var instanceof hr);
        fn1Var2.getClass();
        if (xb0Var instanceof v10) {
            bd4 bd4VarV0 = fn1Var2.a.v0(new cm3(fn1Var2, xb0Var, f61Var2 instanceof v10 ? ((v10) f61Var2).a : null));
            v10 v10Var = (v10) xb0Var;
            return bd4VarV0.v(bd4.j0(new h02(v10Var.a, v10Var.e)));
        }
        if (!(xb0Var instanceof hr)) {
            throw new vh3();
        }
        bd4 bd4VarV1 = fn1Var2.a.v0(new bw3(fn1Var2, xb0Var, z));
        hr hrVar = (hr) xb0Var;
        return bd4VarV1.v(bd4.j0(new fg1(hrVar.c, hrVar.d))).f0();
    }
}
