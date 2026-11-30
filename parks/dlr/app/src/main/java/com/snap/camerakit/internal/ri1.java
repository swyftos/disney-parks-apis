package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ri1 implements ha {
    public final /* synthetic */ m81 a;

    public ri1(m81 m81Var) {
        this.a = m81Var;
    }

    @Override // com.snap.camerakit.internal.ha
    public final boolean a(y95 y95Var) {
        vc0.j(y95Var, "key");
        return ((Boolean) this.a.a(y95Var).U()).booleanValue();
    }

    @Override // com.snap.camerakit.internal.ha
    public final String b(y95 y95Var) {
        return (String) this.a.b(y95Var).U();
    }

    @Override // com.snap.camerakit.internal.ha
    public final float c(j12 j12Var) {
        vc0.j(j12Var, "key");
        return ((Number) this.a.d(j12Var).U()).floatValue();
    }

    @Override // com.snap.camerakit.internal.ha
    public final int d(j12 j12Var) {
        return ((Number) this.a.f(j12Var).U()).intValue();
    }

    @Override // com.snap.camerakit.internal.ha
    public final byte[] e(j12 j12Var) {
        return (byte[]) this.a.g(j12Var).U();
    }

    @Override // com.snap.camerakit.internal.ha
    public final long f(j12 j12Var) {
        return ((Number) this.a.e(j12Var).U()).longValue();
    }
}
