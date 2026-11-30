package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ub3 implements Runnable {
    public final /* synthetic */ xi4 a;
    public final /* synthetic */ bt3 b;
    public final /* synthetic */ tm3 c;

    public ub3(tm3 tm3Var, xi4 xi4Var, bt3 bt3Var) {
        this.c = tm3Var;
        this.a = xi4Var;
        this.b = bt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tm3 tm3Var = this.c;
        wn1 wn1Var = tm3Var.b;
        if (tm3Var != wn1Var.A) {
            return;
        }
        wn1Var.G.f(this.a);
        bt3 bt3Var = this.b;
        if (bt3Var != bt3.SHUTDOWN) {
            this.c.b.P.b(uf3.INFO, "Entering {0} state with picker: {1}", bt3Var, this.a);
            this.c.b.t.a(this.b);
        }
    }
}
