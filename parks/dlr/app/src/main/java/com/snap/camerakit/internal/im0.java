package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class im0 implements pq2 {
    public final /* synthetic */ l61 a;

    public im0(l61 l61Var) {
        this.a = l61Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        eo2 eo2Var = (eo2) obj;
        vc0.j(eo2Var, "appliedLensTimings");
        return new o5(eo2Var, Long.valueOf(this.a.j.a(TimeUnit.MILLISECONDS)), this.a.k.a());
    }
}
