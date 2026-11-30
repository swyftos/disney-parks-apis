package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i6 extends kj2 {
    public i6(Object obj) {
        super(obj, -1, -1, -1L, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.snap.camerakit.internal.kj2] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final i6 b(Object obj) {
        boolean zEquals = this.a.equals(obj);
        ?? kj2Var = this;
        if (!zEquals) {
            kj2Var = new kj2(obj, this.b, this.c, this.d, this.e);
        }
        return new i6((kj2) kj2Var);
    }

    public i6(Object obj, long j, int i) {
        super(obj, -1, -1, j, i);
    }

    public i6(kj2 kj2Var) {
        super(kj2Var);
    }

    public i6(Object obj, int i, int i2, long j) {
        super(obj, i, i2, j, -1);
    }
}
