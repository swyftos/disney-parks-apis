package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class y22 {
    public static final boolean a = Boolean.getBoolean("rx3.scheduler.use-nanotime");
    public static final long b;

    static {
        long nanos;
        long jLongValue = Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue();
        String property = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        if ("seconds".equalsIgnoreCase(property)) {
            nanos = TimeUnit.SECONDS.toNanos(jLongValue);
        } else {
            nanos = "milliseconds".equalsIgnoreCase(property) ? TimeUnit.MILLISECONDS.toNanos(jLongValue) : TimeUnit.MINUTES.toNanos(jLongValue);
        }
        b = nanos;
    }

    public gc0 a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        gc0 gc0Var;
        ms1 ms1VarK = k();
        k81 k81Var = new k81(ud0.c(runnable), ms1VarK);
        ms1VarK.getClass();
        lu luVar = new lu();
        lu luVar2 = new lu(luVar);
        Runnable runnableC = ud0.c(k81Var);
        long nanos = timeUnit.toNanos(j2);
        long jA = ms1.a(TimeUnit.NANOSECONDS);
        gc0 gc0VarB = ms1VarK.b(new pi1(ms1VarK, timeUnit.toNanos(j) + jA, runnableC, jA, luVar2, nanos), j, timeUnit);
        m16 m16Var = m16.INSTANCE;
        if (gc0VarB == m16Var) {
            gc0Var = gc0VarB;
        } else {
            d04.a((AtomicReference) luVar, gc0VarB);
        }
        if (gc0Var == m16Var) {
            gc0Var = luVar2;
            return gc0Var;
        }
        gc0Var = luVar2;
        return k81Var;
    }

    public gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        ms1 ms1VarK = k();
        oy0 oy0Var = new oy0(ud0.c(runnable), ms1VarK);
        ms1VarK.b(oy0Var, j, timeUnit);
        return oy0Var;
    }

    public abstract ms1 k();

    public gc0 l(Runnable runnable) {
        return b(runnable, 0L, TimeUnit.NANOSECONDS);
    }
}
