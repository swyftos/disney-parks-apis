package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a60 extends k70 {
    public final /* synthetic */ yf0 b;
    public final /* synthetic */ rp3 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a60(yf0 yf0Var, rp3 rp3Var, Object obj, boolean z, p30 p30Var) {
        super(p30Var);
        this.b = yf0Var;
        this.c = rp3Var;
        this.d = obj;
        this.e = z;
    }

    @Override // com.snap.camerakit.internal.k70, com.snap.camerakit.internal.p30
    public final void c(lg2 lg2Var, jg1 jg1Var) {
        vc0.j(lg2Var, "status");
        vc0.j(jg1Var, "trailers");
        if (lg2Var.f()) {
            super.c(lg2Var, jg1Var);
        } else {
            if (this.b.f(this.c, this.d, this.e)) {
                return;
            }
            super.c(lg2Var, jg1Var);
        }
    }
}
