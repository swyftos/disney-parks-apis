package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rw3 implements pq2 {
    public final /* synthetic */ hi1 a;

    public rw3(hi1 hi1Var) {
        this.a = hi1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j((u92) obj, "it");
        return new o00(this.a.getLeft(), this.a.getTop(), this.a.getRight(), this.a.getBottom());
    }
}
