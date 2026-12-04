package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: RecommendFoodsDetailScreenModule_ProvideRecommendFoodsDetailScreenActionCreatorFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X5 implements p015f7.d<x8.u3> {
    private final W5 a;
    private final p042o7.b<l8.b> b;
    private final p042o7.b<T7.f> c;

    public X5(W5 w8, p042o7.b<l8.b> bVar, p042o7.b<T7.f> bVar2) {
        this.a = w8;
        this.b = bVar;
        this.c = bVar2;
    }

    public static X5 a(W5 w8, p042o7.b<l8.b> bVar, p042o7.b<T7.f> bVar2) {
        return new X5(w8, bVar, bVar2);
    }

    public static x8.u3 c(W5 w8, l8.b bVar, T7.f fVar) {
        return (x8.u3) p015f7.g.e(w8.a(bVar, fVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x8.u3 get() {
        return c(this.a, this.b.get(), this.c.get());
    }
}
