package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cb implements bd2 {
    public final /* synthetic */ ol a;

    public cb(ol olVar) {
        this.a = olVar;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        ol olVar = this.a;
        long j2 = (((long) olVar.d.i) * j) / 1000000;
        long j3 = olVar.b;
        long j4 = olVar.c;
        int i = up3.a;
        ox2 ox2Var = new ox2(j, Math.max(j3, Math.min(((((j4 - j3) * j2) / olVar.f) + j3) - 30000, j4 - 1)));
        return new zs1(ox2Var, ox2Var);
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        ol olVar = this.a;
        return (olVar.f * 1000000) / ((long) olVar.d.i);
    }
}
