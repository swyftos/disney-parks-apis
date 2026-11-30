package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tw2 implements pq2 {
    public static final tw2 a = new tw2();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        fn2 fn2Var = (fn2) obj;
        vc0.j(fn2Var, "appearance");
        if (fn2Var instanceof yc2) {
            return ra2.a;
        }
        if (fn2Var instanceof i32) {
            return oq1.a;
        }
        throw new vh3();
    }
}
