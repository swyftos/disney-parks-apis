package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hd0 implements mo2 {
    public final /* synthetic */ sn0 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ jm2 c;
    public final /* synthetic */ Consumer d;

    public hd0(sn0 sn0Var, long j, jm2 jm2Var, Consumer consumer) {
        this.a = sn0Var;
        this.b = j;
        this.c = jm2Var;
        this.d = consumer;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        Boolean bool = (Boolean) y56Var.a;
        boolean zBooleanValue = bool.booleanValue();
        List list = (List) y56Var.b;
        long jA = this.a.d.a(TimeUnit.MILLISECONDS) - this.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!(((gp0) obj2).a() instanceof gg5)) {
                arrayList.add(obj2);
            }
        }
        fu0.a.a("DefaultLensPrefetcher", "Prefetch completed in [" + jA + "ms] with result: [" + zBooleanValue + ']', new Object[0]);
        sn0 sn0Var = this.a;
        sn0Var.f.a(new r56("lens.prefetch_latency", sn0Var.e.a(TimeUnit.MILLISECONDS), jA).a("count", String.valueOf(arrayList.size())));
        d04.a((AtomicReference) this.c);
        this.d.accept(bool);
    }
}
