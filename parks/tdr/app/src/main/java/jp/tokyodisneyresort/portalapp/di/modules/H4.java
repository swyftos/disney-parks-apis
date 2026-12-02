package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PhotoMapScreenModule_ProvidePhotoMapScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H4 implements p015f7.d<androidx.lifecycle.I> {
    private final C4 a;
    private final p042o7.b<w8.d> b;

    public H4(C4 c4, p042o7.b<w8.d> bVar) {
        this.a = c4;
        this.b = bVar;
    }

    public static H4 a(C4 c4, p042o7.b<w8.d> bVar) {
        return new H4(c4, bVar);
    }

    public static androidx.lifecycle.I c(C4 c4, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(c4.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
