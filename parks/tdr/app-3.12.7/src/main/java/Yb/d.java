package Yb;

/* JADX INFO: compiled from: OnSubscribeLift.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class d<T, R> implements Tb.c.a<R> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final fc.b f13808c = fc.d.b().c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Tb.c.a<T> f13809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Tb.c.b<? extends R, ? super T> f13810b;

    public d(Tb.c.a<T> aVar, Tb.c.b<? extends R, ? super T> bVar) {
        this.f13809a = aVar;
        this.f13810b = bVar;
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super R> gVar) {
        try {
            Tb.g gVar2 = (Tb.g) f13808c.b(this.f13810b).a(gVar);
            try {
                gVar2.h();
                this.f13809a.a(gVar2);
            } catch (Throwable th) {
                Wb.a.d(th);
                gVar2.onError(th);
            }
        } catch (Throwable th2) {
            Wb.a.d(th2);
            gVar.onError(th2);
        }
    }
}
