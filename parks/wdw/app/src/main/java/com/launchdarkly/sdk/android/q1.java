package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDContext;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class q1 implements xf0.e {
    private final LDContext a;
    private final xf0.f b;
    final long c;
    final long d;
    long e;
    private final m0 f;
    private final o1 g;
    private final x1 h;
    private final tf0.c i;
    final AtomicReference<ScheduledFuture<?>> j = new AtomicReference<>();

    q1(LDContext lDContext, xf0.f fVar, long j, long j2, long j3, m0 m0Var, o1 o1Var, x1 x1Var, tf0.c cVar) {
        this.a = lDContext;
        this.b = fVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = m0Var;
        this.g = o1Var;
        this.h = x1Var;
        this.i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(xf0.b<Boolean> bVar) {
        long j = this.e;
        if (j > 0) {
            this.e = j - 1;
            f0.h(this.f, this.a, this.b, bVar, this.i);
        } else {
            ScheduledFuture<?> andSet = this.j.getAndSet(null);
            if (andSet != null) {
                andSet.cancel(true);
            }
        }
    }

    @Override // xf0.e
    public void a(xf0.b<Void> bVar) {
        ScheduledFuture<?> andSet = this.j.getAndSet(null);
        if (andSet != null) {
            andSet.cancel(true);
        }
        bVar.onSuccess(null);
    }

    @Override // xf0.e
    public void c(final xf0.b<Boolean> bVar) {
        if (this.e <= 0) {
            bVar.onSuccess(Boolean.TRUE);
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.launchdarkly.sdk.android.p1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e(bVar);
            }
        };
        this.i.d("Scheduling polling task with interval of {}ms, starting after {}ms, with number of polls {}", Long.valueOf(this.d), Long.valueOf(this.c), Long.valueOf(this.e));
        this.j.set(this.h.W0(runnable, this.c, this.d));
    }
}
