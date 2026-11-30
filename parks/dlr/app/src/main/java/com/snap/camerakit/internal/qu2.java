package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qu2 implements mo2 {
    public final /* synthetic */ p43 a;

    public qu2(p43 p43Var) {
        this.a = p43Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        boolean zBooleanValue = ((Boolean) y56Var.a).booleanValue();
        ks0 ks0Var = (ks0) y56Var.b;
        p43 p43Var = this.a;
        cs1 cs1Var = p43Var.c;
        long jA = p43Var.d.a(TimeUnit.MILLISECONDS);
        double d = ks0Var.c;
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        cs1Var.a(new r56("lens.processing_time", jA, Math.round(d)).a("is_recording", String.valueOf(zBooleanValue)));
    }
}
