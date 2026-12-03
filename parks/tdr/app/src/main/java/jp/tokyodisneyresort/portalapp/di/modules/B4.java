package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PhotoKeyScreenModule_ProvidePhotoKeyScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class B4 implements p015f7.d<androidx.lifecycle.I> {
    private final C1860y4 a;
    private final p042o7.b<w8.d> b;

    public B4(C1860y4 c1860y4, p042o7.b<w8.d> bVar) {
        this.a = c1860y4;
        this.b = bVar;
    }

    public static B4 a(C1860y4 c1860y4, p042o7.b<w8.d> bVar) {
        return new B4(c1860y4, bVar);
    }

    public static androidx.lifecycle.I c(C1860y4 c1860y4, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c1860y4.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
