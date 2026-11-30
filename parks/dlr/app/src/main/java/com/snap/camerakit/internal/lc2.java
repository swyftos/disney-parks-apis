package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lc2 extends ec2 implements hx {
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ fj c;
    public final /* synthetic */ qe2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc2(fj fjVar, qe2 qe2Var, AtomicBoolean atomicBoolean) {
        super(1);
        this.b = atomicBoolean;
        this.c = fjVar;
        this.d = qe2Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((u92) obj, "it");
        AtomicBoolean atomicBoolean = this.b;
        fj fjVar = this.c;
        Set setSingleton = Collections.singleton(this.d.a());
        vc0.i(setSingleton, "singleton(element)");
        atomicBoolean.set(fj.c(fjVar, setSingleton));
        return u92.a;
    }
}
