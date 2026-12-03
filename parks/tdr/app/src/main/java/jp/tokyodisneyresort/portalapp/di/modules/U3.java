package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: NewsListScreenModule_ProvideNewsListScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class U3 implements p015f7.d<androidx.lifecycle.I> {
    private final R3 a;
    private final p042o7.b<w8.d> b;

    public U3(R3 r3, p042o7.b<w8.d> bVar) {
        this.a = r3;
        this.b = bVar;
    }

    public static U3 a(R3 r3, p042o7.b<w8.d> bVar) {
        return new U3(r3, bVar);
    }

    public static androidx.lifecycle.I c(R3 r3, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(r3.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
