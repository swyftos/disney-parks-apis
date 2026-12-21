package ac;

import Tb.h;
import bc.j;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: EventLoopsScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class b extends Tb.f implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f14970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final c f14971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final C0183b f14972f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadFactory f14973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<C0183b> f14974c = new AtomicReference<>(f14972f);

    /* JADX INFO: compiled from: EventLoopsScheduler.java */
    private static class a extends Tb.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f14975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ic.b f14976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final j f14977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f14978d;

        /* JADX INFO: renamed from: ac.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EventLoopsScheduler.java */
        class C0181a implements Xb.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Xb.a f14979a;

            C0181a(Xb.a aVar) {
                this.f14979a = aVar;
            }

            @Override // Xb.a
            public void call() {
                if (a.this.b()) {
                    return;
                }
                this.f14979a.call();
            }
        }

        /* JADX INFO: renamed from: ac.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EventLoopsScheduler.java */
        class C0182b implements Xb.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Xb.a f14981a;

            C0182b(Xb.a aVar) {
                this.f14981a = aVar;
            }

            @Override // Xb.a
            public void call() {
                if (a.this.b()) {
                    return;
                }
                this.f14981a.call();
            }
        }

        a(c cVar) {
            j jVar = new j();
            this.f14975a = jVar;
            ic.b bVar = new ic.b();
            this.f14976b = bVar;
            this.f14977c = new j(jVar, bVar);
            this.f14978d = cVar;
        }

        @Override // Tb.h
        public boolean b() {
            return this.f14977c.b();
        }

        @Override // Tb.f.a
        public h c(Xb.a aVar) {
            return b() ? ic.e.c() : this.f14978d.l(new C0181a(aVar), 0L, null, this.f14975a);
        }

        @Override // Tb.h
        public void d() {
            this.f14977c.d();
        }

        @Override // Tb.f.a
        public h e(Xb.a aVar, long j10, TimeUnit timeUnit) {
            return b() ? ic.e.c() : this.f14978d.m(new C0182b(aVar), j10, timeUnit, this.f14976b);
        }
    }

    /* JADX INFO: renamed from: ac.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventLoopsScheduler.java */
    static final class C0183b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f14983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c[] f14984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f14985c;

        C0183b(ThreadFactory threadFactory, int i10) {
            this.f14983a = i10;
            this.f14984b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f14984b[i11] = new c(threadFactory);
            }
        }

        public c a() {
            int i10 = this.f14983a;
            if (i10 == 0) {
                return b.f14971e;
            }
            c[] cVarArr = this.f14984b;
            long j10 = this.f14985c;
            this.f14985c = 1 + j10;
            return cVarArr[(int) (j10 % ((long) i10))];
        }

        public void b() {
            for (c cVar : this.f14984b) {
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
        f14970d = iIntValue;
        c cVar = new c(bc.h.f22935b);
        f14971e = cVar;
        cVar.d();
        f14972f = new C0183b(null, 0);
    }

    public b(ThreadFactory threadFactory) {
        this.f14973b = threadFactory;
        c();
    }

    @Override // Tb.f
    public Tb.f.a a() {
        return new a(this.f14974c.get().a());
    }

    public h b(Xb.a aVar) {
        return this.f14974c.get().a().k(aVar, -1L, TimeUnit.NANOSECONDS);
    }

    public void c() {
        C0183b c0183b = new C0183b(this.f14973b, f14970d);
        if (O.d.a(this.f14974c, f14972f, c0183b)) {
            return;
        }
        c0183b.b();
    }

    @Override // ac.g
    public void shutdown() {
        C0183b c0183b;
        C0183b c0183b2;
        do {
            c0183b = this.f14974c.get();
            c0183b2 = f14972f;
            if (c0183b == c0183b2) {
                return;
            }
        } while (!O.d.a(this.f14974c, c0183b, c0183b2));
        c0183b.b();
    }
}
