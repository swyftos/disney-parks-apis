package go0;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes31.dex */
public final class l extends xn0.e {
    private static final l b = new l();

    static final class a implements Runnable {
        private final Runnable a;
        private final c b;
        private final long c;

        a(Runnable runnable, c cVar, long j) {
            this.a = runnable;
            this.b = cVar;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.d) {
                return;
            }
            long jA = this.b.a(TimeUnit.MILLISECONDS);
            long j = this.c;
            if (j > jA) {
                try {
                    Thread.sleep(j - jA);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    io0.a.l(e);
                    return;
                }
            }
            if (this.b.d) {
                return;
            }
            this.a.run();
        }
    }

    static final class b implements Comparable<b> {
        final Runnable a;
        final long b;
        final int c;
        volatile boolean d;

        b(Runnable runnable, Long l, int i) {
            this.a = runnable;
            this.b = l.longValue();
            this.c = i;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iB = co0.b.b(this.b, bVar.b);
            return iB == 0 ? co0.b.a(this.c, bVar.c) : iB;
        }
    }

    static final class c extends xn0.e.b implements yn0.b {
        final PriorityBlockingQueue<b> a = new PriorityBlockingQueue<>();
        private final AtomicInteger b = new AtomicInteger();
        final AtomicInteger c = new AtomicInteger();
        volatile boolean d;

        final class a implements Runnable {
            final b a;

            a(b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d = true;
                c.this.a.remove(this.a);
            }
        }

        c() {
        }

        @Override // xn0.e.b
        public yn0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            long jA = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return c(new a(runnable, this, jA), jA);
        }

        yn0.b c(Runnable runnable, long j) {
            if (this.d) {
                return bo0.c.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.c.incrementAndGet());
            this.a.add(bVar);
            if (this.b.getAndIncrement() != 0) {
                return yn0.c.a(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.d) {
                b bVarPoll = this.a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return bo0.c.INSTANCE;
                    }
                } else if (!bVarPoll.d) {
                    bVarPoll.a.run();
                }
            }
            this.a.clear();
            return bo0.c.INSTANCE;
        }

        @Override // yn0.b
        public void dispose() {
            this.d = true;
        }
    }

    l() {
    }

    public static l d() {
        return b;
    }

    @Override // xn0.e
    public xn0.e.b a() {
        return new c();
    }

    @Override // xn0.e
    public yn0.b b(Runnable runnable) {
        io0.a.n(runnable).run();
        return bo0.c.INSTANCE;
    }

    @Override // xn0.e
    public yn0.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            io0.a.n(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            io0.a.l(e);
        }
        return bo0.c.INSTANCE;
    }
}
