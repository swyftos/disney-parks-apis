package Yb;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: OnSubscribeTimerPeriodically.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class f implements Tb.c.a<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f13816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f13817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f13818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Tb.f f13819d;

    /* JADX INFO: compiled from: OnSubscribeTimerPeriodically.java */
    class a implements Xb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f13820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Tb.g f13821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Tb.f.a f13822c;

        a(Tb.g gVar, Tb.f.a aVar) {
            this.f13821b = gVar;
            this.f13822c = aVar;
        }

        @Override // Xb.a
        public void call() {
            try {
                Tb.g gVar = this.f13821b;
                long j10 = this.f13820a;
                this.f13820a = 1 + j10;
                gVar.e(Long.valueOf(j10));
            } catch (Throwable th) {
                try {
                    this.f13822c.d();
                } finally {
                    Wb.a.e(th, this.f13821b);
                }
            }
        }
    }

    public f(long j10, long j11, TimeUnit timeUnit, Tb.f fVar) {
        this.f13816a = j10;
        this.f13817b = j11;
        this.f13818c = timeUnit;
        this.f13819d = fVar;
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super Long> gVar) {
        Tb.f.a aVarA = this.f13819d.a();
        gVar.f(aVarA);
        aVarA.f(new a(gVar, aVarA), this.f13816a, this.f13817b, this.f13818c);
    }
}
