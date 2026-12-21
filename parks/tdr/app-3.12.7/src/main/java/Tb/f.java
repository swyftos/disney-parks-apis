package Tb;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f11440a = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class a implements h {

        /* JADX INFO: renamed from: Tb.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Scheduler.java */
        class C0130a implements Xb.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f11441a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            long f11442b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f11443c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f11444d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ long f11445e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ ic.c f11446f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Xb.a f11447g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ long f11448h;

            C0130a(long j10, long j11, ic.c cVar, Xb.a aVar, long j12) {
                this.f11444d = j10;
                this.f11445e = j11;
                this.f11446f = cVar;
                this.f11447g = aVar;
                this.f11448h = j12;
                this.f11442b = j10;
                this.f11443c = j11;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0038  */
            @Override // Xb.a
            public void call() {
                long j10;
                if (this.f11446f.b()) {
                    return;
                }
                this.f11447g.call();
                long nanos = TimeUnit.MILLISECONDS.toNanos(a.this.a());
                long j11 = f.f11440a;
                long j12 = nanos + j11;
                long j13 = this.f11442b;
                if (j12 >= j13) {
                    long j14 = this.f11448h;
                    if (nanos >= j13 + j14 + j11) {
                        long j15 = this.f11448h;
                        long j16 = nanos + j15;
                        long j17 = this.f11441a + 1;
                        this.f11441a = j17;
                        this.f11443c = j16 - (j15 * j17);
                        j10 = j16;
                    } else {
                        long j18 = this.f11443c;
                        long j19 = this.f11441a + 1;
                        this.f11441a = j19;
                        j10 = j18 + (j19 * j14);
                    }
                } else {
                    long j110 = this.f11448h;
                    long j111 = nanos + j110;
                    long j112 = this.f11441a + 1;
                    this.f11441a = j112;
                    this.f11443c = j111 - (j110 * j112);
                    j10 = j111;
                }
                this.f11442b = nanos;
                this.f11446f.a(a.this.e(this, j10 - nanos, TimeUnit.NANOSECONDS));
            }
        }

        public long a() {
            return System.currentTimeMillis();
        }

        public abstract h c(Xb.a aVar);

        public abstract h e(Xb.a aVar, long j10, TimeUnit timeUnit);

        public h f(Xb.a aVar, long j10, long j11, TimeUnit timeUnit) {
            long nanos = timeUnit.toNanos(j11);
            long nanos2 = TimeUnit.MILLISECONDS.toNanos(a());
            long nanos3 = nanos2 + timeUnit.toNanos(j10);
            ic.c cVar = new ic.c();
            C0130a c0130a = new C0130a(nanos2, nanos3, cVar, aVar, nanos);
            ic.c cVar2 = new ic.c();
            cVar.a(cVar2);
            cVar2.a(e(c0130a, j10, timeUnit));
            return cVar;
        }
    }

    public abstract a a();
}
