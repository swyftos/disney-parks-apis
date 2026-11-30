package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class hq1 extends ja2 {
    public final int a;
    public final tb0 b;
    public final String c;

    public hq1(wb0 wb0Var, int i) {
        this.a = i;
        this.b = wb0Var.a;
        this.c = wb0Var.c;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final tb0 e() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.ja2
    public int f() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.ja2
    public final String g() {
        return this.c;
    }
}
