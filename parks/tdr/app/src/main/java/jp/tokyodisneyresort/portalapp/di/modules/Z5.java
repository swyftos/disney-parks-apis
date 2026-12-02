package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: RecommendFoodsDetailScreenModule_ProvideRecommendFoodsDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Z5 implements p015f7.d<androidx.lifecycle.I> {
    private final W5 a;
    private final p042o7.b<w8.d> b;

    public Z5(W5 w8, p042o7.b<w8.d> bVar) {
        this.a = w8;
        this.b = bVar;
    }

    public static Z5 a(W5 w8, p042o7.b<w8.d> bVar) {
        return new Z5(w8, bVar);
    }

    public static androidx.lifecycle.I c(W5 w8, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(w8.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
