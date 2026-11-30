package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class si1 implements pq2 {
    public static final si1 a = new si1();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ue3 ue3Var = (ue3) obj;
        vc0.j(ue3Var, "result");
        if (ue3Var instanceof jk2) {
            return ((jk2) ue3Var).a;
        }
        return ue3Var instanceof h02 ? ((h02) ue3Var).a : sl0.a;
    }
}
