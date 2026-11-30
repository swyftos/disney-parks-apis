package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x21 extends ec2 implements fv3 {
    public static final x21 b = new x21();

    public x21() {
        super(2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        boolean z;
        f61 f61Var = (f61) obj;
        f61 f61Var2 = (f61) obj2;
        vc0.j(f61Var, "previous");
        vc0.j(f61Var2, "next");
        if ((f61Var instanceof v10) && (f61Var2 instanceof v10)) {
            v10 v10Var = (v10) f61Var2;
            if (!vc0.f(((v10) f61Var).a, v10Var.a) || v10Var.b) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
