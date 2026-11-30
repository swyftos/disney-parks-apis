package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n21 implements vs4 {
    public final /* synthetic */ o31 a;
    public final /* synthetic */ er2 b;

    public n21(er2 er2Var, o31 o31Var) {
        this.b = er2Var;
        this.a = o31Var;
    }

    @Override // com.snap.camerakit.internal.vs4
    public final void a(e44 e44Var) {
        xi4 rg2Var;
        xi4 sw1Var;
        er2 er2Var = this.b;
        o31 o31Var = this.a;
        er2Var.getClass();
        bt3 bt3Var = e44Var.a;
        if (bt3Var == bt3.SHUTDOWN) {
            return;
        }
        bt3 bt3Var2 = bt3.TRANSIENT_FAILURE;
        if (bt3Var == bt3Var2 || bt3Var == bt3.IDLE) {
            er2Var.f.e();
        }
        if (er2Var.h == bt3Var2) {
            if (bt3Var == bt3.CONNECTING) {
                return;
            }
            if (bt3Var == bt3.IDLE) {
                er2Var.b();
                return;
            }
        }
        int i = pc1.a[bt3Var.ordinal()];
        if (i != 1) {
            if (i == 2) {
                sw1Var = new sw1(wv3.d);
            } else if (i == 3) {
                rg2Var = new sw1(new wv3((o31) gt0.a(o31Var, "subchannel"), lg2.e, false));
            } else {
                if (i != 4) {
                    throw new IllegalArgumentException("Unsupported state:" + bt3Var);
                }
                sw1Var = new sw1(wv3.a(e44Var.b));
            }
            er2Var.h = bt3Var;
            er2Var.f.c(bt3Var, sw1Var);
        }
        rg2Var = new rg2(er2Var, o31Var);
        sw1Var = rg2Var;
        er2Var.h = bt3Var;
        er2Var.f.c(bt3Var, sw1Var);
    }
}
