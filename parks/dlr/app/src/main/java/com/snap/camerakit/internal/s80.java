package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s80 implements pq2 {
    public static final s80 a = new s80();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        yj4 yj4Var = (yj4) obj;
        vc0.j(yj4Var, "it");
        if (yj4Var instanceof yw3) {
            yw3 yw3Var = (yw3) yj4Var;
            return new wx5(yw3Var.a, yw3Var.b, yw3Var.c, yw3Var.d, yw3Var.e, yw3Var.f);
        }
        if (yj4Var instanceof um3) {
            return rn5.a;
        }
        if (!(yj4Var instanceof r74)) {
            throw new vh3();
        }
        r74 r74Var = (r74) yj4Var;
        return new q76(r74Var.a, r74Var.b);
    }
}
