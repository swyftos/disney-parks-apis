package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class po3 implements yd1 {
    public yd1 a;

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        yd1 yd1Var = this.a;
        if (yd1Var != null) {
            return yd1Var.get();
        }
        throw new IllegalStateException();
    }
}
