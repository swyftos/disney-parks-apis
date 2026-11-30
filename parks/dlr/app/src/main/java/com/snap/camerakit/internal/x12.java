package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x12 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final nl1 d;

    public x12(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, nl1 nl1Var) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = nl1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Map map = (Map) this.a.get();
        gy gyVar = (gy) this.b.get();
        nj1 nj1Var = (nj1) this.c.get();
        yq5 yq5Var = (yq5) this.d.get();
        vc0.j(map, "objectQueueLeasers");
        vc0.j(gyVar, "eventReporterTrigger");
        vc0.j(nj1Var, "reportingDisposables");
        l2 l2Var = new l2("EventAggregator.Module#eventReporterFactory");
        return new w75(ts1.a(new a5(l2Var, yq5Var.a).i, 1), nj1Var, map, l2Var, gyVar);
    }
}
