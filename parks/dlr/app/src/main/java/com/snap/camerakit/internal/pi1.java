package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pi1 implements Runnable {
    public final Runnable a;
    public final lu b;
    public final long c;
    public long d;
    public long e;
    public long f;
    public final /* synthetic */ ms1 g;

    public pi1(ms1 ms1Var, long j, Runnable runnable, long j2, lu luVar, long j3) {
        this.g = ms1Var;
        this.a = runnable;
        this.b = luVar;
        this.c = j3;
        this.e = j2;
        this.f = j;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003d  */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        this.a.run();
        if (d04.a((gc0) this.b.get())) {
            return;
        }
        ms1 ms1Var = this.g;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        ms1Var.getClass();
        long jA = ms1.a(timeUnit);
        long j2 = y22.b;
        long j3 = jA + j2;
        long j4 = this.e;
        if (j3 >= j4) {
            long j5 = this.c;
            if (jA >= j4 + j5 + j2) {
                long j6 = this.c;
                j = jA + j6;
                long j7 = this.d + 1;
                this.d = j7;
                this.f = j - (j6 * j7);
            } else {
                long j8 = this.f;
                long j9 = this.d + 1;
                this.d = j9;
                j = (j9 * j5) + j8;
            }
        } else {
            long j10 = this.c;
            j = jA + j10;
            long j11 = this.d + 1;
            this.d = j11;
            this.f = j - (j10 * j11);
        }
        this.e = jA;
        d04.a((AtomicReference) this.b, this.g.b(this, j - jA, timeUnit));
    }
}
