package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class we2 extends wo4 {
    public final rr1 c;
    public final int d;

    public we2(ae2 ae2Var, rr1 rr1Var, int i) {
        super(ae2Var);
        this.c = rr1Var;
        this.d = i;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        al1 al1Var = new al1(this.d);
        try {
            ((mx3) this.c.a(al1Var)).b(new g52(ku3Var, al1Var));
            this.b.u(al1Var);
        } catch (Throwable th) {
            lc4.a(th);
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th);
        }
    }
}
