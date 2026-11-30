package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tu5 extends wo4 {
    public final int c;
    public final boolean d;
    public final jw1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu5(vo2 vo2Var, int i) {
        super(vo2Var);
        jw1 jw1Var = oi4.c;
        this.c = i;
        this.d = true;
        this.e = jw1Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        this.b.u(new vk5(ku3Var, this.c, this.d, this.e));
    }
}
