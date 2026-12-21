package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: RecommendFoodsDetailScreenModule_ProvideRecommendFoodsDetailScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Z5 implements p022b7.d<p296w8.U3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y5 f38090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p140k8.b> f38091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<Q7.f> f38092c;

    public Z5(Y5 y10, p139k7.b<p140k8.b> bVar, p139k7.b<Q7.f> bVar2) {
        this.f38090a = y10;
        this.f38091b = bVar;
        this.f38092c = bVar2;
    }

    public static Z5 a(Y5 y10, p139k7.b<p140k8.b> bVar, p139k7.b<Q7.f> bVar2) {
        return new Z5(y10, bVar, bVar2);
    }

    public static p296w8.U3 c(Y5 y10, p140k8.b bVar, Q7.f fVar) {
        return (p296w8.U3) p022b7.g.e(y10.a(bVar, fVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p296w8.U3 get() {
        return c(this.f38090a, this.f38091b.get(), this.f38092c.get());
    }
}
