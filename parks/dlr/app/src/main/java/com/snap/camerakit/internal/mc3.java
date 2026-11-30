package com.snap.camerakit.internal;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class mc3 {
    public static final m23 d = new m23();
    public boolean a;
    public long b;
    public long c;

    public mc3 a() {
        this.a = false;
        return this;
    }

    public mc3 b(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public mc3 c(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "unit");
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("timeout < 0: ", j).toString());
        }
        this.c = timeUnit.toNanos(j);
        return this;
    }

    public mc3 d() {
        this.c = 0L;
        return this;
    }

    public long e() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean f() {
        return this.a;
    }

    public void g() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long h() {
        return this.c;
    }
}
