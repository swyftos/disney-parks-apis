package com.snap.camerakit.internal;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hd3 extends ms1 {
    public final PriorityBlockingQueue a = new PriorityBlockingQueue();
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicInteger c = new AtomicInteger();
    public volatile boolean d;

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j) + ms1.a(TimeUnit.MILLISECONDS);
        return d(millis, new yi2(runnable, this, millis));
    }

    @Override // com.snap.camerakit.internal.ms1
    public final gc0 c(Runnable runnable) {
        return d(ms1.a(TimeUnit.MILLISECONDS), runnable);
    }

    public final gc0 d(long j, Runnable runnable) {
        if (this.d) {
            return m16.INSTANCE;
        }
        jt2 jt2Var = new jt2(runnable, Long.valueOf(j), this.c.incrementAndGet());
        this.a.add(jt2Var);
        if (this.b.getAndIncrement() != 0) {
            return gc0.a(new g33(this, jt2Var));
        }
        int iAddAndGet = 1;
        while (!this.d) {
            jt2 jt2Var2 = (jt2) this.a.poll();
            if (jt2Var2 == null) {
                iAddAndGet = this.b.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return m16.INSTANCE;
                }
            } else if (!jt2Var2.d) {
                jt2Var2.a.run();
            }
        }
        this.a.clear();
        return m16.INSTANCE;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.d;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.d = true;
    }
}
