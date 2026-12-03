package Yb;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: OnSubscribeTimerPeriodically.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class f implements Tb.c.a<Long> {
    final long a;
    final long b;
    final TimeUnit c;
    final Tb.f d;

    /* JADX INFO: compiled from: OnSubscribeTimerPeriodically.java */
    class a implements Xb.a {
        long a;
        final /* synthetic */ Tb.g b;
        final /* synthetic */ Tb.f.a c;

        a(Tb.g gVar, Tb.f.a aVar) {
            this.b = gVar;
            this.c = aVar;
        }

        @Override // Xb.a
        public void call() {
            try {
                Tb.g gVar = this.b;
                long j = this.a;
                this.a = 1 + j;
                gVar.e(Long.valueOf(j));
            } catch (Throwable th) {
                try {
                    this.c.d();
                } finally {
                    Wb.a.e(th, this.b);
                }
            }
        }
    }

    public f(long j, long j2, TimeUnit timeUnit, Tb.f fVar) {
        this.a = j;
        this.b = j2;
        this.c = timeUnit;
        this.d = fVar;
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super Long> gVar) {
        Tb.f.a aVarA = this.d.a();
        gVar.f(aVarA);
        aVarA.f(new a(gVar, aVarA), this.a, this.b, this.c);
    }
}
