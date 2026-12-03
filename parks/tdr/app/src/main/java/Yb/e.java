package Yb;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: OnSubscribeTimerOnce.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class e implements Tb.c.a<Long> {
    final long a;
    final TimeUnit b;
    final Tb.f c;

    /* JADX INFO: compiled from: OnSubscribeTimerOnce.java */
    class a implements Xb.a {
        final /* synthetic */ Tb.g a;

        a(Tb.g gVar) {
            this.a = gVar;
        }

        @Override // Xb.a
        public void call() {
            try {
                this.a.e(0L);
                this.a.a();
            } catch (Throwable th) {
                Wb.a.e(th, this.a);
            }
        }
    }

    public e(long j, TimeUnit timeUnit, Tb.f fVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = fVar;
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super Long> gVar) {
        Tb.f.a aVarA = this.c.a();
        gVar.f(aVarA);
        aVarA.e(new a(gVar), this.a, this.b);
    }
}
