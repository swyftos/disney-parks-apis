package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zc1 extends ec2 implements fv3 {
    public static final zc1 b = new zc1();

    public zc1() {
        super(2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        boolean zEquals;
        f61 f61Var = (f61) obj;
        f61 f61Var2 = (f61) obj2;
        vc0.j(f61Var, "previous");
        vc0.j(f61Var2, "next");
        if (f61Var instanceof hr) {
            if (f61Var2 instanceof hr) {
                hr hrVar = (hr) f61Var2;
                if (hrVar.a == 0 && hrVar.b == 0 && ((hr) f61Var).d == hrVar.d) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
            } else {
                zEquals = false;
            }
        } else if ((f61Var2 instanceof v10) && ((v10) f61Var2).b) {
            zEquals = false;
        } else {
            zEquals = f61Var.equals(f61Var2);
        }
        return Boolean.valueOf(zEquals);
    }
}
