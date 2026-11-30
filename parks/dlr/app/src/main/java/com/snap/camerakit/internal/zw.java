package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zw extends ec2 implements fv3 {
    public static final zw b = new zw();

    public zw() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        di3 di3Var = (di3) obj;
        vz2 vz2Var = (vz2) obj2;
        vc0.j(di3Var, "cameraScreenZone");
        vc0.j(vz2Var, "previewSize");
        int i = vz2Var.a;
        int i2 = vz2Var.b;
        if (di3Var instanceof hx2) {
            o00 o00VarA = di3Var.a();
            float f = i;
            float f2 = 2;
            float f3 = 1;
            float f4 = i2;
            float f5 = -1;
            return new xs5(!(o00VarA.f <= 0 || o00VarA.e <= 0), ((o00VarA.a / f) * f2) - f3, (((o00VarA.d / f4) * f2) - f3) * f5, ((o00VarA.c / f) * f2) - f3, (((o00VarA.b / f4) * f2) - f3) * f5);
        }
        if (di3Var instanceof a73) {
            o00 o00VarA2 = di3Var.a();
            float f6 = i2;
            float f7 = 2;
            float f8 = 1;
            float f9 = -1;
            return new y26(!(o00VarA2.f <= 0 || o00VarA2.e <= 0), (((o00VarA2.d / f6) * f7) - f8) * f9, (((o00VarA2.b / f6) * f7) - f8) * f9);
        }
        if (!(di3Var instanceof bn2)) {
            throw new vh3();
        }
        o00 o00VarA3 = di3Var.a();
        float f10 = i2;
        float f11 = 2;
        float f12 = 1;
        float f13 = -1;
        return new b95(!(o00VarA3.f <= 0 || o00VarA3.e <= 0), (((o00VarA3.d / f10) * f11) - f12) * f13, (((o00VarA3.b / f10) * f11) - f12) * f13);
    }
}
