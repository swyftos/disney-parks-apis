package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yr4 implements mo2 {
    public final /* synthetic */ yd1 a;

    public yr4(yd1 yd1Var) {
        this.a = yd1Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        ((Boolean) obj).getClass();
        cs1 cs1Var = (cs1) this.a.get();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        cs1Var.a(new ag5(d65.INFO, "DefaultSession", "Diagnostics record dump requested", timeUnit.convert(System.currentTimeMillis(), timeUnit)));
    }
}
