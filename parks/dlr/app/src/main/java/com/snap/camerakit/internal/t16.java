package com.snap.camerakit.internal;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t16 extends ec2 implements hx {
    public final /* synthetic */ mb6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ d85 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t16(mb6 mb6Var, File file, d85 d85Var) {
        super(1);
        this.b = mb6Var;
        this.c = file;
        this.d = d85Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        zx2 zx2Var;
        hx hxVar = (hx) obj;
        vc0.j(hxVar, "converterTransformer");
        long jNanoTime = System.nanoTime();
        try {
            zx2Var = (zx2) this.b.a(hxVar);
        } catch (IOException e) {
            fu0.a.b("EventAggregator", e, "Failure while creating queue from file [" + this.c + "], falling back to delete and recreate", new Object[0]);
            this.c.delete();
            zx2Var = (zx2) this.b.a(hxVar);
        }
        d85 d85Var = this.d;
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        fu0.a.a("EventAggregator", "Acquired [" + d85Var.a + "] queue with events: [" + zx2Var.a.f + "] in [" + TimeUnit.NANOSECONDS.toMillis(jNanoTime2) + "ms]", new Object[0]);
        return zx2Var;
    }
}
