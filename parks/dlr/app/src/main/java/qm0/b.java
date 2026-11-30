package qm0;

import a0.d1;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b extends hm0.e {
    static final C0047b d;
    static final g e;
    static final int f = d(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());
    static final c g;
    final ThreadFactory b;
    final AtomicReference<C0047b> c;

    static final class a extends hm0.e.b {
        private final lm0.d a;
        private final im0.a b;
        private final lm0.d c;
        private final c d;
        volatile boolean e;

        a(c cVar) {
            this.d = cVar;
            lm0.d dVar = new lm0.d();
            this.a = dVar;
            im0.a aVar = new im0.a();
            this.b = aVar;
            lm0.d dVar2 = new lm0.d();
            this.c = dVar2;
            dVar2.c(dVar);
            dVar2.c(aVar);
        }

        @Override // hm0.e.b
        public im0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.e ? lm0.c.INSTANCE : this.d.c(runnable, j, timeUnit, this.b);
        }

        @Override // im0.b
        public void dispose() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.c.dispose();
        }
    }

    /* JADX INFO: renamed from: qm0.b$b, reason: collision with other inner class name */
    static final class C0047b {
        final int a;
        final c[] b;
        long c;

        C0047b(int i, ThreadFactory threadFactory) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.a;
            if (i == 0) {
                return b.g;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public void b() {
            for (c cVar : this.b) {
                cVar.dispose();
            }
        }
    }

    static final class c extends e {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new g("RxComputationShutdown"));
        g = cVar;
        cVar.dispose();
        g gVar = new g("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        e = gVar;
        C0047b c0047b = new C0047b(0, gVar);
        d = c0047b;
        c0047b.b();
    }

    public b() {
        this(e);
    }

    static int d(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // hm0.e
    public hm0.e.b a() {
        return new a(this.c.get().a());
    }

    @Override // hm0.e
    public im0.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.c.get().a().d(runnable, j, timeUnit);
    }

    public void e() {
        C0047b c0047b = new C0047b(f, this.b);
        if (d1.a(this.c, d, c0047b)) {
            return;
        }
        c0047b.b();
    }

    public b(ThreadFactory threadFactory) {
        this.b = threadFactory;
        this.c = new AtomicReference<>(d);
        e();
    }
}
