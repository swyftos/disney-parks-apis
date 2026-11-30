package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rl extends AtomicReference implements ik3, gc0 {
    public final jz0 a;
    public final n3 b;
    public final AtomicReference c = new AtomicReference();
    public final AtomicReference d = new AtomicReference();

    public rl(jz0 jz0Var, n3 n3Var) {
        this.a = jz0Var;
        this.b = n3Var;
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Object obj) {
        Object obj2 = get();
        if (obj2 != null) {
            try {
                Object objA = this.b.a(obj, obj2);
                Objects.requireNonNull(objA, "The combiner returned a null value");
                this.a.a(objA);
            } catch (Throwable th) {
                lc4.a(th);
                d04.a(this.c);
                d04.a(this.d);
                this.a.a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void c(gc0 gc0Var) {
        d04.c(this.c, gc0Var);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return d04.a((gc0) this.c.get());
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        d04.a(this.c);
        d04.a(this.d);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a(Throwable th) {
        d04.a(this.d);
        this.a.a(th);
    }

    @Override // com.snap.camerakit.internal.ik3
    public final void a() {
        d04.a(this.d);
        this.a.a();
    }
}
