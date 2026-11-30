package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cy0 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final long c;
    public volatile ScheduledFuture d;
    public volatile boolean e;
    public final /* synthetic */ em2 f;

    public cy0(em2 em2Var, c66 c66Var, boolean z) {
        this.f = em2Var;
        this.a = z;
        if (c66Var == null) {
            this.b = false;
            this.c = 0L;
        } else {
            this.b = true;
            this.c = c66Var.a(TimeUnit.NANOSECONDS);
        }
    }

    public final lg2 a() {
        long jAbs = Math.abs(this.c);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit.toNanos(1L);
        long jAbs2 = Math.abs(this.c) % timeUnit.toNanos(1L);
        StringBuilder sb = new StringBuilder();
        sb.append(this.a ? "Context" : "CallOptions");
        sb.append(" deadline exceeded after ");
        if (this.c < 0) {
            sb.append('-');
        }
        sb.append(nanos);
        Locale locale = Locale.US;
        sb.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
        sb.append("s. ");
        Long l = (Long) this.f.i.c(d24.a);
        sb.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(l == null ? 0.0d : l.longValue() / em2.r)));
        if (this.f.j != null) {
            hc0 hc0Var = new hc0();
            this.f.j.h(hc0Var);
            sb.append(Constants.SINGLE_SPACE);
            sb.append(hc0Var);
        }
        return lg2.h.e(sb.toString());
    }

    public final void b() {
        this.e = true;
        ScheduledFuture scheduledFuture = this.d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f.f.getClass();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.j.d(a());
    }
}
