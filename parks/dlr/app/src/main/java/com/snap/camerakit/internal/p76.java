package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p76 implements pq2 {
    public final /* synthetic */ tb0 a;
    public final /* synthetic */ long b;

    public p76(tb0 tb0Var, long j) {
        this.a = tb0Var;
        this.b = j;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        l0 l0Var = (l0) obj;
        vc0.j(l0Var, "it");
        return new y56(this.a, Long.valueOf(l0Var.a() - this.b));
    }
}
