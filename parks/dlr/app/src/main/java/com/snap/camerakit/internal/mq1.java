package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mq1 implements mo2 {
    public final /* synthetic */ pa2 a;

    public mq1(pa2 pa2Var) {
        this.a = pa2Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        d65 d65Var;
        k63 k63Var = (k63) obj;
        vc0.j(k63Var, "nativeLog");
        int i = kg1.a[k63Var.b.ordinal()];
        if (i == 1) {
            d65Var = d65.ERROR;
        } else if (i == 2) {
            d65Var = d65.WARN;
        } else if (i == 3) {
            d65Var = d65.INFO;
        } else if (i == 4) {
            d65Var = d65.DEBUG;
        } else {
            if (i != 5) {
                throw new vh3();
            }
            d65Var = d65.INFO;
        }
        d65 d65Var2 = d65Var;
        pa2 pa2Var = this.a;
        pa2Var.b.a(new ag5(d65Var2, "LensCore", k63Var.c, pa2Var.c.a(TimeUnit.MILLISECONDS)));
    }
}
