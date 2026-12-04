package bc;

/* JADX INFO: compiled from: ActionSubscriber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a<T> extends Tb.g<T> {
    final Xb.b<? super T> e;
    final Xb.b<Throwable> f;
    final Xb.a g;

    public a(Xb.b<? super T> bVar, Xb.b<Throwable> bVar2, Xb.a aVar) {
        this.e = bVar;
        this.f = bVar2;
        this.g = aVar;
    }

    @Override // Tb.d
    public void a() {
        this.g.call();
    }

    @Override // Tb.d
    public void e(T t) {
        this.e.a(t);
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        this.f.a(th);
    }
}
