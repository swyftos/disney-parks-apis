package Yb;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: OnSubscribeTimerOnce.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class e implements Tb.c.a<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f13811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TimeUnit f13812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Tb.f f13813c;

    /* JADX INFO: compiled from: OnSubscribeTimerOnce.java */
    class a implements Xb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Tb.g f13814a;

        a(Tb.g gVar) {
            this.f13814a = gVar;
        }

        @Override // Xb.a
        public void call() {
            try {
                this.f13814a.e(0L);
                this.f13814a.a();
            } catch (Throwable th) {
                Wb.a.e(th, this.f13814a);
            }
        }
    }

    public e(long j10, TimeUnit timeUnit, Tb.f fVar) {
        this.f13811a = j10;
        this.f13812b = timeUnit;
        this.f13813c = fVar;
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super Long> gVar) {
        Tb.f.a aVarA = this.f13813c.a();
        gVar.f(aVarA);
        aVarA.e(new a(gVar), this.f13811a, this.f13812b);
    }
}
