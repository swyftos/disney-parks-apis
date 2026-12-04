package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NewsDetailScreenModule_ProvideNewsDetailScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q3 implements p015f7.d<androidx.lifecycle.I> {
    private final N3 a;
    private final p042o7.b<w8.d> b;

    public Q3(N3 n3, p042o7.b<w8.d> bVar) {
        this.a = n3;
        this.b = bVar;
    }

    public static Q3 a(N3 n3, p042o7.b<w8.d> bVar) {
        return new Q3(n3, bVar);
    }

    public static androidx.lifecycle.I c(N3 n3, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(n3.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
