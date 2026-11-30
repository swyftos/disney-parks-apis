package bn0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class b extends qm0.k {
    static final C0008b d;
    static final f e;
    static final int f = d(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());
    static final c g;
    final ThreadFactory b;
    final AtomicReference<C0008b> c;

    static final class a extends qm0.k.b {
        private final wm0.d a;
        private final tm0.a b;
        private final wm0.d c;
        private final c d;
        volatile boolean e;

        a(c cVar) {
            this.d = cVar;
            wm0.d dVar = new wm0.d();
            this.a = dVar;
            tm0.a aVar = new tm0.a();
            this.b = aVar;
            wm0.d dVar2 = new wm0.d();
            this.c = dVar2;
            dVar2.a(dVar);
            dVar2.a(aVar);
        }

        @Override // qm0.k.b
        public tm0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.e ? wm0.c.INSTANCE : this.d.c(runnable, j, timeUnit, this.b);
        }

        @Override // tm0.b
        public void dispose() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.c.dispose();
        }
    }

    /* JADX INFO: renamed from: bn0.b$b, reason: collision with other inner class name */
    static final class C0008b {
        final int a;
        final c[] b;
        long c;

        C0008b(int i, ThreadFactory threadFactory) {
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
        c cVar = new c(new f("RxComputationShutdown"));
        g = cVar;
        cVar.dispose();
        f fVar = new f("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        e = fVar;
        C0008b c0008b = new C0008b(0, fVar);
        d = c0008b;
        c0008b.b();
    }

    public b() {
        this(e);
    }

    static int d(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // qm0.k
    public qm0.k.b a() {
        return new a(this.c.get().a());
    }

    @Override // qm0.k
    public tm0.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.c.get().a().d(runnable, j, timeUnit);
    }

    public void e() {
        C0008b c0008b = new C0008b(f, this.b);
        if (androidx.camera.view.i.a(this.c, d, c0008b)) {
            return;
        }
        c0008b.b();
    }

    public b(ThreadFactory threadFactory) {
        this.b = threadFactory;
        this.c = new AtomicReference<>(d);
        e();
    }
}
