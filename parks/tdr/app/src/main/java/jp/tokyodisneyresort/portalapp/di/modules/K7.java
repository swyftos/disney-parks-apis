package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: Tvc2WebViewScreenModule_ProvideTpsWebViewScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class K7 implements p015f7.d<androidx.lifecycle.I> {
    private final J7 a;
    private final p042o7.b<w8.d> b;

    public K7(J7 j9, p042o7.b<w8.d> bVar) {
        this.a = j9;
        this.b = bVar;
    }

    public static K7 a(J7 j9, p042o7.b<w8.d> bVar) {
        return new K7(j9, bVar);
    }

    public static androidx.lifecycle.I c(J7 j9, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(j9.a(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
