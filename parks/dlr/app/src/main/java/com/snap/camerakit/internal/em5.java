package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class em5 extends an implements hx {
    public em5() {
        super(1, a.a, a.class, "now", "now(Ljava/util/concurrent/TimeUnit;)J", 0);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        TimeUnit timeUnit = (TimeUnit) obj;
        vc0.j(timeUnit, "p0");
        ((a) this.b).getClass();
        return Long.valueOf(timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS));
    }
}
