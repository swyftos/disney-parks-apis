package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yw0 implements pq2 {
    public final /* synthetic */ long a;

    public yw0(long j) {
        this.a = j;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        k50 k50Var = (k50) obj;
        vc0.j(k50Var, "turnedOn");
        return Long.valueOf(k50Var.a() - this.a);
    }
}
