package qm0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class k {
    static final long a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    static final class a implements tm0.b, Runnable {
        final Runnable a;
        final b b;
        Thread c;

        a(Runnable runnable, b bVar) {
            this.a = runnable;
            this.b = bVar;
        }

        @Override // tm0.b
        public void dispose() {
            if (this.c == Thread.currentThread()) {
                b bVar = this.b;
                if (bVar instanceof bn0.e) {
                    ((bn0.e) bVar).e();
                    return;
                }
            }
            this.b.dispose();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c = Thread.currentThread();
            try {
                this.a.run();
            } finally {
                dispose();
                this.c = null;
            }
        }
    }

    public static abstract class b implements tm0.b {
        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public abstract tm0.b b(Runnable runnable, long j, TimeUnit timeUnit);
    }

    public abstract b a();

    public tm0.b b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public tm0.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        b bVarA = a();
        a aVar = new a(dn0.a.n(runnable), bVarA);
        bVarA.b(aVar, j, timeUnit);
        return aVar;
    }
}
