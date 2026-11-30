package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lz4 implements yd1 {
    public final yd1 a;

    public lz4(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        gy gyVar = (gy) this.a.get();
        vc0.j(gyVar, "downloadPrioritySubject");
        return new m50(gyVar);
    }
}
