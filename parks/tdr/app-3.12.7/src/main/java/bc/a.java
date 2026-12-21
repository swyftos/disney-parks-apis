package bc;

/* JADX INFO: compiled from: ActionSubscriber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a<T> extends Tb.g<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Xb.b<? super T> f22905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Xb.b<Throwable> f22906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Xb.a f22907g;

    public a(Xb.b<? super T> bVar, Xb.b<Throwable> bVar2, Xb.a aVar) {
        this.f22905e = bVar;
        this.f22906f = bVar2;
        this.f22907g = aVar;
    }

    @Override // Tb.d
    public void a() {
        this.f22907g.call();
    }

    @Override // Tb.d
    public void e(T t10) {
        this.f22905e.a(t10);
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        this.f22906f.a(th);
    }
}
