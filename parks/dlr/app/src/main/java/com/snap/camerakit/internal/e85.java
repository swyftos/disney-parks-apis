package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e85 {
    public final ScheduledExecutorService a;
    public final si4 b;
    public final go4 c;
    public fy4 d;
    public ScheduledFuture e;
    public ScheduledFuture f;
    public final gx5 g;
    public final gx5 h;
    public final long i;
    public final long j;

    static {
        TimeUnit.SECONDS.toNanos(10L);
        TimeUnit.MILLISECONDS.toNanos(10L);
    }

    public e85(go4 go4Var, ScheduledExecutorService scheduledExecutorService, long j, long j2) {
        si4 si4Var = new si4();
        this.d = fy4.IDLE;
        this.g = new gx5(new zq3(this));
        this.h = new gx5(new t14(this));
        this.c = go4Var;
        this.a = (ScheduledExecutorService) gt0.a(scheduledExecutorService, "scheduler");
        this.b = si4Var;
        this.i = j;
        this.j = j2;
        si4Var.a = false;
        si4Var.b();
    }

    public final synchronized void a() {
        try {
            si4 si4Var = this.b;
            si4Var.getClass();
            si4Var.a = false;
            si4Var.b();
            fy4 fy4Var = this.d;
            fy4 fy4Var2 = fy4.PING_SCHEDULED;
            if (fy4Var == fy4Var2) {
                this.d = fy4.PING_DELAYED;
            } else if (fy4Var == fy4.PING_SENT || fy4Var == fy4.IDLE_AND_PING_SENT) {
                ScheduledFuture scheduledFuture = this.e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                if (this.d == fy4.IDLE_AND_PING_SENT) {
                    this.d = fy4.IDLE;
                } else {
                    this.d = fy4Var2;
                    gt0.f("There should be no outstanding pingFuture", this.f == null);
                    this.f = this.a.schedule(this.h, this.i, TimeUnit.NANOSECONDS);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            fy4 fy4Var = this.d;
            if (fy4Var == fy4.IDLE) {
                this.d = fy4.PING_SCHEDULED;
                if (this.f == null) {
                    ScheduledExecutorService scheduledExecutorService = this.a;
                    gx5 gx5Var = this.h;
                    long j = this.i;
                    si4 si4Var = this.b;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    this.f = scheduledExecutorService.schedule(gx5Var, j - timeUnit.convert(si4Var.a(), timeUnit), timeUnit);
                }
            } else if (fy4Var == fy4.IDLE_AND_PING_SENT) {
                this.d = fy4.PING_SENT;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
    }
}
