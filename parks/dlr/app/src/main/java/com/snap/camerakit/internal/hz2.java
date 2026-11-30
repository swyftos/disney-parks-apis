package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hz2 extends a54 {
    public final /* synthetic */ ah4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz2(ah4 ah4Var) {
        super(ah4Var);
        this.b = ah4Var;
        l25.a.getClass();
    }

    @Override // com.snap.camerakit.internal.a54
    public final void a() {
        ah4 ah4Var;
        int i;
        ox3 ox3Var = new ox3();
        l25.a.getClass();
        try {
            synchronized (this.b.a) {
                ox3 ox3Var2 = this.b.b;
                ox3Var.Z1(ox3Var2.V(), ox3Var2);
                ah4Var = this.b;
                ah4Var.f = false;
                i = ah4Var.m;
            }
            ah4Var.i.Z1(ox3Var.b, ox3Var);
            synchronized (this.b.a) {
                this.b.m -= i;
            }
        } catch (Throwable th) {
            try {
                l25.a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
