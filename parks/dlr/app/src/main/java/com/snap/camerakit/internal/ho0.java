package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ho0 implements gc0 {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ y22 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TimeUnit d;

    /* JADX WARN: Multi-variable type inference failed */
    public ho0(gc0 gc0Var, y22 y22Var, long j, TimeUnit timeUnit) {
        this.a = (AtomicReference) gc0Var;
        this.b = y22Var;
        this.c = j;
        this.d = timeUnit;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.gc0, java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.snap.camerakit.internal.gc0, java.util.concurrent.atomic.AtomicReference] */
    public final synchronized void a() {
        if (!this.a.o()) {
            this.a.c();
        }
    }

    public final void b() {
        y22 y22Var = this.b;
        Runnable runnable = new Runnable() { // from class: com.snap.camerakit.internal.go0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        };
        long j = this.c;
        TimeUnit timeUnit = this.d;
        vc0.j(y22Var, "<this>");
        vc0.j(runnable, "runnable");
        vc0.j(timeUnit, "unit");
        z40 z40Var = new z40();
        d04.a(z40Var.a, y22Var.b(e81.d(runnable, null, z40Var), j, timeUnit));
        e81.a(null, z40Var);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.snap.camerakit.internal.gc0, java.util.concurrent.atomic.AtomicReference] */
    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.a.o()) {
            return;
        }
        b();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.gc0, java.util.concurrent.atomic.AtomicReference] */
    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.o();
    }
}
