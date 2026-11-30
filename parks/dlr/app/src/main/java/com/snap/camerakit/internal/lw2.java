package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lw2 extends je0 {
    public final nd0 h;

    public lw2(nd0 nd0Var) {
        this.h = nd0Var;
    }

    @Override // com.snap.camerakit.internal.je0
    public final void b() {
        this.h.e("GrpcFuture was cancelled", null);
    }

    @Override // com.snap.camerakit.internal.je0
    public final String f() {
        return new lx0(lw2.class.getSimpleName()).a(this.h, "clientCall").toString();
    }
}
