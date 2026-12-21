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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class d<T> implements ac.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Queue<T> f22922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f22923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f22924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f22925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicReference<Future<?>> f22926e;

    /* JADX INFO: compiled from: ObjectPool.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = d.this.f22922a.size();
            d dVar = d.this;
            int i10 = 0;
            if (size < dVar.f22923b) {
                int i11 = dVar.f22924c - size;
                while (i10 < i11) {
                    d dVar2 = d.this;
                    dVar2.f22922a.add((T) dVar2.a());
                    i10++;
                }
                return;
            }
            int i12 = dVar.f22924c;
            if (size > i12) {
                int i13 = size - i12;
                while (i10 < i13) {
                    d.this.f22922a.poll();
                    i10++;
                }
            }
        }
    }

    public d() {
        this(0, 0, 67L);
    }

    private void b(int i10) {
        if (z.b()) {
            this.f22922a = new rx.internal.util.unsafe.e(Math.max(this.f22924c, 1024));
        } else {
            this.f22922a = new ConcurrentLinkedQueue();
        }
        for (int i11 = 0; i11 < i10; i11++) {
            this.f22922a.add(a());
        }
    }

    protected abstract T a();

    public void c() {
        while (this.f22926e.get() == null) {
            ScheduledExecutorService scheduledExecutorServiceA = ac.c.a();
            try {
                a aVar = new a();
                long j10 = this.f22925d;
                ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = scheduledExecutorServiceA.scheduleAtFixedRate(aVar, j10, j10, TimeUnit.SECONDS);
                if (O.d.a(this.f22926e, null, scheduledFutureScheduleAtFixedRate)) {
                    return;
                } else {
                    scheduledFutureScheduleAtFixedRate.cancel(false);
                }
            } catch (RejectedExecutionException e10) {
                f.a(e10);
                return;
            }
        }
    }

    @Override // ac.g
    public void shutdown() {
        Future<?> andSet = this.f22926e.getAndSet(null);
        if (andSet != null) {
            andSet.cancel(false);
        }
    }

    private d(int i10, int i11, long j10) {
        this.f22923b = i10;
        this.f22924c = i11;
        this.f22925d = j10;
        this.f22926e = new AtomicReference<>();
        b(i10);
        c();
    }
}
