package ac;

import Tb.h;
import bc.j;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: EventLoopsScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class b extends Tb.f implements g {
    static final int d;
    static final c e;
    static final C0070b f;
    final ThreadFactory b;
    final AtomicReference<C0070b> c = new AtomicReference<>(f);

    /* JADX INFO: compiled from: EventLoopsScheduler.java */
    private static class a extends Tb.f.a {
        private final j a;
        private final ic.b b;
        private final j c;
        private final c d;

        /* JADX INFO: renamed from: ac.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EventLoopsScheduler.java */
        class C0068a implements Xb.a {
            final /* synthetic */ Xb.a a;

            C0068a(Xb.a aVar) {
                this.a = aVar;
            }

            @Override // Xb.a
            public void call() {
                if (a.this.b()) {
                    return;
                }
                this.a.call();
            }
        }

        /* JADX INFO: renamed from: ac.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EventLoopsScheduler.java */
        class C0069b implements Xb.a {
            final /* synthetic */ Xb.a a;

            C0069b(Xb.a aVar) {
                this.a = aVar;
            }

            @Override // Xb.a
            public void call() {
                if (a.this.b()) {
                    return;
                }
                this.a.call();
            }
        }

        a(c cVar) {
            j jVar = new j();
            this.a = jVar;
            ic.b bVar = new ic.b();
            this.b = bVar;
            this.c = new j(jVar, bVar);
            this.d = cVar;
        }

        @Override // Tb.h
        public boolean b() {
            return this.c.b();
        }

        @Override // Tb.f.a
        public h c(Xb.a aVar) {
            return b() ? ic.e.c() : this.d.l(new C0068a(aVar), 0L, null, this.a);
        }

        @Override // Tb.h
        public void d() {
            this.c.d();
        }

        @Override // Tb.f.a
        public h e(Xb.a aVar, long j, TimeUnit timeUnit) {
            return b() ? ic.e.c() : this.d.m(new C0069b(aVar), j, timeUnit, this.b);
        }
    }

    /* JADX INFO: renamed from: ac.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventLoopsScheduler.java */
    static final class C0070b {
        final int a;
        final c[] b;
        long c;

        C0070b(ThreadFactory threadFactory, int i) {
            this.a = i;
            this.b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.a;
            if (i == 0) {
                return b.e;
            }
            c[] cVarArr = this.b;
            long j = this.c;
            this.c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public void b() {
            for (c cVar : this.b) {
                cVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: EventLoopsScheduler.java */
    static final class c extends e {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int iIntValue = Integer.getInteger("rx.scheduler.max-computation-threads", 0).intValue();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iIntValue <= 0 || iIntValue > iAvailableProcessors) {
            iIntValue = iAvailableProcessors;
        }
        d = iIntValue;
        c cVar = new c(bc.h.b);
        e = cVar;
        cVar.d();
        f = new C0070b(null, 0);
    }

    public b(ThreadFactory threadFactory) {
        this.b = threadFactory;
        c();
    }

    @Override // Tb.f
    public Tb.f.a a() {
        return new a(this.c.get().a());
    }

    public h b(Xb.a aVar) {
        return this.c.get().a().k(aVar, -1L, TimeUnit.NANOSECONDS);
    }

    public void c() {
        C0070b c0070b = new C0070b(this.b, d);
        if (O.d.a(this.c, f, c0070b)) {
            return;
        }
        c0070b.b();
    }

    @Override // ac.g
    public void shutdown() {
        C0070b c0070b;
        C0070b c0070b2;
        do {
            c0070b = this.c.get();
            c0070b2 = f;
            if (c0070b == c0070b2) {
                return;
            }
        } while (!O.d.a(this.c, c0070b, c0070b2));
        c0070b.b();
    }
}
