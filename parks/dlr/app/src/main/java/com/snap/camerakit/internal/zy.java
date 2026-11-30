package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zy extends fj0 {
    public final gh b;
    public final gr c;
    public final sc3 d;
    public Object e;
    public final /* synthetic */ tn1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy(tn1 tn1Var, gh ghVar, gr grVar, sc3 sc3Var) {
        super(ghVar);
        vc0.j(ghVar, "opener");
        vc0.j(grVar, "uri");
        this.f = tn1Var;
        this.b = ghVar;
        this.c = grVar;
        this.d = sc3Var;
        m16 m16Var = m16.INSTANCE;
        vc0.i(m16Var, "disposed()");
        this.e = m16Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.snap.camerakit.internal.gc0, java.lang.Object] */
    @Override // com.snap.camerakit.internal.fj0
    public final synchronized void b() {
        fu0.a.a("DefaultCoreResourceManager", "Cancelling content dispose for " + this.c, new Object[0]);
        this.e.c();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.gc0, java.lang.Object] */
    @Override // com.snap.camerakit.internal.gc0
    public final synchronized void c() {
        if (this.e.o()) {
            this.e = l();
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.snap.camerakit.internal.gc0, java.lang.Object] */
    public final synchronized void k() {
        tn1 tn1Var = this.f;
        if (!this.a.o() && !this.e.o()) {
            fu0.a.a("DefaultCoreResourceManager", "disposing content for " + this.c, new Object[0]);
            synchronized (tn1Var.c) {
                this.b.c();
                ConcurrentHashMap concurrentHashMap = tn1Var.c;
                gr grVar = this.c;
                if (concurrentHashMap instanceof y12) {
                    throw ((ClassCastException) vc0.c(new ClassCastException((concurrentHashMap == null ? "null" : concurrentHashMap.getClass().getName()).concat(" cannot be cast to kotlin.collections.MutableMap")), wl4.class.getName()));
                }
            }
        }
    }

    public final ti l() {
        fu0.a.a("DefaultCoreResourceManager", "Scheduling content dispose for " + this.c, new Object[0]);
        y22 y22Var = ((a5) this.d).g;
        Runnable runnable = new Runnable() { // from class: com.snap.camerakit.internal.yy
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k();
            }
        };
        TimeUnit timeUnit = TimeUnit.SECONDS;
        vc0.j(y22Var, "<this>");
        vc0.j(runnable, "runnable");
        vc0.j(timeUnit, "unit");
        z40 z40Var = new z40();
        d04.a(z40Var.a, y22Var.b(e81.d(runnable, null, z40Var), 5L, timeUnit));
        return e81.a(null, z40Var);
    }
}
