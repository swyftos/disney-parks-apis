package com.snap.camerakit.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ih0 implements b03 {
    public final Object a;

    public ih0(Object obj) {
        this.a = obj;
    }

    public static final Object d(hc hcVar, hx hxVar, ih0 ih0Var) {
        vc0.j(hcVar, "$onStarted");
        vc0.j(hxVar, "$onFinished");
        vc0.j(ih0Var, "this$0");
        hcVar.a();
        hxVar.a(ih0Var.a);
        return ih0Var.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return lt5.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, final hc hcVar, final hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return wj3.k(new Callable() { // from class: com.snap.camerakit.internal.hh0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ih0.d(hcVar, hxVar, this);
            }
        });
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        return this.a;
    }
}
