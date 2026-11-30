package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yq5 implements gc0 {
    public final ff3 a;

    public yq5(ff3 ff3Var) {
        this.a = ff3Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.a.c();
    }

    public final a5 j(String str) {
        return new a5(new l2(str), this.a);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.l.get();
    }
}
