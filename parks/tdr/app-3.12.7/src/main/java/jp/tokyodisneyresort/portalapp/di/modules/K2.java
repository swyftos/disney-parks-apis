package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: MainMapModule_ProvideEatTabContentActionsFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class K2 implements p022b7.d<p296w8.E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E2 f37889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Q7.f> f37890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p140k8.b> f37891c;

    public K2(E2 e10, p139k7.b<Q7.f> bVar, p139k7.b<p140k8.b> bVar2) {
        this.f37889a = e10;
        this.f37890b = bVar;
        this.f37891c = bVar2;
    }

    public static K2 a(E2 e10, p139k7.b<Q7.f> bVar, p139k7.b<p140k8.b> bVar2) {
        return new K2(e10, bVar, bVar2);
    }

    public static p296w8.E c(E2 e10, Q7.f fVar, p140k8.b bVar) {
        return (p296w8.E) p022b7.g.e(e10.f(fVar, bVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.E get() {
        return c(this.f37889a, this.f37890b.get(), this.f37891c.get());
    }
}
