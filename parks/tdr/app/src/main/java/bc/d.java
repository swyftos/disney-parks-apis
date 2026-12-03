package bc;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.util.unsafe.z;

/* JADX INFO: compiled from: ObjectPool.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class d<T> implements ac.g {
    Queue<T> a;
    final int b;
    final int c;
    private final long d;
    private final AtomicReference<Future<?>> e;

    /* JADX INFO: compiled from: ObjectPool.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = d.this.a.size();
            d dVar = d.this;
            int i = 0;
            if (size < dVar.b) {
                int i2 = dVar.c - size;
                while (i < i2) {
                    d dVar2 = d.this;
                    dVar2.a.add((T) dVar2.a());
                    i++;
                }
                return;
            }
            int i3 = dVar.c;
            if (size > i3) {
                int i4 = size - i3;
                while (i < i4) {
                    d.this.a.poll();
                    i++;
                }
            }
        }
    }

    public d() {
        this(0, 0, 67L);
    }

    private void b(int i) {
        if (z.b()) {
            this.a = new rx.internal.util.unsafe.e(Math.max(this.c, 1024));
        } else {
            this.a = new ConcurrentLinkedQueue();
        }
        for (int i2 = 0; i2 < i; i2++) {
            this.a.add(a());
        }
    }

    protected abstract T a();

    public void c() {
        while (this.e.get() == null) {
            ScheduledExecutorService scheduledExecutorServiceA = ac.c.a();
            try {
                a aVar = new a();
                long j = this.d;
                ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = scheduledExecutorServiceA.scheduleAtFixedRate(aVar, j, j, TimeUnit.SECONDS);
                if (O.d.a(this.e, (Object) null, scheduledFutureScheduleAtFixedRate)) {
                    return;
                } else {
                    scheduledFutureScheduleAtFixedRate.cancel(false);
                }
            } catch (RejectedExecutionException e) {
                f.a(e);
                return;
            }
        }
    }

    @Override // ac.g
    public void shutdown() {
        Future<?> andSet = this.e.getAndSet(null);
        if (andSet != null) {
            andSet.cancel(false);
        }
    }

    private d(int i, int i2, long j) {
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = new AtomicReference<>();
        b(i);
        c();
    }
}
