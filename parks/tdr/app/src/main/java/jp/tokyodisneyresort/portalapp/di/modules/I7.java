package jp.tokyodisneyresort.portalapp.di.modules;

/* JADX INFO: compiled from: TpsWebViewScreenModule_ProvideTpsWebViewScreenViewModelFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I7 implements p015f7.d<androidx.lifecycle.I> {
    private final F7 a;
    private final p042o7.b<w8.d> b;

    public I7(F7 f9, p042o7.b<w8.d> bVar) {
        this.a = f9;
        this.b = bVar;
    }

    public static I7 a(F7 f9, p042o7.b<w8.d> bVar) {
        return new I7(f9, bVar);
    }

    public static androidx.lifecycle.I c(F7 f9, w8.d dVar) {
        return (androidx.lifecycle.I) p015f7.g.e(f9.c(dVar));
    }

    @Override // p042o7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.I get() {
        return c(this.a, this.b.get());
    }
}
