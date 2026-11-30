package com.snap.camerakit.internal;

import android.content.Context;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lv3 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final yd1 c;

    public lv3(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        dk0.t tVarB;
        AtomicReference atomicReference = (AtomicReference) this.a.a;
        Context context = (Context) this.b.a;
        ff3 ff3Var = (ff3) this.c.get();
        vc0.j(atomicReference, "externalOptions");
        vc0.j(context, "context");
        vc0.j(ff3Var, "disposableExecutors");
        pb1 pb1Var = (pb1) atomicReference.get();
        if (pb1Var == null || (tVarB = pb1Var.e) == null) {
            tVarB = androidx.core.content.a.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0 ? dk0.a.b(new wr0((ScheduledThreadPoolExecutor) ff3Var.g.getValue(), new l2("audioProcessorSource"))) : dk0.t.a.a.d();
        }
        return (dk0.t) vi0.c(tVarB);
    }
}
