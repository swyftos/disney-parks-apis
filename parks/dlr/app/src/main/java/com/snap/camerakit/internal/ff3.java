package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ff3 implements gc0 {
    public final TimeUnit a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final et4 f;
    public final et4 g;
    public final et4 h;
    public final et4 i;
    public final et4 j;
    public final et4 k;
    public final AtomicBoolean l;

    public ff3(TimeUnit timeUnit) {
        vc0.j(timeUnit, "disposeDelayTimeUnit");
        this.a = timeUnit;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors >= 8) {
            this.b = 6;
            this.d = 4;
            this.c = 6;
        } else if (iAvailableProcessors >= 6) {
            this.b = 4;
            this.d = 3;
            this.c = 5;
        } else if (iAvailableProcessors >= 4) {
            this.b = 4;
            this.d = 2;
            this.c = 5;
        } else {
            this.b = 2;
            this.d = 2;
            this.c = 4;
        }
        this.e = this.b / 2;
        this.f = new et4(new a53(this));
        this.g = new et4(new qq1(this));
        this.h = new et4(new dv2(this));
        this.i = new et4(new ta2(this));
        this.j = new et4(new sk2(this));
        this.k = new et4(new s02(this));
        this.l = new AtomicBoolean(false);
    }

    public static final void b(ff3 ff3Var) {
        vc0.j(ff3Var, "this$0");
        if (ff3Var.f.a()) {
            fu0.a.a("DisposableSchedulersProvider", "Shutting user interactive executor pool down", new Object[0]);
            ((ScheduledThreadPoolExecutor) ff3Var.f.getValue()).shutdown();
        }
        if (ff3Var.g.a()) {
            fu0.a.a("DisposableSchedulersProvider", "Shutting cpu pool executor down", new Object[0]);
            ((ScheduledThreadPoolExecutor) ff3Var.g.getValue()).shutdown();
        }
        if (ff3Var.h.a()) {
            fu0.a.a("DisposableSchedulersProvider", "Shutting single thread executor down", new Object[0]);
            ((ScheduledThreadPoolExecutor) ff3Var.h.getValue()).shutdown();
        }
        if (ff3Var.i.a()) {
            fu0.a.a("DisposableSchedulersProvider", "Shutting io thread executor pool down", new Object[0]);
            ((ScheduledThreadPoolExecutor) ff3Var.i.getValue()).shutdown();
        }
        if (ff3Var.j.a()) {
            fu0.a.a("DisposableSchedulersProvider", "Shutting network executor pool down", new Object[0]);
            ((ThreadPoolExecutor) ff3Var.j.getValue()).shutdown();
        }
        fu0.a.a("DisposableSchedulersProvider", "All active executors have been shutdown", new Object[0]);
    }

    public final ScheduledThreadPoolExecutor a() {
        return (ScheduledThreadPoolExecutor) this.g.getValue();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.l.compareAndSet(false, true)) {
            String str = "Scheduling shutdown of all executors in [15] " + this.a;
            vc0.j(str, "message");
            fu0.a.a("DisposableSchedulersProvider", str, new Object[0]);
            ((ScheduledThreadPoolExecutor) this.g.getValue()).schedule(new Runnable() { // from class: com.snap.camerakit.internal.ef3
                @Override // java.lang.Runnable
                public final void run() {
                    ff3.b(this.a);
                }
            }, 15L, this.a);
        }
    }

    public final ThreadPoolExecutor k() {
        return (ThreadPoolExecutor) this.j.getValue();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.l.get();
    }
}
