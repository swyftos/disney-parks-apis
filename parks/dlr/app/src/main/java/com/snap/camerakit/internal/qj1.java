package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qj1 extends ep4 implements q25 {
    public final bd4 a;
    public final pq2 b;

    public qj1(bd4 bd4Var, pq2 pq2Var) {
        this.a = bd4Var;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.q25
    public final bd4 a() {
        return new np0(this.a, this.b);
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        this.a.d(new l91(j73Var, this.b));
    }
}
