package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jy5 extends ps2 {
    public final jv4 b;

    public jy5(jv4 jv4Var) {
        this.b = jv4Var;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int a() {
        return 1;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int d(Object obj) {
        return obj == eo5.e ? 0 : -1;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final dy1 h(int i, dy1 dy1Var, boolean z) {
        dy1Var.d(z ? 0 : null, z ? eo5.e : null, 0, -9223372036854775807L, 0L, h91.f, true);
        return dy1Var;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final di2 j(int i, di2 di2Var, long j) {
        di2Var.a(di2.p, this.b, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
        di2Var.j = true;
        return di2Var;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final Object k(int i) {
        return eo5.e;
    }

    @Override // com.snap.camerakit.internal.ps2
    public final int l() {
        return 1;
    }
}
