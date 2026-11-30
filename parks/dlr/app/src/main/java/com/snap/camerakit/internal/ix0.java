package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ix0 implements zg1, gc0 {
    public final a5 a;
    public final AtomicReference b;
    public bd4 c;
    public final z40 d;

    public ix0(a5 a5Var, Consumer consumer) {
        vc0.j(consumer, "consumer");
        this.a = a5Var;
        this.b = new AtomicReference(consumer);
        this.c = lt5.a;
        this.d = new z40();
    }

    @Override // com.snap.camerakit.internal.zg1
    public final l45 a(bd4 bd4Var) {
        this.c = bd4Var;
        return this;
    }

    @Override // com.snap.camerakit.internal.l45
    public final Object build() {
        return new an0(this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a(this.d.a);
        this.b.set(null);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) this.d.a.get());
    }
}
