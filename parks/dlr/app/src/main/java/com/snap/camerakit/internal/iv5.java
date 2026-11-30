package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iv5 implements pq2 {
    public static final iv5 a = new iv5();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ue3 ue3Var = (ue3) obj;
        vc0.j(ue3Var, "result");
        if ((ue3Var instanceof fg1) && !vc0.f(((fg1) ue3Var).b, "Carousel")) {
            return bd4.j0(new fo(t61.a));
        }
        if (ue3Var instanceof jk2) {
            jk2 jk2Var = (jk2) ue3Var;
            if (!vc0.f(jk2Var.b, "Carousel")) {
                return bd4.j0(new fo(new vq1(jk2Var.a)));
            }
        }
        if (ue3Var instanceof iq1) {
            return bd4.j0(new fo(tg1.a));
        }
        if (ue3Var instanceof h02) {
            h02 h02Var = (h02) ue3Var;
            if (!h02Var.b.equals("Carousel")) {
                return bd4.j0(new fo(new vq1(h02Var.a)));
            }
        }
        return bd4.j0(qi1.a);
    }
}
