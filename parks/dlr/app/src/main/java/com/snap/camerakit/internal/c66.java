package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c66 implements Comparable {
    public static final iw5 d = new iw5();
    public static final long e;
    public static final long f;
    public static final long g;
    public final iw5 a;
    public final long b;
    public volatile boolean c;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        e = nanos;
        f = -nanos;
        g = TimeUnit.SECONDS.toNanos(1L);
    }

    public c66(long j) {
        iw5 iw5Var = d;
        long jNanoTime = System.nanoTime();
        this.a = iw5Var;
        long jMin = Math.min(e, Math.max(f, j));
        this.b = jNanoTime + jMin;
        this.c = jMin <= 0;
    }

    public final long a(TimeUnit timeUnit) {
        this.a.getClass();
        long jNanoTime = System.nanoTime();
        if (!this.c && this.b - jNanoTime <= 0) {
            this.c = true;
        }
        return timeUnit.convert(this.b - jNanoTime, TimeUnit.NANOSECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c66 c66Var = (c66) obj;
        if (this.a == c66Var.a) {
            long j = this.b - c66Var.b;
            if (j < 0) {
                return -1;
            }
            return j > 0 ? 1 : 0;
        }
        throw new AssertionError("Tickers (" + this.a + " and " + c66Var.a + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c66)) {
            return false;
        }
        c66 c66Var = (c66) obj;
        iw5 iw5Var = this.a;
        if (iw5Var != null ? iw5Var == c66Var.a : c66Var.a == null) {
            return this.b == c66Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.asList(this.a, Long.valueOf(this.b)).hashCode();
    }

    public final String toString() {
        long jA = a(TimeUnit.NANOSECONDS);
        long jAbs = Math.abs(jA);
        long j = g;
        long j2 = jAbs / j;
        long jAbs2 = Math.abs(jA) % j;
        StringBuilder sb = new StringBuilder();
        if (jA < 0) {
            sb.append('-');
        }
        sb.append(j2);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        if (this.a != d) {
            sb.append(" (ticker=" + this.a + ")");
        }
        return sb.toString();
    }
}
