package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hb5 implements pq2 {
    public static final hb5 a = new hb5();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ex4 ex4Var = (ex4) obj;
        vc0.j(ex4Var, "result");
        if (ex4Var instanceof cq3) {
            return bd4.j0(new v10(((cq3) ex4Var).c(), false, "Carousel", 14));
        }
        if (ex4Var instanceof jv2) {
            return bd4.j0(new hr(0, 0, "Carousel", 11));
        }
        if (ex4Var instanceof jn4) {
            return !((jn4) ex4Var).a.equals("Camera") ? bd4.j0(new wl0("AttachCarouselToCamera")) : lt5.a;
        }
        throw new vh3();
    }
}
