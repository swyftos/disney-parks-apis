package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t55 extends ec2 implements hx {
    public final /* synthetic */ qf5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t55(qf5 qf5Var) {
        super(1);
        this.b = qf5Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String strValueOf;
        iw2 iw2Var = (iw2) obj;
        vc0.j(iw2Var, "it");
        this.b.getClass();
        if (iw2Var.a == null) {
            return "*";
        }
        qf5 qf5Var = iw2Var.b;
        if (qf5Var == null) {
            qf5Var = null;
        }
        if (qf5Var == null || (strValueOf = qf5Var.a(true)) == null) {
            strValueOf = String.valueOf(iw2Var.b);
        }
        int i = sv4.a[iw2Var.a.ordinal()];
        if (i == 1) {
            return strValueOf;
        }
        if (i == 2) {
            return "in ".concat(strValueOf);
        }
        if (i == 3) {
            return "out ".concat(strValueOf);
        }
        throw new vh3();
    }
}
