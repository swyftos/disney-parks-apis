package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w50 implements pq2 {
    public static final w50 a = new w50();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        int i;
        d72 d72Var = (d72) obj;
        vc0.j(d72Var, "it");
        if (d72Var.equals(yw1.a)) {
            i = 8;
        } else {
            if (!d72Var.equals(an1.a)) {
                throw new vh3();
            }
            i = 0;
        }
        return Integer.valueOf(i);
    }
}
