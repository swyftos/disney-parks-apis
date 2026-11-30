package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qs1 implements b31 {
    public final /* synthetic */ wq4 a;

    public qs1(wq4 wq4Var) {
        this.a = wq4Var;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        vc0.j((Throwable) obj, "it");
        wq4 wq4Var = this.a;
        return wq4Var.d <= wq4Var.b + 1;
    }
}
