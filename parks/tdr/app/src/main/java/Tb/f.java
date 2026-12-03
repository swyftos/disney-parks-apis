package Tb;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class f {
    static final long a = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class a implements h {

        /* JADX INFO: renamed from: Tb.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Scheduler.java */
        class C0048a implements Xb.a {
            long a;
            long b;
            long c;
            final /* synthetic */ long d;
            final /* synthetic */ long e;
            final /* synthetic */ ic.c f;
            final /* synthetic */ Xb.a g;
            final /* synthetic */ long h;

            C0048a(long j, long j2, ic.c cVar, Xb.a aVar, long j3) {
                this.d = j;
                this.e = j2;
                this.f = cVar;
                this.g = aVar;
                this.h = j3;
                this.b = j;
                this.c = j2;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0038  */
            @Override // Xb.a
            public void call() {
                long j;
                if (this.f.b()) {
                    return;
                }
                this.g.call();
                long nanos = TimeUnit.MILLISECONDS.toNanos(a.this.a());
                long j2 = f.a;
                long j3 = nanos + j2;
                long j4 = this.b;
                if (j3 >= j4) {
                    long j5 = this.h;
                    if (nanos >= j4 + j5 + j2) {
                        long j6 = this.h;
                        long j7 = nanos + j6;
                        long j8 = this.a + 1;
                        this.a = j8;
                        this.c = j7 - (j6 * j8);
                        j = j7;
                    } else {
                        long j10 = this.c;
                        long j11 = this.a + 1;
                        this.a = j11;
                        j = j10 + (j11 * j5);
                    }
                } else {
                    long j12 = this.h;
                    long j13 = nanos + j12;
                    long j14 = this.a + 1;
                    this.a = j14;
                    this.c = j13 - (j12 * j14);
                    j = j13;
                }
                this.b = nanos;
                this.f.a(a.this.e(this, j - nanos, TimeUnit.NANOSECONDS));
            }
        }

        public long a() {
            return System.currentTimeMillis();
        }

        public abstract h c(Xb.a aVar);

        public abstract h e(Xb.a aVar, long j, TimeUnit timeUnit);

        public h f(Xb.a aVar, long j, long j2, TimeUnit timeUnit) {
            long nanos = timeUnit.toNanos(j2);
            long nanos2 = TimeUnit.MILLISECONDS.toNanos(a());
            long nanos3 = nanos2 + timeUnit.toNanos(j);
            ic.c cVar = new ic.c();
            C0048a c0048a = new C0048a(nanos2, nanos3, cVar, aVar, nanos);
            ic.c cVar2 = new ic.c();
            cVar.a(cVar2);
            cVar2.a(e(c0048a, j, timeUnit));
            return cVar;
        }
    }

    public abstract a a();
}
