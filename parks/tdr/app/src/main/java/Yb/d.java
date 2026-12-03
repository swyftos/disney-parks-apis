package Yb;

/* JADX INFO: compiled from: OnSubscribeLift.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class d<T, R> implements Tb.c.a<R> {
    static final fc.b c = fc.d.b().c();
    final Tb.c.a<T> a;
    final Tb.c.b<? extends R, ? super T> b;

    public d(Tb.c.a<T> aVar, Tb.c.b<? extends R, ? super T> bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    @Override // Xb.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Tb.g<? super R> gVar) {
        try {
            Tb.g gVar2 = (Tb.g) c.b(this.b).a(gVar);
            try {
                gVar2.h();
                this.a.a(gVar2);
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
