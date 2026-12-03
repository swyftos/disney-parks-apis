package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: PhotoScreenModule_ProvidePhotoScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Y4 implements p015f7.d<androidx.lifecycle.I> {
    private final I4 a;
    private final p042o7.b<w8.d> b;

    public Y4(I4 i4, p042o7.b<w8.d> bVar) {
        this.a = i4;
        this.b = bVar;
    }

    public static Y4 a(I4 i4, p042o7.b<w8.d> bVar) {
        return new Y4(i4, bVar);
    }

    public static androidx.lifecycle.I c(I4 i4, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(i4.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
