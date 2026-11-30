package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class wf1 extends an implements hx {
    public wf1(r8 r8Var) {
        super(1, r8Var, r8.class, "now", "now(Ljava/util/concurrent/TimeUnit;)J", 0);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        TimeUnit timeUnit = (TimeUnit) obj;
        vc0.j(timeUnit, "p0");
        return Long.valueOf(((r8) this.b).a(timeUnit));
    }
}
