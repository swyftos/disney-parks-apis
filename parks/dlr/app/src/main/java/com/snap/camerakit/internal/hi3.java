package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hi3 implements pq2 {
    public static final hi3 a = new hi3();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        y05 y05Var = (y05) obj;
        vc0.j(y05Var, "request");
        mm2 mm2Var = (mm2) y05Var.a;
        if (mm2Var instanceof gs1) {
            return y05Var.a("AttachExternalControlAppearanceToCamera").l(bd4.j0(new i32()));
        }
        return mm2Var instanceof j22 ? y05Var.a("AttachExternalControlAppearanceToCamera").l(bd4.j0(new yc2())) : lt5.a;
    }
}
