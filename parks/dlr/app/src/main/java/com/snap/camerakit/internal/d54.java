package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d54 extends AtomicInteger implements ku3, at0 {
    public final mx3 a;
    public final AtomicReference b = new AtomicReference();
    public final AtomicLong c = new AtomicLong();
    public u60 d;

    public d54(mx3 mx3Var) {
        this.a = mx3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        if (getAndIncrement() == 0) {
            while (this.b.get() != xc1.CANCELLED) {
                this.a.b(this.d);
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        xc1.a(this.b);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void d(at0 at0Var) {
        xc1.a(this.b, this.c, at0Var);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        this.d.b();
        this.d.h.a(th);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.d.b();
        this.d.h.a();
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        xc1.a(this.b, this.c, j);
    }
}
