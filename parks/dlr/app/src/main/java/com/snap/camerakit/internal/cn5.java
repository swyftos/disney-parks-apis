package com.snap.camerakit.internal;

import android.os.Looper;
import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class cn5 {
    public final k80 a;
    public final g35 b;
    public final dn5 c;
    public int d;
    public Object e;
    public final Looper f;
    public boolean g;
    public boolean h;
    public boolean i;

    public cn5(g35 g35Var, k80 k80Var, ps2 ps2Var, int i, dn5 dn5Var, Looper looper) {
        this.b = g35Var;
        this.a = k80Var;
        this.f = looper;
        this.c = dn5Var;
    }

    public final cn5 a() {
        if (this.g) {
            throw new IllegalStateException();
        }
        this.g = true;
        ns5 ns5Var = (ns5) this.b;
        synchronized (ns5Var) {
            if (!ns5Var.y && ns5Var.i.isAlive()) {
                ns5Var.h.b(14, this).b();
                return this;
            }
            LogInstrumentation.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            c(false);
            return this;
        }
    }

    public final synchronized void b(long j) {
        boolean z;
        if (!this.g) {
            throw new IllegalStateException();
        }
        if (this.f.getThread() == Thread.currentThread()) {
            throw new IllegalStateException();
        }
        this.c.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        while (true) {
            z = this.i;
            if (z || j <= 0) {
                break;
            }
            this.c.getClass();
            wait(j);
            this.c.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void c(boolean z) {
        this.h = z | this.h;
        this.i = true;
        notifyAll();
    }
}
