package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ku4 {
    public static final nk4 a(long j) {
        nx3 nx3VarY = nk4.y();
        nx3VarY.c();
        nk4.t((nk4) nx3VarY.b, j / 1000);
        nx3VarY.c();
        nk4.s((nk4) nx3VarY.b, (int) ((j % 1000) * 1000000));
        return (nk4) nx3VarY.a();
    }
}
